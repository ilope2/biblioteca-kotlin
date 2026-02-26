package models

class Llibre(
    val id: String,
    val titol: String,
    val autor: String,
    var prestat: Boolean = false
) {
    fun info(): String {
        val estat = if (prestat) "Prestat" else "Disponible"
        return "[$id] $titol - $autor ($estat)"
    }

    fun prestar(): Unit {
        prestat = true
    }

    fun retornar(): Unit {
        prestat = false
    }
}