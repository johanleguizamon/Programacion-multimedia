/*// Creación del objeto usuario
data class Usuraio(val nombre:String, val email:String, val edad: Int)

// Función que valida el nombre del usuario
fun validarNombre(nombre: String): Result<String>) {
    return if(nombre.length < 3) {
        Result.failure(Exception("El nombre debe de tener al menos 3 caracteres"))
    } else {
        Result.success()
    }
}
// Función que valida el email de usuario
fun validarEmail(email: String): Result<String> {
    return if(email.length < 3) {}
}*/