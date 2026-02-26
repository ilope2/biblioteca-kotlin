package state

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import models.Biblioteca
import models.Lector
import models.Llibre
import storage.BibliotecaStorage

class LibraryState {
    var biblioteca by mutableStateOf(Biblioteca())
        private set

    var missatge by mutableStateOf("")
        private set

    init {
        carregarDades()
    }

    private fun carregarDades() {
        biblioteca = BibliotecaStorage.carregarJSON()
        if (biblioteca.cataleg.isEmpty() && biblioteca.lectors.isEmpty()) {
            // Dades per defecte
            biblioteca.afegirLlibre(Llibre("L001", "1984", "George Orwell"))
            biblioteca.afegirLlibre(Llibre("L002", "El Quixot", "Cervantes"))
            biblioteca.afegirLlibre(Llibre("L003", "Cent anys de solitud", "García Márquez"))
            biblioteca.registrarLector(Lector("R001", "Anna"))
            biblioteca.registrarLector(Lector("R002", "Joan"))
        }
    }

    fun guardarDades() {
        BibliotecaStorage.desarJSON(biblioteca)
        missatge = "✓ Dades guardades correctament"
    }

    fun afegirLlibre(id: String, titol: String, autor: String): Boolean {
        if (id.isBlank() || titol.isBlank() || autor.isBlank()) {
            missatge = "✗ Tots els camps són obligatoris"
            return false
        }
        val resultat = biblioteca.afegirLlibre(Llibre(id, titol, autor))
        if (resultat) {
            guardarDades()
            missatge = "✓ Llibre afegit correctament"
        } else {
            missatge = "✗ Ja existeix un llibre amb aquest ID"
        }
        return resultat
    }

    fun registrarLector(id: String, nom: String): Boolean {
        if (id.isBlank() || nom.isBlank()) {
            missatge = "✗ Tots els camps són obligatoris"
            return false
        }
        val resultat = biblioteca.registrarLector(Lector(id, nom))
        if (resultat) {
            guardarDades()
            missatge = "✓ Lector registrat correctament"
        } else {
            missatge = "✗ Ja existeix un lector amb aquest ID"
        }
        return resultat
    }

    fun prestarLlibre(idLector: String, idLlibre: String): Boolean {
        val lector = biblioteca.obtenirLector(idLector)
        val llibre = biblioteca.obtenirLlibre(idLlibre)

        if (lector == null) {
            missatge = "✗ Lector no trobat"
            return false
        }
        if (llibre == null) {
            missatge = "✗ Llibre no trobat"
            return false
        }
        if (llibre.prestat) {
            missatge = "✗ El llibre ja està prestat"
            return false
        }

        lector.prestarLlibre(llibre)
        guardarDades()
        missatge = "✓ Préstec realitzat correctament"
        return true
    }

    fun retornarLlibre(idLector: String, idLlibre: String): Boolean {
        val lector = biblioteca.obtenirLector(idLector)
        val llibre = biblioteca.obtenirLlibre(idLlibre)

        if (lector == null) {
            missatge = "✗ Lector no trobat"
            return false
        }
        if (llibre == null) {
            missatge = "✗ Llibre no trobat"
            return false
        }

        lector.retornarLlibre(llibre)
        guardarDades()
        missatge = "✓ Llibre retornat correctament"
        return true
    }

    fun netejarMissatge() {
        missatge = ""
    }
}