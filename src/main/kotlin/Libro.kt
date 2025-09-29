open class Libro (val titulo: String, val autor: String, val precioBase: Int, val diasPrestamo: Int, val categoria: String){

    open fun detalle (): String{
        return "$titulo - $ ${GestorPrestamo.formatearPrecio(precioBase)}"
    }
}