class LibroDigital (titulo: String, autor: String, precioBase: Int, diasPrestamo: Int, categoria: String, val drm: Boolean): Libro(titulo, autor, precioBase, diasPrestamo, categoria){

    constructor(titulo: String, autor: String, precioBase: Int, diasPrestamo: Int, drm: Boolean): this(titulo, autor, precioBase, diasPrestamo, categoria = "Digital", drm){

    }

    override fun detalle(): String {
        if (drm)
            return super.detalle() + " (Digital * DRM)"
        else
            return super.detalle() + " (Digital)"
    }
}