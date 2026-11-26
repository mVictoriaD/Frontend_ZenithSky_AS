package com.zenithsky.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.zenithsky.mobile.data.AirplaneType
import com.zenithsky.mobile.repository.ZenithRepository
import com.zenithsky.mobile.ui.theme.ZenithSkyTheme

class DisplayAirplaneTypesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val repository = ZenithRepository.create(this)
        setContent {
            ZenithSkyTheme {
                AirplaneTypesScreen(repository = repository, onBack = { finish() })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AirplaneTypesScreen(repository: ZenithRepository, onBack: () -> Unit) {
    val types by repository.airplaneTypes.collectAsState(initial = emptyList())
    var feedback by remember { mutableStateOf("Sincronizando catálogo...") }

    LaunchedEffect(Unit) {
        try {
            repository.refreshAirplaneTypes()
            feedback = "Catálogo actualizado desde ZenithSky.API"
        } catch (ex: Exception) {
            feedback = "No se pudo sincronizar. Se muestran datos locales. ${ex.message ?: ""}"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tipos de avión (${types.size})") },
                navigationIcon = { TextButton(onClick = onBack) { Text("‹ Volver") } }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(feedback, style = MaterialTheme.typography.bodySmall)
            if (types.isEmpty()) {
                Text("No hay tipos de avión guardados.")
            }
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(types, key = { it.typeId }) { type -> AirplaneTypeCard(type) }
            }
        }
    }
}

@Composable
private fun AirplaneTypeCard(type: AirplaneType) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(14.dp)) {
            Text(type.identifier, fontWeight = FontWeight.Bold)
            Text("ID: ${type.typeId}")
            Text(type.description)
        }
    }
}
