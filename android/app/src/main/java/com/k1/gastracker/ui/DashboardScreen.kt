package com.k1.gastracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.k1.gastracker.R
import com.k1.gastracker.core.ConvertedCost
import com.k1.gastracker.core.Dataset
import com.k1.gastracker.core.PeriodKind
import com.k1.gastracker.core.Refill
import com.k1.gastracker.core.SUPPORTED_CURRENCIES
import com.k1.gastracker.core.WindowResult
import com.k1.gastracker.core.applyConvertedCost
import com.k1.gastracker.core.buildDataset
import com.k1.gastracker.core.economyFromLPer100Km
import com.k1.gastracker.core.efficiencySeries
import com.k1.gastracker.core.flowValue
import com.k1.gastracker.core.periodSeries
import com.k1.gastracker.core.priceSeries
import com.k1.gastracker.core.recentWindow
import com.k1.gastracker.core.STALE_AFTER_MIN_DAYS
import com.k1.gastracker.core.windowRatios
import com.k1.gastracker.core.yearlyView
import com.k1.gastracker.ui.components.Selector
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import java.util.Locale

private val PERIOD_DAYS = listOf(7.0, 30.4375, 365.0)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DashboardScreen(state: UiState, actions: GasTrackerActions) {
    val today = LocalDate.now()
    val periodLabels = listOf(
        stringResource(R.string.period_weekly),
        stringResource(R.string.period_monthly),
        stringResource(R.string.period_yearly),
    )
    val distanceUnit = state.displayDistanceUnit
    val volumeUnit = state.displayVolumeUnit
    val economyUnit = state.economyUnit

    var chartCurrency by rememberSaveable { mutableStateOf(state.homeCurrency) }
    LaunchedEffect(state.homeCurrency) { chartCurrency = state.homeCurrency }
    var chartCosts by remember { mutableStateOf<Map<Refill, ConvertedCost>>(emptyMap()) }

    LaunchedEffect(state.refills, chartCurrency) {
        chartCosts = actions.convertedCosts(chartCurrency)
    }

    val convertedRefills = remember(state.refills, chartCosts, chartCurrency) {
        state.refills.map { applyConvertedCost(it, chartCosts[it], chartCurrency) }
    }
    val dataset = remember(convertedRefills) {
        runCatching { buildDataset(convertedRefills) }.getOrDefault(Dataset(emptyList()))
    }

    var periodIndex by rememberSaveable { mutableIntStateOf(1) }
    val periodLabel = periodLabels[periodIndex]
    val periodDays = PERIOD_DAYS[periodIndex]

    val window = remember(dataset, today, periodIndex) {
        recentWindow(dataset.samples, today, primaryDays = if (periodIndex == 0) 28 else 90, expandedDays = 180)
    }
    val ratioSamples = remember(dataset, today, periodIndex) {
        if (periodIndex == 2) {
            val cutoff = today.minusDays(364)
            dataset.samples.filter { it.date >= cutoff }
        } else {
            dataset.samples.filter { it.date >= (window.start ?: today) }
        }
    }
    val ratios = remember(ratioSamples) { windowRatios(ratioSamples) }
    val lastFillDaysAgo = dataset.samples.maxOfOrNull { it.date }?.let { ChronoUnit.DAYS.between(it, today) } ?: 0L
    val allTime = remember(dataset) { windowRatios(dataset.samples) }
    val yearly = remember(dataset, today) { yearlyView(dataset.samples, today) }
    val economyPoints = remember(dataset) { efficiencySeries(dataset) }
    val lastTank = economyPoints.lastOrNull()
    val thisMonth = remember(dataset, today) {
        val start = today.withDayOfMonth(1)
        val costs = dataset.samples.filter { it.date >= start }.mapNotNull { it.cost }
        if (dataset.samples.none { it.date >= start }) 0.0 else costs.sum()
    }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        if (state.refills.isEmpty()) {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(stringResource(R.string.dash_empty_title), style = MaterialTheme.typography.titleMedium)
                    Text(stringResource(R.string.dash_empty_body), style = MaterialTheme.typography.bodyMedium)
                }
            }
            return@Column
        }

        state.fxError?.let { error ->
            Text(
                stringResource(R.string.fx_error, error),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
            )
        }
        if (state.fxUnavailableCount > 0) {
            Text(
                stringResource(R.string.fx_unavailable, state.fxUnavailableCount),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
            )
            OutlinedButton(onClick = actions::retryFx) {
                Text(stringResource(R.string.fx_retry))
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(stringResource(R.string.dash_currency), style = MaterialTheme.typography.bodyMedium)
            Selector(
                selected = chartCurrency,
                options = SUPPORTED_CURRENCIES,
                label = { it },
                onSelect = { chartCurrency = it },
                name = stringResource(R.string.dash_currency),
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard(
                stringResource(R.string.dash_economy_all),
                formatEconomy(allTime.lPer100Km, economyUnit),
                Modifier.weight(1f),
            )
            StatCard(
                stringResource(R.string.dash_last_tank),
                formatEconomy(lastTank?.lPer100Km, economyUnit),
                Modifier.weight(1f),
                caption = lastTank?.let { formatDate(it.date) },
            )
        }
        if (economyPoints.isEmpty()) {
            Text(
                stringResource(R.string.dash_need_two),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard(
                stringResource(R.string.dash_this_month),
                formatMoney(thisMonth, chartCurrency),
                Modifier.weight(1f),
            )
            StatCard(
                stringResource(R.string.dash_price),
                formatPricePerVolume(allTime.avgPricePerLiter, chartCurrency, volumeUnit),
                Modifier.weight(1f),
            )
        }

        Text(stringResource(R.string.dash_period_label), style = MaterialTheme.typography.titleSmall)
        FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            periodLabels.forEachIndexed { i, label ->
                FilterChip(selected = periodIndex == i, onClick = { periodIndex = i }, label = { Text(label) })
            }
        }
        Text(
            stringResource(R.string.based_on, windowCaption(window, today, periodIndex == 2, yearly.nRefills)),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        if (periodIndex == 2) {
            val firstInYear = dataset.samples.filter { it.date >= today.minusDays(364) }.minOfOrNull { it.date }
            val fullYear = firstInYear != null && ChronoUnit.DAYS.between(firstInYear, today) >= 330
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(
                    stringResource(R.string.past_year_spend),
                    formatMoney(yearly.actualCost, chartCurrency),
                    Modifier.weight(1f),
                )
                StatCard(
                    stringResource(R.string.past_year_distance),
                    formatDistance(yearly.actualDistanceKm, distanceUnit),
                    Modifier.weight(1f),
                )
            }
            if (!fullYear && yearly.extrapolatedCost != null) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    StatCard(
                        stringResource(R.string.yearly_average_spend),
                        formatMoney(yearly.extrapolatedCost, chartCurrency),
                        Modifier.weight(1f),
                        estimated = true,
                    )
                    StatCard(
                        stringResource(R.string.yearly_average_distance),
                        formatDistance(yearly.extrapolatedDistanceKm, distanceUnit),
                        Modifier.weight(1f),
                        estimated = yearly.extrapolatedDistanceKm != null,
                    )
                }
            }
            if (yearly.extrapolatedCost == null && yearly.nRefills > 0 && !fullYear) {
                Text(
                    stringResource(R.string.too_little_history, periodLabel.lowercase(Locale.getDefault())),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        } else if (window.canExtrapolate) {
            val spend = flowValue(window.costPerDay, periodDays)
            val distance = flowValue(window.distancePerDay, periodDays)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(
                    stringResource(R.string.period_spend, periodLabel),
                    formatMoney(spend, chartCurrency),
                    Modifier.weight(1f),
                    estimated = true,
                )
                StatCard(
                    stringResource(R.string.period_distance, periodLabel),
                    formatDistance(distance, distanceUnit),
                    Modifier.weight(1f),
                    estimated = true,
                )
            }
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard(stringResource(R.string.spend_in_view), formatMoney(window.totalCost, chartCurrency), Modifier.weight(1f))
                StatCard(
                    stringResource(R.string.distance_in_view),
                    formatDistance(window.totalDistanceKm, distanceUnit),
                    Modifier.weight(1f),
                )
            }
            if (window.nRefills > 0) {
                Text(
                    if (window.nRefills >= 2 && lastFillDaysAgo > STALE_AFTER_MIN_DAYS) stringResource(R.string.no_recent_fillups)
                    else stringResource(R.string.too_little_history, periodLabel.lowercase(Locale.getDefault())),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        if (ratioSamples.any { it.missedPrevious }) {
            Text(
                stringResource(R.string.missed_in_period),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard(
                stringResource(R.string.dash_economy_period),
                formatEconomy(ratios.lPer100Km, economyUnit),
                Modifier.weight(1f),
            )
            // Use the same basis as the spend and distance cards above, so the three always agree.
            val costPerKm = when {
                periodIndex == 2 && yearly.extrapolatedCost != null && (yearly.extrapolatedDistanceKm ?: 0.0) > 0 ->
                    yearly.extrapolatedCost!! / yearly.extrapolatedDistanceKm!!
                periodIndex == 2 && yearly.actualCost != null && (yearly.actualDistanceKm ?: 0.0) > 0 ->
                    yearly.actualCost!! / yearly.actualDistanceKm!!
                periodIndex != 2 && window.canExtrapolate && window.costPerDay != null && (window.distancePerDay ?: 0.0) > 0 ->
                    window.costPerDay!! / window.distancePerDay!!
                periodIndex != 2 && !window.canExtrapolate && window.totalCost != null && (window.totalDistanceKm ?: 0.0) > 0 ->
                    window.totalCost!! / window.totalDistanceKm!!
                else -> ratios.costPerKm
            }
            StatCard(
                stringResource(R.string.dash_cost_per_distance, distanceUnit.label),
                formatCostPerDistance(costPerKm, chartCurrency, distanceUnit),
                Modifier.weight(1f),
            )
        }

        val monthly = periodSeries(dataset, PeriodKind.MONTH).takeLast(12)
        ChartSection(title = stringResource(R.string.cost_per_month_chart) + " ($chartCurrency)") {
            LineChart(
                values = monthly.map { it.cost ?: 0.0 },
                labels = sparseLabels(monthly.map { monthShort(it.start) }),
                modifier = Modifier.fillMaxWidth().height(180.dp),
                padStart = 32.dp,
                contentDescription = stringResource(
                    R.string.chart_semantics,
                    stringResource(R.string.cost_per_month_chart),
                    monthly.size,
                    monthly.lastOrNull()?.cost?.let { formatMoney(it, chartCurrency) } ?: "-",
                ),
            )
        }

        val economyRecent = economyPoints.takeLast(26)
        val economyValues = economyRecent.map { economyFromLPer100Km(it.lPer100Km, economyUnit) }
        ChartSection(title = stringResource(R.string.dash_economy_chart, economyUnit.label)) {
            LineChart(
                values = economyValues,
                labels = sparseLabels(economyRecent.map { chartDateLabel(it.date) }, 4),
                modifier = Modifier.fillMaxWidth().height(180.dp),
                padStart = 32.dp,
                emptyLabel = stringResource(R.string.no_distance_data),
                contentDescription = stringResource(
                    R.string.chart_semantics,
                    stringResource(R.string.dash_economy_chart, economyUnit.label),
                    economyRecent.size,
                    economyRecent.lastOrNull()?.let { formatEconomy(it.lPer100Km, economyUnit) } ?: "-",
                ),
            )
        }

        val prices = priceSeries(dataset).takeLast(26)
        val priceTitle = stringResource(R.string.dash_price_chart, volumeUnit.label, chartCurrency)
        ChartSection(title = priceTitle) {
            LineChart(
                values = prices.map { pricePerUnitFromLiters(it.pricePerLiter, volumeUnit) },
                labels = sparseLabels(prices.map { chartDateLabel(it.date) }, 4),
                modifier = Modifier.fillMaxWidth().height(180.dp),
                padStart = 32.dp,
                emptyLabel = stringResource(R.string.no_cost_data),
                contentDescription = stringResource(
                    R.string.chart_semantics,
                    priceTitle,
                    prices.size,
                    prices.lastOrNull()?.let { formatPricePerVolume(it.pricePerLiter, chartCurrency, volumeUnit) } ?: "-",
                ),
            )
        }
    }
}

private fun monthShort(date: LocalDate): String =
    date.month.getDisplayName(java.time.format.TextStyle.SHORT, Locale.getDefault())


@Composable
private fun windowCaption(window: WindowResult, today: LocalDate, yearly: Boolean, yearlyCount: Int): String {
    if (yearly) {
        if (yearlyCount == 0) return stringResource(R.string.window_none_year)
        val count = if (yearlyCount == 1) stringResource(R.string.one_refill) else stringResource(R.string.n_refills, yearlyCount)
        return stringResource(R.string.window_last_year, count)
    }
    val start = window.start ?: return stringResource(R.string.window_none_recent)
    val refills = if (window.nRefills == 1) stringResource(R.string.one_refill) else stringResource(R.string.n_refills, window.nRefills)
    if (start == today) return stringResource(R.string.window_today, refills)
    return stringResource(R.string.window_since, chartDateLabel(start), refills)
}

@Composable
private fun ChartSection(title: String, content: @Composable () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            content()
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    estimated: Boolean = false,
    caption: String? = null,
) {
    val description = buildString {
        append(label)
        append(": ")
        append(if (value == "-") stringResource(R.string.not_enough_data) else value)
        if (estimated) append(", estimated")
        caption?.let { append(", ").append(it) }
    }
    Card(modifier.clearAndSetSemantics { contentDescription = description }) {
        Column(Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(
                if (value == "-") stringResource(R.string.not_enough_data) else value,
                style = if (value == "-") MaterialTheme.typography.bodyMedium else MaterialTheme.typography.titleMedium,
            )
            if (estimated && value != "-") {
                Text(
                    stringResource(R.string.metric_estimated),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            caption?.let {
                Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
