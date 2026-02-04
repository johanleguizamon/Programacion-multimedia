package EjerciciosObli


// Representa un contacto de la agenda con un flag para marcarlo como favorito.
data class Contacto(
    val nombre: String,
    val email: String,
    val telefono: String,
    var favorito: Boolean = false
)

// Regex compiladas una vez para evitar recrearlas en cada llamada.
private val EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$".toRegex()
private val TELEFONO_REGEX = "^[0-9+\\s()-]{7,15}$".toRegex()


//Valida un email con una expresión regular sencilla.
//Devuelve true si el formato parece válido, false en caso contrario.

fun validarEmail(email: String): Boolean =
    EMAIL_REGEX.matches(email)


//Valida un número de teléfono permitiendo dígitos y algunos símbolos.
//Devuelve true si el formato parece válido, false en caso contrario.
fun validarTelefono(telefono: String): Boolean =
    TELEFONO_REGEX.matches(telefono)


//Crea un contacto validando los datos de entrada.
//Usa Result para devolver éxito o fallo con mensaje de error.

fun crearContacto(nombre: String, email: String, telefono: String): Result<Contacto> {
    if (nombre.isBlank()) {
        return Result.failure(IllegalArgumentException("El nombre no puede estar vacío"))
    }
    if (!validarEmail(email)) {
        return Result.failure(IllegalArgumentException("Email inválido"))
    }
    if (!validarTelefono(telefono)) {
        return Result.failure(IllegalArgumentException("Teléfono inválido"))
    }
    return Result.success(Contacto(nombre.trim(), email.trim(), telefono.trim()))
}

// Agenda en memoria; en aplicaciones reales sería mejor encapsularla en una clase/repositorio.
val agenda = mutableListOf<Contacto>()

//Busca contactos cuyo nombre contiene la cadena indicada (ignorando mayúsculas/minúsculas).
fun buscarPorNombre(query: String): List<Contacto> =
    agenda.filter { it.nombre.contains(query, ignoreCase = true) }


//Devuelve solo los contactos marcados como favoritos.
fun obtenerFavoritos(): List<Contacto> =
    agenda.filter { it.favorito }

//Devuelve una nueva lista de contactos ordenados alfabéticamente por nombre.
fun obtenerOrdenados(): List<Contacto> =
    agenda.sortedBy { it.nombre.lowercase() }

//Alterna el estado de favorito del contacto en la posición indicada.
//Devuelve true si la operación tiene éxito y false si el índice es inválido.

fun toggleFavorito(indice: Int): Boolean {
    if (indice !in agenda.indices) return false
    agenda[indice].favorito = !agenda[indice].favorito
    return true
}


//Elimina el contacto en la posición indicada.
//Devuelve true si se elimina correctamente, false si el índice es inválido.
fun eliminarContacto(indice: Int): Boolean {
    if (indice !in agenda.indices) return false
    agenda.removeAt(indice)
    return true
}

//Muestra por consola la lista de contactos recibida.
//Si la lista está vacía informa al usuario.
fun mostrarContactos(lista: List<Contacto>) {
    if (lista.isEmpty()) {
        println("No hay contactos para mostrar.")
        return
    }
    lista.forEachIndexed { index, c ->
        println(
            "$index - ${c.nombre} | Email: ${c.email} | " +
                    "Tel: ${c.telefono} | Favorito: ${if (c.favorito) "Sí" else "No"}"
        )
    }
}

//Muestra el menú principal y gestiona la interacción con el usuario.
fun menuInteractivo() {
    while (true) {
        println(
            """
            
            --- Gestor de Contactos ---
            1 - Agregar contacto
            2 - Buscar contacto por nombre
            3 - Listar contactos favoritos
            4 - Listar todos ordenados
            5 - Marcar/Desmarcar favorito
            6 - Eliminar contacto
            0 - Salir
            """.trimIndent()
        )
        print("Elige una opción: ")

        when (readLine()?.trim()) {
            "1" -> agregarContactoDesdeConsola()
            "2" -> buscarContactoDesdeConsola()
            "3" -> listarFavoritosDesdeConsola()
            "4" -> listarOrdenadosDesdeConsola()
            "5" -> marcarDesmarcarFavoritoDesdeConsola()
            "6" -> eliminarContactoDesdeConsola()
            "0" -> {
                println("Saliendo del gestor...")
                break
            }
            else -> println("Opción no válida")
        }
    }
}


//Lee los datos desde la consola, intenta crear el contacto
//y lo añade a la agenda si es válido.

fun agregarContactoDesdeConsola() {
    print("Nombre: ")
    val nombre = readLine().orEmpty()
    print("Email: ")
    val email = readLine().orEmpty()
    print("Teléfono: ")
    val telefono = readLine().orEmpty()

    val resultado = crearContacto(nombre, email, telefono)
    resultado.onSuccess {
        agenda.add(it)
        println("Contacto agregado exitosamente")
    }.onFailure {
        println("Error: ${it.message}")
    }
}

//Lee un nombre de búsqueda por consola y muestra los resultados.
fun buscarContactoDesdeConsola() {
    print("Nombre para buscar: ")
    val query = readLine().orEmpty()
    val resultados = buscarPorNombre(query)
    mostrarContactos(resultados)
}

//Obtiene y muestra los favoritos.
fun listarFavoritosDesdeConsola() {
    val favoritos = obtenerFavoritos()
    mostrarContactos(favoritos)
}

//Obtiene y muestra todos los contactos ordenados por nombre.
fun listarOrdenadosDesdeConsola() {
    val ordenados = obtenerOrdenados()
    mostrarContactos(ordenados)
}

//Pide un índice y alterna el marcador de favorito del contacto.
fun marcarDesmarcarFavoritoDesdeConsola() {
    print("Índice del contacto a marcar/desmarcar favorito: ")
    val indice = readLine()?.toIntOrNull()
    if (indice == null || !toggleFavorito(indice)) {
        println("Índice inválido")
    } else {
        println("Contacto actualizado")
    }
}

//Pide un índice y elimina el contacto correspondiente
fun eliminarContactoDesdeConsola() {
    print("Índice del contacto a eliminar: ")
    val indice = readLine()?.toIntOrNull()
    if (indice == null || !eliminarContacto(indice)) {
        println("Índice inválido")
    } else {
        println("Contacto eliminado")
    }
}

//Punto de entrada principal del programa.

fun main() {
    menuInteractivo()
}
