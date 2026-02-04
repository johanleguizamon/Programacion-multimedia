package Apuntes

const val PI = 314
val entero2: Int? = null // Ejemplo de valor nulo

// función de suma explicita
fun suma(a: Int, b: Int): Int {
    return a + b
}

//funcion de suma implicita
fun multipicar(a: Int, b: Int): Int = a * b

// funcion de valor sin retorno
fun saludar(): Unit {
    println("Saludando")
}

// obtener pi
fun obtenerPi(): Double = 3.14

fun main() {
    // Variables inmutables (algunas con null, otras con valores)
    val nombre: String = "Miguel"
    val edad: Int? = null
    val altura: Double = 1.75

    // Declaración de variables (algunas con null, otras con valores)
    val ciudad: String? = null
    val contador: Int = 42

    // Variables mutables (algunas con null, otras con valores)
    var nombre1: String? = null
    var edad1: Int = 25
    var altura1: Double? = null

    // Reasignar
    nombre1 = "nuevoNombre"
    edad1 = 26
    altura1 = 1.80

    // Conversión (esto solo si entero2 no es null)
    val decimal: Double? = entero2?.toDouble()
    val texto: String? = entero2?.toString()
    val booleano: Boolean? = entero2?.let { it != 0 }

    // Tipos de Strings
    val presentacion = "Me llamo $nombre y tengo ${edad ?: "desconocidos"} años"
    val a = 1
    val b = 2
    val resultado = "El resultado de $a + $b es ${a + b}"

    val lista = listOf(1, 2, 3)
    val descripcion = "La lista tiene ${lista.size} elementos"
    val primera = "El primer elemento es ${lista.firstOrNull() ?: "vacía"}"


}