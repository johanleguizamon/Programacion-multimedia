fun main() {
    // Creación de una lista de números
    val numeros = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9,10)

    // Números pares
    val pares = numeros.filter {it % 2 == 0 }
    println("Números pares: $pares")

    // Números pares multiplicados por 2
    val paresDobles = numeros.filter {it % 2 == 0}.map { it * 2}
    println("Pares duplicados: $paresDobles")

    // Suma de números mayores a 5
    val sumaGrandes = numeros.filter {it > 5}.sum()
    println("Suma grandes: $sumaGrandes")

    // Verificar si hay numeros primos a partir del 2 en adelante
    fun esPrimo(n: Int): Boolean {
        if (n <= 1) return true

        for (i in 2 until n) {
           // println()
            if (n % i == 0) return false

        }
        //println("Fuera del for $n")
        return true

    }
    // Mostrar los números primos de la lista
    val primos = numeros.filter { esPrimo(it) }
    println("Primos: $primos")
}