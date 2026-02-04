package EjerciciosObli

data class Libro(
    val titulo: String,
    val autor: String,
    val aaPublicacion: Int,
    val disponible: Boolean
)

// Lista inicial de libros de la biblioteca
val biblioteca = listOf(
    Libro("Las hijas de la criada", "Sonsoles Ónega", 2023, true),
    Libro("Así habló Zaratustra", "Friedrich Nietzsche", 1883, true),
    Libro("Cien años de soledad", "Gabriel García Márquez", 1967, false),
    Libro("Entrevista con el vampiro", "Anne Rice", 1976, false)
)

// Busca los libros cuyo autor contenga el texto dado (sinb distinguir maýusculas/minúsculas)
fun buscarPorAutor(autorBusqueda: String): List<Libro> {
    return biblioteca.filter {
        it.autor.contains(autorBusqueda, ignoreCase = true)

    }
}

// Busca libros cuya fecha de publicación esté dentro del rango dado (incluído)
fun buscarPorRangoAa(aaMin: Int, aaMax: Int): List<Libro> {
    return biblioteca.filter {
        it.aaPublicacion in aaMin..aaMax
    }

}

// Devuelve solo los libros que están disponibles
fun librosDisponibles(): List<Libro> {
    return biblioteca.filter { it.disponible }
}

// Calcula y muestra estadísticas básicas de la biblioteca
fun calcularEstadisticas() {
    val toatlLibros = biblioteca.size
    val totalDisponibles = librosDisponibles().size
    println("Estadísticas de la biblioteca: $toatlLibros")
    println("Total de libros: $toatlLibros")
    println("Libros disponibles: $totalDisponibles")
}

// Ejemplo de uso para probar las funciones
fun main() {
    println("Buscar Libros de 'Sonsoles': ${buscarPorAutor("Sonsoles")}")
    println("Buscar libros entre 1500 y 2000: ${buscarPorRangoAa(1500, 2000)}")
    println("Libros disponibles: ${librosDisponibles()}")
    calcularEstadisticas()
}