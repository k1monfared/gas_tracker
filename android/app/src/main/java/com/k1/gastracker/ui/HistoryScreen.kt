package com.k1.gastracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.k1.gastracker.R
import com.k1.gastracker.core.ConvertedCost
import com.k1.gastracker.core.Refill
import com.k1.gastracker.core.VolumeUnit
import com.k1.gastracker.core.fromKm
import com.k1.gastracker.core.fromLiters
import com.k1.gastracker.core.toKm
import com.k1.gastracker.core.toLiters
import com.k1.gastracker.core.buildDataset
import com.k1.gastracker.core.economySegments
import java.time.LocalDate

private sealed class HistoryItem {
    data class Header(val month: LocalDate, val spent: Double?, val currency: String) : HistoryItem()
    data class Row(val refill: Refill) : HistoryItem()
}

@Composable
fun HistoryScreen(state: UiState, actions: GasTrackerActions) {
    if (state.storageError != null && !state.historyWritable) {
        Column(
            Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(stringResource(R.string.history_unavailable))
        }
        return
    }
    if (state.refills.isEmpty()) {
        Column(
            Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(stringResource(R.string.no_refills_yet))
        }
        return
    }

    val economyByRefill = remember(state.refills) { economyByEndDate(state.refills) }
    val home = state.homeCurrency
    val rows = remember(state.refills, state.convertedCosts, home) {
        val sorted = state.refills.sortedWith(compareByDescending<Refill> { it.date }.thenByDescending { it.odometer ?: 0.0 })
        val out = mutableListOf<HistoryItem>()
        sorted.groupBy { it.date.withDayOfMonth(1) }.forEach { (month, group) ->
            val amounts = group.map { homeAmount(it, state.convertedCosts, home) }
            val spent = if (amounts.all { it == null }) null else amounts.filterNotNull().sum()
            out.add(HistoryItem.Header(month, spent, home))
            group.forEach { out.add(HistoryItem.Row(it)) }
        }
        out
    }
    val total = remember(state.refills, state.convertedCosts, home) {
        val amounts = state.refills.map { homeAmount(it, state.convertedCosts, home) }
        if (amounts.all { it == null }) null else amounts.filterNotNull().sum()
    }

    LazyColumn(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        item {
            Text(
                if (state.refills.size == 1) stringResource(R.string.history_summary_one, formatMoney(total, home))
                else stringResource(R.string.history_summary, state.refills.size, formatMoney(total, home)),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
        }
        items(rows) { item ->
            when (item) {
                is HistoryItem.Header -> MonthHeader(item)
                is HistoryItem.Row -> RefillRow(
                    refill = item.refill,
                    state = state,
                    economyLPer100 = economyByRefill[item.refill],
                    onEdit = { actions.startEditing(item.refill) },
                    onDelete = { actions.deleteRefill(item.refill) },
                )
            }
        }
        item { androidx.compose.foundation.layout.Spacer(Modifier.padding(36.dp)) }
    }
}

private fun homeAmount(refill: Refill, converted: Map<Refill, ConvertedCost>, home: String): Double? {
    val cost = refill.cost ?: return null
    if (refill.currency == home) return cost
    return (converted[refill] as? ConvertedCost.Ready)?.amount
}

private fun economyByEndDate(refills: List<Refill>): Map<Refill, Double> {
    val neutral = refills.map { it.copy(currency = "XXX", cost = null, interpolateCost = false) }
    val dataset = runCatching { buildDataset(neutral) }.getOrNull() ?: return emptyMap()
    val byDate = economySegments(dataset.samples).associate { it.endDate to it.volumeL / it.distanceKm * 100.0 }
    val out = mutableMapOf<Refill, Double>()
    refills.groupBy { it.date }.forEach { (date, group) ->
        val value = byDate[date] ?: return@forEach
        val owner = group.filter { it.fullTank }.maxByOrNull { it.odometer ?: 0.0 } ?: return@forEach
        out[owner] = value
    }
    return out
}

@Composable
private fun MonthHeader(header: HistoryItem.Header) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 12.dp)
            .semantics { heading() },
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(formatMonth(header.month), style = MaterialTheme.typography.titleSmall)
        header.spent?.let {
            Text(
                stringResource(R.string.history_month_total, formatMoney(it, header.currency)),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun RefillRow(
    refill: Refill,
    state: UiState,
    economyLPer100: Double?,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    val converted = state.convertedCosts[refill] as? ConvertedCost.Ready
    val vUnit = state.displayVolumeUnit
    val dUnit = state.displayDistanceUnit
    val liters = toLiters(refill.volume, refill.volumeUnit)
    val shownVolume = fromLiters(liters, vUnit)
    val volumeDecimals = if (vUnit == VolumeUnit.GALLON) 3 else 2
    val dateText = formatDate(refill.date)
    Card(
        onClick = onEdit,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 2.dp),
    ) {
        Column(Modifier.padding(start = 12.dp, end = 4.dp, top = 10.dp, bottom = 4.dp)) {
            Text(dateText, style = MaterialTheme.typography.titleSmall)
            Text(
                buildString {
                    append("${formatNumber(shownVolume, volumeDecimals)} ${vUnit.label}")
                    refill.cost?.let { cost ->
                        append("  ·  ${formatMoney(cost, refill.currency)}")
                        if (liters > 0) append("  ·  ${formatPricePerVolume(cost / liters, refill.currency, vUnit)}")
                    }
                },
                style = MaterialTheme.typography.bodyMedium,
            )
            if (converted != null && refill.currency != state.homeCurrency && refill.cost != null && refill.cost > 0) {
                val rate = converted.amount / refill.cost
                Text(
                    stringResource(
                        R.string.history_converted,
                        formatMoney(converted.amount, state.homeCurrency),
                        "1 ${refill.currency} = ${formatNumber(rate, 4, 2)} ${state.homeCurrency}",
                    ),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            val distanceLine = buildString {
                refill.odometer?.let {
                    append(stringResource(R.string.history_odometer, "${formatNumber(fromKm(toKm(it, refill.distanceUnit), dUnit), 0)} ${dUnit.label}"))
                }
                refill.distance?.let {
                    if (isNotEmpty()) append("  ·  ")
                    append(stringResource(R.string.history_driven, "${formatNumber(fromKm(toKm(it, refill.distanceUnit), dUnit), 1)} ${dUnit.label}"))
                }
            }
            if (distanceLine.isNotEmpty()) {
                Text(distanceLine, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            val tags = buildList {
                economyLPer100?.let { add(formatEconomy(it, state.economyUnit)) }
                if (!refill.fullTank) add(stringResource(R.string.partial_badge))
                if (refill.missedPrevious) add(stringResource(R.string.missed_badge))
                refill.station?.let { add(it) }
                refill.octane?.let { add(stringResource(R.string.history_octane, it.toString())) }
            }
            if (tags.isNotEmpty()) {
                Text(
                    tags.joinToString("  ·  "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            refill.note?.let {
                Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            val editLabel = stringResource(R.string.edit_fillup_from, dateText)
            val deleteLabel = stringResource(R.string.delete_fillup_from, dateText)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onEdit, modifier = Modifier.semantics { contentDescription = editLabel }) {
                    Text(stringResource(R.string.edit))
                }
                TextButton(onClick = onDelete, modifier = Modifier.semantics { contentDescription = deleteLabel }) {
                    Text(stringResource(R.string.delete), color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}
