package EjercicioOpci

// Ejercicio Opcional 3: Calculadora de IMC con historial

import java.time.LocalDateTime

data class MedicionIMC(
    val peso: Double, // Peso en kilogramos
    val altura: Double, // Altura en metros
    val imc: Double, // Índice de Masa Corporal calculado
    val fecha: LocalDateTime = LocalDateTime.now() // Fecha de medición
)

class CalculadoraIMC {
    private val historial = mutableListOf<MedicionIMC>() // Lista de mediciones almacenadas

    fun agregarMedicion(peso: Double, altura: Double): String {
        if (peso <= 0 || altura <= 0) return "Peso y altura deben ser positivos." // Validación simple
        val imcCalculado = peso / (altura * altura) // Cálculo de IMC
        val medicion = MedicionIMC(peso, altura, imcCalculado) // Crea nueva medición
        historial.add(medicion) // Guarda medición en historial
        return String.format("IMC: %.2f - Categoría: %s", imcCalculado, categoriaIMC(imcCalculado)) // Devuelve resultado formateado
    }

    private fun categoriaIMC(imc: Double): String = when { // Clasifica IMC según OMS
        imc < 18.5 -> "Bajo peso"
        imc < 25.0 -> "Peso normal"
        imc < 30.0 -> "Sobrepeso"
        else -> "Obesidad"
    }

    fun mostrarHistorial() {
        if (historial.isEmpty()) {
            println("No hay historial de mediciones.") // Mensaje si no hay datos
            return
        }
        historial.forEach {
            println("${it.fecha}: Peso=${it.peso}kg, Altura=${it.altura}m, IMC=${"%.2f".format(it.imc)}, Categoría=${categoriaIMC(it.imc)}") // Muestra cada medición y categoría
        }
    }
}
