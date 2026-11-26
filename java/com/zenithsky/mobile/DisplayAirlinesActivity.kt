package com.zenithsky.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.zenithsky.mobile.data.Airline
import com.zenithsky.mobile.repository.ZenithRepository
import com.zenithsky.mobile.ui.theme.ZenithSkyTheme
import kotlinx.coroutines.launch

private val weight: Any
    get() {
        TODO()
    }

class DisplayAirlinesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = ZenithRepository.create(this)
        setContent {
            ZenithSkyTheme {
                AirlinesScreen(repository = repository, onBack = { finish() })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AirlinesScreen(repository: ZenithRepository, onBack: () -> Unit) {
    val airlines by repository.airlines.collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var feedback by remember { mutableStateOf("Sincronizando información...") }
    var showForm by remember { mutableStateOf(false) }
    var selectedAirline by remember { mutableStateOf<Airline?>(null) }
    var deleteTarget by remember { mutableStateOf<Airline?>(null) }

    LaunchedEffect(Unit) {
        try {
            repository.refreshAirlines()
            feedback = "Información sincronizada con ZenithSky.API"
        } catch (ex: Exception) {
            feedback = "No se pudo sincronizar. Se muestran los datos locales. ${ex.message ?: ""}"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Aerolíneas (${airlines.size})") },
                navigationIcon = { TextButton(onClick = onBack) { Text("‹ Volver") } }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                selectedAirline = null
                showForm = true
            }) { Text("+") }
        }
    ) { innerPadding ->
        Column(Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 12.dp)) {
            Text(feedback, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(8.dp))
            if (airlines.isEmpty()) {
                Text("No hay aerolíneas guardadas. Pulsa + para registrar una.", modifier = Modifier.padding(16.dp))
            }
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(airlines, key = { it.airlineId }) { airline ->
                    AirlineCard(
                        airline = airline,
                        onEdit = { selectedAirline = airline; showForm = true },
                        onDelete = { deleteTarget = airline }
                    )
                }
            }
        }
    }

    if (showForm) {
        AirlineFormDialog(
            airline = selectedAirline,
            onDismiss = { showForm = false },
            onSave = { iata, name, airportId ->
                scope.launch {
                    try {
                        val current = selectedAirline
                        if (current == null) {
                            repository.createAirline(iata, name, airportId)
                            feedback = "Aerolínea registrada correctamente."
                        } else {
                            repository.updateAirline(current.airlineId, iata, name, airportId)
                            feedback = "Aerolínea actualizada correctamente."
                        }
                        showForm = false
                    } catch (ex: Exception) {
                        feedback = ex.message ?: "No fue posible guardar la aerolínea."
                    }
                }
            }
        )
    }

    deleteTarget?.let { airline ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text("Eliminar aerolínea") },
            text = { Text("¿Deseas eliminar ${airline.airlineName}? Si tiene aviones asignados, el backend rechazará la operación.") },
            confirmButton = {
                Button(onClick = {
                    scope.launch {
                        try {
                            repository.deleteAirline(airline.airlineId)
                            feedback = "Aerolínea eliminada correctamente."
                        } catch (ex: Exception) {
                            feedback = ex.message ?: "No fue posible eliminar la aerolínea."
                        }
                        deleteTarget = null
                    }
                }) { Text("Eliminar") }
            },
            dismissButton = { TextButton(onClick = { deleteTarget = null }) { Text("Cancelar") } }
        )
    }
}

@Composable
private fun AirlineCard(airline: Airline, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(14.dp)) {
            Text("${airline.iata} - ${airline.airlineName}", fontWeight = FontWeight.Bold)
            Text("ID de aerolínea: ${airline.airlineId}")
            Text("Aeropuerto base: ${airline.baseAirportName}")
            Text("IATA/ICAO: ${airline.baseAirportIata} / ${airline.baseAirportIcao}")
            Text("ID del aeropuerto: ${airline.baseAirportId}")
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onEdit) { Text("Editar") }
                TextButton(onClick = onDelete) { Text("Eliminar") }
            }
        }
    }
}

@Composable
private fun AirlineFormDialog(
    airline: Airline?,
    onDismiss: () -> Unit,
    onSave: (iata: String, name: String, baseAirportId: Int) -> Unit
) {
    var iata by remember(airline?.airlineId) { mutableStateOf(airline?.iata ?: "") }
    var name by remember(airline?.airlineId) { mutableStateOf(airline?.airlineName ?: "") }
    var airportId by remember(airline?.airlineId) {
        mutableStateOf(airline?.baseAirportId?.takeIf { it > 0 }?.toString() ?: "")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (airline == null) "Registrar aerolínea" else "Editar aerolínea") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = iata,
                    onValueChange = { iata = it.uppercase().filter(Char::isLetter).take(2) },
                    label = { Text("Código IATA (2 letras)") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it.take(100) },
                    label = { Text("Nombre de la aerolínea") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = airportId,
                    onValueChange = { airportId = it.filter(Char::isDigit) },
                    label = { Text("ID del aeropuerto base") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                Text("Consulta GET /api/airports en Swagger para conocer los ID de aeropuerto disponibles.", style = MaterialTheme.typography.bodySmall)
            }
        },
        confirmButton = {
            Button(
                enabled = iata.length == 2 && name.isNotBlank() && (airportId.toIntOrNull() ?: 0) > 0,
                onClick = { onSave(iata, name.trim(), airportId.toInt()) }
            ) { Text("Guardar") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}
