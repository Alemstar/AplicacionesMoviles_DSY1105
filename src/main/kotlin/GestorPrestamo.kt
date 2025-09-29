import java.text.NumberFormat
import java.util.Locale

object GestorPrestamo {
    val libro1 = LibroFisico("Estructuras de datos", "Goorich", 12990, diasPrestamo=7, esReferencia=false)
    val libro2 = LibroFisico("Diccionario Enciclopéico", "Varios", 15990, diasPrestamo=0, esReferencia=true)
    val libro3 = LibroDigital("Programación en Kotlin", "JetBrains", 9990, diasPrestamo=10, drm=true)
    val libro4 = LibroDigital("Algoritmos Básicos", "Cormen", 11990, diasPrestamo=10, drm=false)

    val catalogo = listOf(libro1, libro2, libro3, libro4)
    var librosSeleccionados = mutableListOf<Libro>()

    fun formatearPrecio(precioBase: Int): String{
        val formato = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-ES"))
        return formato.format(precioBase)
    }
    fun mostrarLibros(){
        catalogo.forEachIndexed { idx, libro ->
            println("${idx + 1} ${libro.detalle()}")
        }
    }

    fun mostrarOpcionesSeleccionadas(opciones: String){
        librosSeleccionados.clear()

        opciones.split(",").forEach { seleccion ->
            val idx = seleccion.trim().toIntOrNull()
            if (idx == null || idx !in 1..catalogo.size) {
                println("Opción '$seleccion' no válida")
                return@forEach
            }

            val libro = catalogo[idx - 1]
            if (libro is LibroFisico && libro.diasPrestamo <= 0) {
                println("Libro '${libro.titulo}' (Referencia) no fue seleccionado, no se puede prestar. OK)")
            }
            else if (libro is LibroDigital && libro.diasPrestamo <= 0) {
                println("No se puede prestar '${libro.titulo}': préstamo no disponible.")
            }
            else {
                librosSeleccionados.add(libro)

            }
        }

        if (librosSeleccionados.isEmpty()) {
            println("No se seleccionaron libros válidos para préstamo.")
        } else {
            librosSeleccionados.forEach { println(it.detalle()) }
        }
    }

    fun calcularDescuento(tipoUsuario: String): Double {
        return when (tipoUsuario) {
            "estudiante" -> 0.10
            "docente" -> 0.15
            else -> 0.0
        }
    }

    fun calcularTotal(tipoUsuario: String): Pair<Double, Double> {
        val totalSinDescuento = librosSeleccionados.sumOf { it.precioBase.toDouble() }
        val porcentajeDescuento = calcularDescuento(tipoUsuario)
        val descuentoAplicado = totalSinDescuento * porcentajeDescuento
        val totalConDescuento = totalSinDescuento - descuentoAplicado

        return Pair(totalSinDescuento, totalConDescuento)
    }


    fun validarSolicitud(tipoUsuario: String) {

        val (totalSinDescuento, totalConDescuento) = calcularTotal(tipoUsuario)
        val porcentajeDescuento = calcularDescuento(tipoUsuario)

        if (librosSeleccionados.isNotEmpty()){
            librosSeleccionados.forEach { libro ->
                println("- ${libro.titulo} (${if (libro is LibroFisico) "Físico" else "Digital"}${if (libro is LibroDigital && libro.drm) " · DRM" else ""}): \$${formatearPrecio(libro.precioBase)}")
            }
        } else {
            println("No hay libros seleccionados para cobrar")
        }
        println("\nSubtotal: $${formatearPrecio(totalSinDescuento.toInt())}")

        if (porcentajeDescuento > 0) {
            println("Descuento ${tipoUsuario}(${(porcentajeDescuento * 100).toInt()}%): -$${formatearPrecio((totalSinDescuento - totalConDescuento).toInt())}")
        }
        println("Multa por retraso: $0 (sin retraso)")

        println("\nTOTAL: $${formatearPrecio(totalConDescuento.toInt())}")

        println("\nEstado final: En Préstamo")
        println("Tiempo estimado para retiro/activación digital: 3 s")
    }
}
