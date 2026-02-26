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
fun ReaderScreen(  // ← CORRECTO
    state: LibraryState,
    onBack: () -> Unit
) {
    var id by remember { mutableStateOf("") }
    var titol by remember { mutableStateOf("") }
    var autor by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onBack) {
            Text("← Tornar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Registrar Llibre", style = MaterialTheme.typography.h5)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = id,
            onValueChange = { id = it },
            label = { Text("ID del llibre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = titol,
            onValueChange = { titol = it },
            label = { Text("Títol") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = autor,
            onValueChange = { autor = it },
            label = { Text("Autor") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (state.afegirLlibre(id, titol, autor)) {
                    id = ""
                    titol = ""
                    autor = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Afegir Llibre")
        }

        if (state.missatge.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                state.missatge,
                color = if (state.missatge.startsWith("✓")) Color.Green else Color.Red
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Catàleg de Llibres", style = MaterialTheme.typography.h6)

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(state.biblioteca.cataleg.values.toList()) { llibre ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    elevation = 2.dp
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("ID: ${llibre.id}", style = MaterialTheme.typography.body2)
                        Text(llibre.titol, style = MaterialTheme.typography.h6)
                        Text("Autor: ${llibre.autor}")
                        Text(
                            if (llibre.prestat) "Estat: Prestat" else "Estat: Disponible",
                            color = if (llibre.prestat) Color.Red else Color.Green
                        )
                    }
                }
            }
        }
    }
}