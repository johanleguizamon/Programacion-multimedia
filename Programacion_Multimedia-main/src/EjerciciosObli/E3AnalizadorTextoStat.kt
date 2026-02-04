package EjerciciosObli

data class EstadisticasTexto(
    val totalPalabras: Int,
    val frecuenciaPalabras: Map<String, Int>,
    val palabraMasFrecuente: String?,
    val longitudPromedio: Double
)

fun limpiarTexto(texto: String): String {
    // Convertir a minúsculas y eliminar puntuación con expresión regular
    return texto.lowercase().replace(Regex("[^a-záéíóúñü\\s]"), "")
}

fun analizarTexto(texto: String): EstadisticasTexto {
    val limpio = limpiarTexto(texto)
    val palabras = limpio.split("\\s+".toRegex()).filter { it.isNotEmpty() }

    val total = palabras.size
    val frecuencia = palabras.groupingBy { it }.eachCount()
    val palabraMax = frecuencia.maxByOrNull { it.value }?.key
    val longitudProm = if (total > 0) palabras.map { it.length }.average() else 0.0

    return EstadisticasTexto(total, frecuencia, palabraMax, longitudProm)
}

fun main() {
    val textoEjemplo = """
        En una noche fría de febrero, en el remoto pazo de Espíritu Santo en Galicia, dos niñas vieron la luz, Clara y Catalina, nacidas bajo el mismo techo pero con destinos diferentes. 
        Mientras el fuego ardía en la chimenea, el susurro de secretos familiares comenzaba a tejer una historia de venganza, poder y luchas en una época donde las mujeres debían encontrar 
        su lugar en un mundo dominado por hombres..
    """.trimIndent()

    val resultado = analizarTexto(textoEjemplo)

    println("Total palabras: ${resultado.totalPalabras}")
    println("Palabra más frecuente: ${resultado.palabraMasFrecuente}")
    println("Longitud promedio de palabras: ${"%.2f".format(resultado.longitudPromedio)}")
    println("Frecuencia de palabras:")
    resultado.frecuenciaPalabras.forEach { (palabra, freq) ->
        println("$palabra: $freq")
    }
}
