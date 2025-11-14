package stock;

public enum CategoriaProducto {
    ALIMENTO("Alimento no perecedero"),
    BEBIDA("Bebida"),
    LIMPIEZA("Producto de limpieza"),
    HIGIENE("Higiene personal"),
    OTROS("Otros");

    private String descripcion;

    CategoriaProducto(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return name() + " (" + descripcion + ")";
    }
}
