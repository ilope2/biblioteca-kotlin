package ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

enum class Screen {
    MENU, LLIBRES, LECTORS, PRESTECS, RETORNS, CERCA
}

@Composable
fun MainMenu(
    currentScreen: Screen,
    onNavigate: (Screen) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "Sistema de Gestió de Biblioteca",
            style = MaterialTheme.typography.h4,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Button(
            onClick = { onNavigate(Screen.LLIBRES) },
            modifier = Modifier.fillMaxWidth(0.5f).padding(8.dp)
        ) {
            Text("Gestionar Llibres")
        }

        Button(
            onClick = { onNavigate(Screen.LECTORS) },
            modifier = Modifier.fillMaxWidth(0.5f).padding(8.dp)
        ) {
            Text("Gestionar Lectors")
        }

        Button(
            onClick = { onNavigate(Screen.PRESTECS) },
            modifier = Modifier.fillMaxWidth(0.5f).padding(8.dp)
        ) {
            Text("Fer Préstec")
        }

        Button(
            onClick = { onNavigate(Screen.RETORNS) },
            modifier = Modifier.fillMaxWidth(0.5f).padding(8.dp)
        ) {
            Text("Retornar Llibre")
        }

        Button(
            onClick = { onNavigate(Screen.CERCA) },
            modifier = Modifier.fillMaxWidth(0.5f).padding(8.dp)
        ) {
            Text("Cercar per Autor")
        }
    }
}