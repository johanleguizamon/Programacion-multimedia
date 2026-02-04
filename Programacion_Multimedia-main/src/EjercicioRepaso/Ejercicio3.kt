data class Tarea(val id: Int, val descripcion: String, val completada: Boolean = false)

/*fun main() {
 // Inicializamos una lista del objeto Tarea
 val tareas = mutableListOf<Tarea>()
 // Variable que nos permite navegar de tarea en tarea
 val sigueinteId = 1

 // Bucle while con funcionalidad de asistente
 while (true) {
     print("\n=== Gestor de tarreas ===")
     print("1. Agregar tarea")
     print("2. Listar tarea")
     print("3. Marcar como completada")
     print("4. Eliminar tarea")
     print("5. Salir")
     print("Opcion: ")

     // Switch-case para elegir opcion
     when (readLine()?.toIntOrNull()) {
     }
  1-> {
         // Pedimos por la descripcion
         // print("Descripcion") = readLine() ?: continue
         // Añadimos a la lista una entrada con nuevos id y descripcion
         // tareas.add(Tarea(id=sigueinteId++, descripcion))
     2 -> {
         if (tareas.isEmpty()) {
             println("No hay tarea")

         } else {
             tareas.forEach { (id, descripcion, completada) ->
                 val estado = if (completada) "[/]" else "[]"
                 println("$estado")
         }


     }


     }
     3 -> {
         // Pedimos el id de la tarea modificador
         print("ID de tarea: ")
         val id = readLine()?.toIntOrNull() ?: continue
         // La busqueda del id dentro de la lista
         tareas.find { it.id == id }?.completada = true
         println("La tare")
     }




 }


}*/