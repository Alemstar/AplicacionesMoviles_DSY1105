
import kotlinx.coroutines.*

fun main() = runBlocking {

    println("=== SISTEMA BOOKSMART ===")
    delay(3000)

    println("Catalogo disponible: ")
    GestorPrestamo.mostrarLibros()
    delay(3000)

    println("Seleccione libros para préstamo (números separados por coma): ")
    val libros = readLine().toString()
    println("Los libros seleccionados son: $libros")
    delay(3000)

    println("Tipo de usuario (estudiante/docente/externo): ")
    val tipoUsuario = readLine().toString()
    delay(3000)

    println("Validando solicitud...")
    delay(3000)

    GestorPrestamo.mostrarOpcionesSeleccionadas(libros)

    println("\n=== RESUMEN DEL PRESTAMO ===")
    GestorPrestamo.validarSolicitud(tipoUsuario)



}