package storage

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import dto.BibliotecaDTO
import dto.LectorDTO
import dto.LlibreDTO
import dto.PrestecDTO
import models.Biblioteca
import models.Lector
import models.Llibre
import java.io.File

object BibliotecaStorage {
    private const val FITXER_JSON = "biblioteca.json"
    private val gson: Gson = GsonBuilder().setPrettyPrinting().create()

    fun desarJSON(biblioteca: Biblioteca): Unit {
        try {
            // Convertir model a DTO
            val llibresDTO = biblioteca.cataleg.values.map {
                LlibreDTO(it.id, it.titol, it.autor, it.prestat)
            }

            val lectorsDTO = biblioteca.lectors.values.map {
                LectorDTO(it.id, it.nom)
            }

            // Extreure préstecs (quins llibres té cada lector)
            val prestecsDTO = mutableListOf<PrestecDTO>()
            biblioteca.lectors.values.forEach { lector ->
                lector.getLlibresPrestats().forEach { llibre ->
                    prestecsDTO.add(PrestecDTO(lector.id, llibre.id))
                }
            }

            val bibliotecaDTO = BibliotecaDTO(llibresDTO, lectorsDTO, prestecsDTO)

            // Guardar en JSON
            val json = gson.toJson(bibliotecaDTO)
            File(FITXER_JSON).writeText(json)

            println("✓ Dades guardades en JSON correctament")
        } catch (e: Exception) {
            println("✗ Error al guardar JSON: ${e.message}")
        }
    }

    fun carregarJSON(): Biblioteca {
        val biblioteca = Biblioteca()

        if (!File(FITXER_JSON).exists()) {
            println("⚠ No s'ha trobat el fitxer JSON. Es crearà un de nou.")
            return biblioteca
        }

        try {
            val json = File(FITXER_JSON).readText()
            val dto = gson.fromJson(json, BibliotecaDTO::class.java)

            // Reconstruir llibres
            dto.llibres.forEach { llibreDTO ->
                val llibre = Llibre(
                    id = llibreDTO.id,
                    titol = llibreDTO.titol,
                    autor = llibreDTO.autor,
                    prestat = llibreDTO.prestat
                )
                biblioteca.cataleg[llibre.id] = llibre
            }

            // Reconstruir lectors
            dto.lectors.forEach { lectorDTO ->
                val lector = Lector(
                    id = lectorDTO.id,
                    nom = lectorDTO.nom
                )
                biblioteca.lectors[lector.id] = lector
            }

            // Reconstruir préstecs
            dto.prestecs.forEach { prestecDTO ->
                val lector = biblioteca.lectors[prestecDTO.idLector]
                val llibre = biblioteca.cataleg[prestecDTO.idLlibre]

                if (lector != null && llibre != null) {
                    lector.afegirLlibreSenseMissatge(llibre)
                }
            }

            println("✓ Dades carregades des de JSON correctament")
        } catch (e: Exception) {
            println("✗ Error al carregar JSON: ${e.message}")
        }

        return biblioteca
    }

    // Métodos antiguos (ya no se usan pero los dejamos por compatibilidad)
    fun guardar(biblioteca: Biblioteca): Unit = desarJSON(biblioteca)
    fun carregar(): Biblioteca = carregarJSON()
}