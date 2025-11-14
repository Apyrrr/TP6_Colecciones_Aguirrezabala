package stock;

import java.util.List;

public class MainStock {
    public static void main(String[] args) {

        Inventario inventario = new Inventario();

        // Crear productos
        inventario.agregarProducto(new Producto(1, "Arroz 1kg", 1200, 50, CategoriaProducto.ALIMENTO));
        inventario.agregarProducto(new Producto(2, "Lavandina", 800, 20, CategoriaProducto.LIMPIEZA));
        inventario.agregarProducto(new Producto(3, "Shampoo", 1500, 15, CategoriaProducto.HIGIENE));
        inventario.agregarProducto(new Producto(4, "Gaseosa 1.5L", 1000, 40, CategoriaProducto.BEBIDA));
        inventario.agregarProducto(new Producto(5, "Fideos", 900, 70, CategoriaProducto.ALIMENTO));

        System.out.println("=== LISTA COMPLETA DE PRODUCTOS ===");
        for (Producto p : inventario.listarProductos()) {
            System.out.println(p);
        }

        System.out.println("\n=== BUSCAR PRODUCTO POR ID (3) ===");
        System.out.println(inventario.buscarProductoPorId(3));

        System.out.println("\n=== FILTRAR POR CATEGORÍA ALIMENTO ===");
        List<Producto> alimentos = inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTO);
        for (Producto p : alimentos) {
            System.out.println(p);
        }

        System.out.println("\n=== TOTAL DE UNIDADES EN STOCK ===");
        System.out.println(inventario.obtenerTotalStock());

        System.out.println("\n=== PRODUCTO CON MAYOR STOCK ===");
        System.out.println(inventario.obtenerProductoConMayorStock());

        System.out.println("\n=== FILTRAR POR PRECIO ENTRE 1000 Y 1300 ===");
        for (Producto p : inventario.filtrarProductosPorPrecio(1000, 1300)) {
            System.out.println(p);
        }

        System.out.println("\n=== ELIMINAR PRODUCTO ID 2 ===");
        inventario.eliminarProducto(2);
        for (Producto p : inventario.listarProductos()) {
            System.out.println(p);
        }
    }
}

