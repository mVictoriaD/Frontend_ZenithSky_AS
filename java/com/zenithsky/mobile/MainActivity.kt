package com.zenithsky.mobile

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zenithsky.mobile.ui.theme.ZenithSkyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ZenithSkyTheme {
                HomeScreen(
                    onAirplanes = { open(DisplayAirplanesActivity::class.java) },
                    onAirlines = { open(DisplayAirlinesActivity::class.java) },
                    onTypes = { open(DisplayAirplaneTypesActivity::class.java) }
                )
            }
        }
    }

    private fun open(screen: Class<*>) {
        startActivity(Intent(this, screen))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(
    onAirplanes: () -> Unit,
    onAirlines: () -> Unit,
    onTypes: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(" II ciclo, 2026") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Administración de flota",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Consulta y administra la información de ZenithSky.",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(4.dp))
            MenuCard("Aviones", "Crear, consultar, editar y eliminar aviones", onAirplanes)
            MenuCard("Aerolíneas", "Administrar aerolíneas y su aeropuerto base", onAirlines)
            MenuCard("Tipos de avión", "Consultar el catálogo de tipos disponibles", onTypes)
            Spacer(Modifier.weight(1f))
            Text(
                "Los datos se consultan desde la API y se conservan localmente con Room.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun MenuCard(title: String, description: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            Text(description, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(10.dp))
            Button(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
                Text("Abrir")
            }
        }
    }
}
