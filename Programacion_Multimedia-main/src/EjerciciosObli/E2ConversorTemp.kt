package EjerciciosObli

// Excepciones personalizadas para errores de temperatura
class TemperaturaNoValidaException(mensaje: String) : Exception(mensaje)

// Función para convertir Celsius a Fahrenheit
fun celsiusAFahrenheit(celsius: Double): Double {
    return celsius * 9 / 5 + 32
}

// Función para convertir Kelvin a Celsius
fun kelvinACelsius(kelvin: Double): Double {
    return kelvin - 273.15
}

// Función para validar temperaturas según escala
fun validarTemperatura(temperatura: Double, escala: String) {
    when (escala) {
        "C" -> if (temperatura < -273.15) throw TemperaturaNoValidaException("Temperatura Celsius no puede ser menor que -273.15")
        "K" -> if (temperatura < 0.0) throw TemperaturaNoValidaException("Temperatura Kelvin no puede ser menor que 0")
        else -> throw TemperaturaNoValidaException("Escala no reconocida")
    }
}

// Función para convertir y validar temperatura
fun convertirTemperatura(valor: Double, desde: String, hacia: String): Double {
    validarTemperatura(valor, desde)
    return when (Pair(desde, hacia)) {
        Pair("C", "F") -> celsiusAFahrenheit(valor)
        Pair("K", "C") -> kelvinACelsius(valor)
        else -> throw IllegalArgumentException("Conversión $desde a $hacia no soportada")
    }
}

// Menú interactivo para múltiples conversiones
fun menuIteractivo() {
    println("Bienvenido al conversor de temperaturas")
    while (true) {
        println("\nSeleccione una opción:")
        println("1 - Convertir Celsius a Fahrenheit")
        println("2 - Convertir Kelvin a Celsius")
        println("0 - Salir")

        when (readLine()?.trim()) {
            "1" -> {
                print("Ingrese temperatura en Celsius: ")
                val input = readLine()
                val temp = input?.toDoubleOrNull()
                if (temp == null) {
                    println("Entrada inválida. Por favor, ingrese un número.")
                    continue
                }
                try {
                    val resultado = convertirTemperatura(temp, "C", "F")
                    println("$temp °C = $resultado °F")
                } catch (e: TemperaturaNoValidaException) {
                    println("Error: ${e.message}")
                }
            }

            "2" -> {
                print("Ingrese temperatura en Kelvin: ")
                val input = readLine()
                val temp = input?.toDoubleOrNull()
                if (temp == null) {
                    println("Entrada inválida. Por favor, ingrese un número.")
                    continue
                }
                try {
                    val resultado = convertirTemperatura(temp, "K", "C")
                    println("$temp K = $resultado °C")
                } catch (e: TemperaturaNoValidaException) {
                    println("Error: ${e.message}")
                }
            }

            "0" -> {
                println("Gracias por usar el conversor. ¡Adiós!")
                break
            }

            else -> println("Opción inválida, por favor seleccione 1, 2 o 0.")
        }
    }
}

// Función principal
fun main() {
    menuIteractivo()
}
