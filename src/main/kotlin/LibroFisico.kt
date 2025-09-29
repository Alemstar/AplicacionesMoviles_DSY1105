class LibroFisico(titulo: String, autor: String, precioBase: Int, diasPrestamo: Int, categoria: String, val esReferencia: Boolean): Libro(titulo, autor, precioBase, diasPrestamo, categoria){

    constructor(titulo: String, autor: String, precioBase: Int, diasPrestamo: Int, esReferencia: Boolean): this(titulo, autor, precioBase, diasPrestamo, categoria = "Fisico", esReferencia){

    }

    override fun detalle(): String {
        if (esReferencia)
            return super.detalle() + " (Fisico * Referencia: NO SE PRESTA)"
        else
            return super.detalle() + " (Fisico)"

    }
}