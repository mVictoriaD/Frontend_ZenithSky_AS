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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import com.zenithsky.mobile.data.Airplane
import com.zenithsky.mobile.data.Airline
import com.zenithsky.mobile.data.AirplaneType
import com.zenithsky.mobile.repository.ZenithRepository
import com.zenithsky.mobile.ui.theme.ZenithSkyTheme
import kotlinx.coroutines.launch

class DisplayAirplanesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = ZenithRepository.create(this)
        setContent {
            ZenithSkyTheme {
                AirplanesScreen(repository = repository, onBack = { finish() })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AirplanesScreen(repository: ZenithRepository, onBack: () -> Unit) {
    val airplanes by repository.airplanes.collectAsState(initial = emptyList())
    val airlines by repository.airlines.collectAsState(initial = emptyList())
    val types by repository.airplaneTypes.collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()

    var feedback by remember { mutableStateOf("Sincronizando información...") }
    var showForm by remember { mutableStateOf(false) }
    var selectedAirplane by remember { mutableStateOf<Airplane?>(null) }
    var deleteTarget by remember { mutableStateOf<Airplane?>(null) }


    LaunchedEffect(Unit) {

        val errores = mutableListOf<String>()

        try {
            repository.refreshAirlines()
        } catch (ex: Exception) {
            errores.add("Error en aerolíneas: ${ex.message}")
        }

        try {
            repository.refreshAirplaneTypes()
        } catch (ex: Exception) {
            errores.add("Error en tipos de avión: ${ex.message}")
        }

        try {
            repository.refreshAirplanes()
        } catch (ex: Exception) {
            errores.add("Error en aviones: ${ex.message}")
        }

        feedback = if (errores.isEmpty()) {
            "Catálogos y aviones sincronizados correctamente."
        } else {
            "Problemas de sincronización:\n${errores.joinToString("\n")}"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Aviones (${airplanes.size})") },
                navigationIcon = { TextButton(onClick = onBack) { Text("‹ Volver") } }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                selectedAirplane = null
                showForm = true
            }) { Text("+") }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 12.dp)
        ) {
            Text(feedback, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(8.dp))
            if (airplanes.isEmpty()) {
                Text("No hay aviones guardados. Pulsa + para registrar uno.", modifier = Modifier.padding(16.dp))
            }
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(airplanes, key = { it.airplaneId }) { airplane ->
                    AirplaneCard(
                        airplane = airplane,
                        onEdit = { selectedAirplane = airplane; showForm = true },
                        onDelete = { deleteTarget = airplane }
                    )
                }
            }
        }
    }

    if (showForm) {
        AirplaneFormDialog(
            airplane = selectedAirplane,
            types = types,
            airlines = airlines,
            onDismiss = { showForm = false },
            onSave = { capacity, typeId, airlineId ->
                scope.launch {
                    try {
                        val current = selectedAirplane
                        if (current == null) {
                            repository.createAirplane(capacity, typeId, airlineId)
                            feedback = "Avión registrado correctamente."
                        } else {
                            repository.updateAirplane(current.airplaneId, capacity, typeId, airlineId)
                            feedback = "Avión actualizado correctamente."
                        }
                        showForm = false
                    } catch (ex: Exception) {
                        feedback = ex.message ?: "No fue posible guardar el avión."
                    }
                }
            }
        )
    }

    deleteTarget?.let { airplane ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            title = { Text("Eliminar avión") },
            text = { Text("¿Deseas eliminar el avión #${airplane.airplaneId}?") },
            confirmButton = {
                Button(onClick = {
                    scope.launch {
                        try {
                            repository.deleteAirplane(airplane.airplaneId)
                            feedback = "Avión eliminado correctamente."
                        } catch (ex: Exception) {
                            feedback = ex.message ?: "No fue posible eliminar el avión."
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
private fun AirplaneCard(airplane: Airplane, onEdit: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(14.dp)) {
            Text("Avión #${airplane.airplaneId}", fontWeight = FontWeight.Bold)
            Text("Capacidad: ${airplane.capacity} pasajeros")
            Text("Tipo: ${airplane.typeIdentifier} (ID ${airplane.typeId})")
            Text("Aerolínea: ${airplane.airlineName} (${airplane.airlineIata})")
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onEdit) { Text("Editar") }
                TextButton(onClick = onDelete) { Text("Eliminar") }
            }
        }
    }
}

@Composable
private fun AirplaneFormDialog(
    airplane: Airplane?,
    types: List<AirplaneType>,
    airlines: List<Airline>,
    onDismiss: () -> Unit,
    onSave: (capacity: Int, typeId: Int, airlineId: Int) -> Unit
) {
    var capacity by remember(airplane?.airplaneId) { mutableStateOf(airplane?.capacity?.toString() ?: "") }
    var typeId by remember(airplane?.airplaneId, types.size) {
        mutableStateOf(airplane?.typeId ?: types.firstOrNull()?.typeId ?: 0)
    }
    var airlineId by remember(airplane?.airplaneId, airlines.size) {
        mutableStateOf(airplane?.airlineId ?: airlines.firstOrNull()?.airlineId ?: 0)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (airplane == null) "Registrar avión" else "Editar avión") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = capacity,
                    onValueChange = { capacity = it.filter(Char::isDigit) },
                    label = { Text("Capacidad de pasajeros") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                IntSelector(
                    label = "Tipo de avión",
                    selectedId = typeId,
                    options = types.map { it.typeId to "${it.identifier} - ${it.description}" },
                    onSelected = { typeId = it }
                )
                IntSelector(
                    label = "Aerolínea",
                    selectedId = airlineId,
                    options = airlines.map { it.airlineId to "${it.iata} - ${it.airlineName}" },
                    onSelected = { airlineId = it }
                )
                if (types.isEmpty() || airlines.isEmpty()) {
                    Text("Primero sincroniza los catálogos de tipos y aerolíneas.", color = MaterialTheme.colorScheme.error)
                }
            }
        },
        confirmButton = {
            Button(
                enabled = (capacity.toIntOrNull() ?: 0) > 0 && typeId > 0 && airlineId > 0,
                onClick = { onSave(capacity.toInt(), typeId, airlineId) }
            ) { Text("Guardar") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancelar") } }
    )
}

@Composable
private fun IntSelector(
    label: String,
    selectedId: Int,
    options: List<Pair<Int, String>>,
    onSelected: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedText = options.firstOrNull { it.first == selectedId }?.second ?: "Selecciona una opción"
    androidx.compose.foundation.layout.Box {
        OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
            Text("$label: $selectedText")
        }
        androidx.compose.material3.DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                androidx.compose.material3.DropdownMenuItem(
                    text = { Text(option.second) },
                    onClick = { onSelected(option.first); expanded = false }
                )
            }
        }
    }
}
