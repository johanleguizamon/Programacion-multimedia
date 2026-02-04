package EjercicioOpci

// Ejercicio Opcional 1: Juego de adivinanza de números

import kotlin.random.Random

fun juegoAdivinanza() {
    val numeroSecreto = Random.nextInt(1, 101) // Genera número aleatorio entre 1 y 100
    var intentos = 0 // Contador de intentos
    var adivinado = false // Estado de acierto del usuario

    println("Adivina el número entre 1 y 100")

    while (!adivinado) {
        print("Introduce tu intento: ")
        val entrada = readLine()
        val intento = entrada?.toIntOrNull() // Convierte entrada a entero o null

        if (intento == null) {
            println("Por favor, introduce un número válido.") // Validación de entrada
            continue
        }

        intentos++ // Incrementa contador

        when {
            intento < numeroSecreto -> println("El número es mayor.") // Indica pista mayor
            intento > numeroSecreto -> println("El número es menor.") // Indica pista menor
            else -> {
                println("¡Correcto! Has adivinado en $intentos intentos.") // Mensaje de éxito
                adivinado = true
            }
        }
    }
}
