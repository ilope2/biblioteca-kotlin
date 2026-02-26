package models

class Lector(
    id: String,
    nom: String
) : Persona(id, nom) {
    private val llibresPrestats: MutableList<Llibre> = mutableListOf()

    fun prestarLlibre(llib: Llibre): Unit {
        if (llib.prestat) {
            println("✗ El llibre '${llib.titol}' ja està prestat")
        } else {
            llib.prestar()
            llibresPrestats.add(llib)
            println("✓ El lector $nom ha demanat prestat el llibre: ${llib.titol}")
        }
    }

    fun retornarLlibre(llib: Llibre): Unit {
        if (llibresPrestats.contains(llib)) {
            llib.retornar()
            llibresPrestats.remove(llib)
            println("✓ El lector $nom ha retornat el llibre: ${llib.titol}")
        } else {
            println("✗ El lector $nom no té aquest llibre en préstec")
        }
    }

    fun llistarPrestecs(): Unit {
        println("\n--- Préstecs de $nom ---")
        if (llibresPrestats.isEmpty()) {
            println("No té cap llibre en préstec")
        } else {
            llibresPrestats.forEach { llibre ->
                println("  • ${llibre.info()}")
            }
        }
    }

    // ========== AÑADE ESTOS DOS MÉTODOS ==========

    fun getLlibresPrestats(): List<Llibre> {
        return llibresPrestats.toList()
    }

    fun afegirLlibreSenseMissatge(llib: Llibre): Unit {
        llibresPrestats.add(llib)
    }
}