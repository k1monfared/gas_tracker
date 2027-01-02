package com.k1.gastracker.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.k1.gastracker.R
import com.k1.gastracker.core.DistanceUnit
import com.k1.gastracker.core.EconomyUnit
import com.k1.gastracker.core.SUPPORTED_CURRENCIES
import com.k1.gastracker.core.VolumeUnit
import com.k1.gastracker.ui.components.Selector

@Composable
fun SettingsScreen(state: UiState, actions: GasTrackerActions) {
    val stamp = java.time.LocalDate.now().toString()
    val exportName = stringResource(R.string.export_filename_dated, stamp)
    val csvName = stringResource(R.string.export_csv_filename_dated, stamp)
    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        if (uri != null) actions.exportHistory(uri)
    }
    val csvLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/csv")) { uri ->
        if (uri != null) actions.exportCsv(uri)
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) actions.importHistory(uri)
    }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(stringResource(R.string.settings), style = MaterialTheme.typography.headlineSmall)
        Text(stringResource(R.string.settings_units), style = MaterialTheme.typography.titleSmall)
        SettingRow(label = stringResource(R.string.home_currency)) {
            Selector(state.homeCurrency, SUPPORTED_CURRENCIES, { it }, { actions.setHomeCurrency(it) }, name = stringResource(R.string.home_currency))
        }
        SettingRow(label = stringResource(R.string.default_distance_unit)) {
            Selector(state.displayDistanceUnit, DistanceUnit.entries, { it.label }, { actions.setDisplayDistanceUnit(it) }, name = stringResource(R.string.default_distance_unit))
        }
        SettingRow(label = stringResource(R.string.default_volume_unit)) {
            Selector(state.displayVolumeUnit, VolumeUnit.entries, { volumeChoiceLabel(it) }, { actions.setDisplayVolumeUnit(it) }, name = stringResource(R.string.default_volume_unit))
        }
        SettingRow(label = stringResource(R.string.economy_unit)) {
            Selector(state.economyUnit, EconomyUnit.entries, { it.label }, { actions.setEconomyUnit(it) }, name = stringResource(R.string.economy_unit))
        }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(stringResource(R.string.fx_rates), style = MaterialTheme.typography.titleSmall)
                if (state.fxLoading) {
                    Text(stringResource(R.string.fx_updating), style = MaterialTheme.typography.bodyMedium)
                }
                state.fxError?.let {
                    Text(
                        stringResource(R.string.fx_fetch_failed, it),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    OutlinedButton(onClick = actions::retryFx) { Text(stringResource(R.string.fx_retry)) }
                }
                if (!state.fxLoading && state.fxError == null) {
                    Text(stringResource(R.string.fx_cached), style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(stringResource(R.string.backup_restore), style = MaterialTheme.typography.titleSmall)
                Text(stringResource(R.string.backup_help_v2), style = MaterialTheme.typography.bodySmall)
                Button(
                    onClick = { exportLauncher.launch(exportName) },
                    enabled = state.historyWritable || state.storageError != null,
                    modifier = Modifier.fillMaxWidth(),
                ) { Text(stringResource(R.string.export_history)) }
                OutlinedButton(
                    onClick = { csvLauncher.launch(csvName) },
                    enabled = state.refills.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth(),
                ) { Text(stringResource(R.string.export_csv)) }
                OutlinedButton(
                    onClick = { importLauncher.launch(arrayOf("application/json", "text/plain", "*/*")) },
                    modifier = Modifier.fillMaxWidth(),
                ) { Text(stringResource(R.string.import_history)) }
                Text(stringResource(R.string.privacy_summary), style = MaterialTheme.typography.bodySmall)
            }
        }
        Spacer(Modifier.height(48.dp))
    }
}

@Composable
private fun SettingRow(label: String, control: @Composable () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(label, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            control()
        }
    }
}
