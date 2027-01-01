package be.janataardbol.deelnemers.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import be.janataardbol.deelnemers.model.Activiteit
import be.janataardbol.deelnemers.model.ActiviteitType
import be.janataardbol.deelnemers.model.Dag

@Composable
fun DeelnemersScreen(viewModel: DeelnemersViewModel = viewModel()) {
    val activiteiten by viewModel.activiteiten.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Deelnemers") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                ActiviteitForm { activiteit ->
                    viewModel.voegActiviteitToe(activiteit)
                }
            }
            item {
                Text(
                    text = "Opgeslagen activiteiten (${activiteiten.size})",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            if (activiteiten.isEmpty()) {
                item {
                    Text("Nog geen activiteiten opgeslagen.")
                }
            }
            items(activiteiten, key = { it.id }) { activiteit ->
                ActiviteitItem(
                    activiteit = activiteit,
                    onVerwijder = { viewModel.verwijderActiviteit(activiteit.id) }
                )
            }
        }
    }
}

@Composable
private fun ActiviteitForm(onOpslaan: (Activiteit) -> Unit) {
    var dag by remember { mutableStateOf(Dag.WOENSDAG) }
    var type by remember { mutableStateOf(ActiviteitType.NATUURBEHEER) }
    var locatie by remember { mutableStateOf("") }
    var metDeBolster by remember { mutableStateOf(false) }
    var deelnemersDeBolster by remember { mutableStateOf("") }
    var deelnemersOverigen by remember { mutableStateOf("") }
    var aanvullendeInfo by remember { mutableStateOf("") }
    var locatieFout by remember { mutableStateOf(false) }

    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Nieuwe activiteit", style = MaterialTheme.typography.titleMedium)

            DropdownVeld(
                label = "Dag",
                waarde = dag.label,
                opties = Dag.entries.toList(),
                labelVan = { it.label },
                onSelecteer = { dag = it }
            )

            DropdownVeld(
                label = "Type activiteit",
                waarde = type.label,
                opties = ActiviteitType.entries.toList(),
                labelVan = { it.label },
                onSelecteer = { type = it }
            )

            OutlinedTextField(
                value = locatie,
                onValueChange = {
                    locatie = it
                    locatieFout = false
                },
                label = { Text("Locatie") },
                isError = locatieFout,
                supportingText = {
                    if (locatieFout) {
                        Text("Geef een locatie in.")
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = deelnemersOverigen,
                onValueChange = { deelnemersOverigen = alleenCijfers(it) },
                label = { Text("Aantal andere deelnemers") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Switch(
                    checked = metDeBolster,
                    onCheckedChange = { metDeBolster = it }
                )
                Text("In samenwerking met De Bolster")
            }

            if (metDeBolster) {
                OutlinedTextField(
                    value = deelnemersDeBolster,
                    onValueChange = { deelnemersDeBolster = alleenCijfers(it) },
                    label = { Text("Aantal deelnemers De Bolster") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }

            OutlinedTextField(
                value = aanvullendeInfo,
                onValueChange = { aanvullendeInfo = it },
                label = { Text("Aanvullende info") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Button(
                onClick = {
                    if (locatie.isBlank()) {
                        locatieFout = true
                    } else {
                        onOpslaan(
                            Activiteit(
                                dag = dag,
                                type = type,
                                locatie = locatie.trim(),
                                metDeBolster = metDeBolster,
                                deelnemersDeBolster = deelnemersDeBolster.toIntOrNull() ?: 0,
                                deelnemersOverigen = deelnemersOverigen.toIntOrNull() ?: 0,
                                aanvullendeInfo = aanvullendeInfo.trim()
                            )
                        )
                        locatie = ""
                        deelnemersDeBolster = ""
                        deelnemersOverigen = ""
                        aanvullendeInfo = ""
                        metDeBolster = false
                        locatieFout = false
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Activiteit opslaan")
            }
        }
    }
}

@Composable
private fun <T> DropdownVeld(
    label: String,
    waarde: String,
    opties: List<T>,
    labelVan: (T) -> String,
    onSelecteer: (T) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Button(onClick = { expanded = true }) {
            Text(waarde)
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            opties.forEach { optie ->
                DropdownMenuItem(
                    text = { Text(labelVan(optie)) },
                    onClick = {
                        onSelecteer(optie)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
private fun ActiviteitItem(activiteit: Activiteit, onVerwijder: () -> Unit) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${activiteit.type.label} — ${activiteit.dag.label}",
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f)
                )
                TextButton(onClick = onVerwijder) {
                    Text("Verwijderen")
                }
            }
            Text("Locatie: ${activiteit.locatie}")
            Text(deelnemersTekst(activiteit))
            if (activiteit.aanvullendeInfo.isNotBlank()) {
                HorizontalDivider()
                Text("Info: ${activiteit.aanvullendeInfo}")
            }
        }
    }
}

private fun alleenCijfers(tekst: String): String = tekst.filter { it.isDigit() }

private fun deelnemersTekst(activiteit: Activiteit): String = buildString {
    append("Deelnemers: ${activiteit.totaalAantalDeelnemers} totaal")
    append(" (${activiteit.deelnemersOverigen} anderen")
    if (activiteit.metDeBolster) {
        append(", ${activiteit.deelnemersDeBolster} De Bolster")
    }
    append(")")
}
