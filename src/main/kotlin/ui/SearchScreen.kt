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
fun SearchScreen(
    state: LibraryState,
    onBack: () -> Unit
) {
    var autor by remember { mutableStateOf("") }
    var resultats by remember { mutableStateOf(emptyList<models.Llibre>()) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onBack) {
            Text("← Tornar")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Cercar per Autor", style = MaterialTheme.typography.h5)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = autor,
            onValueChange = { autor = it },
            label = { Text("Nom de l'autor") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                resultats = state.biblioteca.cercarPerAutor(autor)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cercar")
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (resultats.isNotEmpty()) {
            Text("Resultats (${resultats.size})", style = MaterialTheme.typography.h6)

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(resultats) { llibre ->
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
        } else if (autor.isNotEmpty()) {
            Text("No s'han trobat llibres d'aquest autor", color = Color.Gray)
        }
    }
}