sealed class EstadoPrestamo {

    object Pendiente : EstadoPrestamo()
    object EnPrestamo : EstadoPrestamo()
    object Devuelto : EstadoPrestamo()
    data class Error(val mensaje: String) : EstadoPrestamo()

    fun manejarEstadoPrestamo(resultado: EstadoPrestamo) {
        when (resultado) {
            is Pendiente -> println("Estado: Pendiente")
            is EnPrestamo -> println("Estado: En prestamo")
            is Devuelto -> println("Estado: Devuelto")
            is Error -> println("Estado: ${resultado.mensaje}")
        }
    }
}

