package EjercicioOpci

// Ejercicio Opcional 2: Aplicación de notas rápidas

import java.time.LocalDateTime

data class Nota(
    val id: Int, // Identificador único de la nota
    var titulo: String, // Título de la nota
    var contenido: String, // Contenido de la nota
    val fechaCreacion: LocalDateTime = LocalDateTime.now(), // Fecha de creación
    var importante: Boolean = false // Marca si la nota es importante
)

class GestorNotas {
    private val notas = mutableListOf<Nota>() // Lista mutable de notas
    private var siguienteId = 1 // Contador para asignar IDs

    fun crearNota(titulo: String, contenido: String) {
        notas.add(Nota(siguienteId++, titulo, contenido)) // Añade nueva nota con ID único
        println("Nota creada.")
    }

    fun buscarNotas(texto: String): List<Nota> =
        notas.filter { it.titulo.contains(texto, ignoreCase = true) || it.contenido.contains(texto, ignoreCase = true) } // Busca notas por texto

    fun marcarNotaImportante(id: Int): Boolean {
        val nota = notas.find { it.id == id } ?: return false // Busca nota por ID
        nota.importante = !nota.importante // Alterna marca de importancia
        return true
    }

    fun eliminarNota(id: Int): Boolean = notas.removeIf { it.id == id } // Elimina nota por ID

    fun listarNotas() {
        if (notas.isEmpty()) {
            println("No hay notas.") // Mensaje si no hay notas
            return
        }
        notas.sortedByDescending { it.fechaCreacion } // Ordena por fecha descendente
            .forEach { nota ->
                println("${nota.id}: ${nota.titulo} (Importante: ${nota.importante})") // Imprime resumen
                println("  ${nota.contenido}") // Imprime contenido
            }
    }
}
