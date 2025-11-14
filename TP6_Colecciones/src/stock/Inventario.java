package stock;

import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<>();
    }

    // 1) Agregar producto
    public void agregarProducto(Producto p) {
        if (p != null) {
            this.productos.add(p);
        }
    }

    // 2) Listar productos
    public List<Producto> listarProductos() {
        return new ArrayList<>(productos); // copia defensiva
    }

    // 3) Buscar por ID
    public Producto buscarProductoPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // 4) Eliminar producto por ID
    public boolean eliminarProducto(int id) {
        Producto encontrado = buscarProductoPorId(id);
        if (encontrado != null) {
            return productos.remove(encontrado);
        }
        return false;
    }

    // 5) Actualizar stock
    public boolean actualizarStock(int id, int nuevoStock) {
        Producto p = buscarProductoPorId(id);
        if (p != null && nuevoStock >= 0) {
            p.setStock(nuevoStock);
            return true;
        }
        return false;
    }

    // 6) Filtrar por categoría
    public List<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
        List<Producto> filtrados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getCategoria() == categoria) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }

    // 7) Obtener total de unidades en stock (suma de las cantidades)
    public int obtenerTotalStock() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getStock();
        }
        return total;
    }

    // 8) Obtener producto con mayor stock
    public Producto obtenerProductoConMayorStock() {
        if (productos.isEmpty()) return null;

        Producto max = productos.get(0);
        for (Producto p : productos) {
            if (p.getStock() > max.getStock()) {
                max = p;
            }
        }
        return max;
    }

    // 9) Filtrar por precio mínimo y máximo
    public List<Producto> filtrarProductosPorPrecio(double minimo, double maximo) {
        List<Producto> filtrados = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= minimo && p.getPrecio() <= maximo) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }

    // 10) Mostrar categorías posibles (del enum)
    public CategoriaProducto[] obtenerCategoriasDisponibles() {
        return CategoriaProducto.values();
    }
}

