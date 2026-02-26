package ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import state.LibraryState

@Composable
fun ReturnScreen(
    state: LibraryState,
    onBack: () -> Unit
) {
    var idLector by remember { mutableStateOf("") }
    var idLlibre by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onBack) {
            Text("← Tornar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Retornar Llibre", style = MaterialTheme.typography.h5)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = idLector,
            onValueChange = { idLector = it },
            label = { Text("ID del lector") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = idLlibre,
            onValueChange = { idLlibre = it },
            label = { Text("ID del llibre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (state.retornarLlibre(idLector, idLlibre)) {
                    idLector = ""
                    idLlibre = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Retornar Llibre")
        }

        if (state.missatge.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                state.missatge,
                color = if (state.missatge.startsWith("✓")) Color.Green else Color.Red
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Llibres Prestats", style = MaterialTheme.typography.h6)

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(state.biblioteca.cataleg.values.filter { it.prestat }) { llibre ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    elevation = 2.dp,
                    backgroundColor = Color(0xFFFFEBEE)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("ID: ${llibre.id}", style = MaterialTheme.typography.body2)
                        Text(llibre.titol, style = MaterialTheme.typography.h6)
                        Text("Autor: ${llibre.autor}")
                    }
                }
            }
        }
    }
}