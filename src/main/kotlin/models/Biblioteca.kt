package models

class Biblioteca {
    val cataleg = mutableMapOf<String, Llibre>()
    val lectors = mutableMapOf<String, Lector>()

    fun afegirLlibre(llib: Llibre): Boolean {
        return if (cataleg.containsKey(llib.id)) {
            println("✗ Ja existeix un llibre amb l'ID '${llib.id}'")
            false
        } else {
            cataleg[llib.id] = llib
            println("✓ S'ha afegit el llibre: ${llib.titol} [${llib.id}]")
            true
        }
    }

    fun registrarLector(lect: Lector): Boolean {
        return if (lectors.containsKey(lect.id)) {
            println("✗ Ja existeix un lector amb l'ID '${lect.id}'")
            false
        } else {
            lectors[lect.id] = lect
            println("✓ S'ha registrat el lector ${lect.nom} [${lect.id}]")
            true
        }
    }

    fun llistarDisponibles(): Unit {
        println("\n--- Llibres Disponibles ---")
        val disponibles = cataleg.values.filter { !it.prestat }

        if (disponibles.isEmpty()) {
            println("No hi ha llibres disponibles")
        } else {
            disponibles.forEach { llibre ->
                println("  ${llibre.info()}")
            }
        }
    }

    fun cercarPerAutor(autor: String): List<Llibre> {
        val trobats = cataleg.values.filter {
            it.autor.contains(autor, ignoreCase = true)
        }

        if (trobats.isEmpty()) {
            println("\nNo s'han trobat llibres de l'autor '$autor'")
        } else {
            println("\n--- Llibres de '$autor' ---")
            trobats.forEach { println("  ${it.info()}") }
        }

        return trobats
    }

    fun obtenirLlibre(id: String): Llibre? {
        return cataleg[id]
    }

    fun obtenirLector(id: String): Lector? {
        return lectors[id]
    }

    fun llistarTotsElsLlibres(): Unit {
        println("\n--- Catàleg Complet ---")
        if (cataleg.isEmpty()) {
            println("El catàleg està buit")
        } else {
            cataleg.values.forEach { println("  ${it.info()}") }
        }
    }

    fun llistarTotsElsLectors(): Unit {
        println("\n--- Lectors Registrats ---")
        if (lectors.isEmpty()) {
            println("No hi ha lectors registrats")
        } else {
            lectors.values.forEach { println("  [${it.id}] ${it.nom}") }
        }
    }
}