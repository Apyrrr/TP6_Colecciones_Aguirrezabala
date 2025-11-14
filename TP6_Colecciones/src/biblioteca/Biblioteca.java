package biblioteca;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

    // 3) Agregar libros a la biblioteca
    public void agregarLibro(Libro libro) {
        if (libro != null) {
            this.libros.add(libro);
        }
    }

    // 4) Listar todos los libros con info y autor
    public List<Libro> listarLibros() {
        return new ArrayList<>(libros); // copia defensiva
    }

    // 5) Buscar un libro por ISBN
    public Libro buscarPorIsbn(String isbn) {
        for (Libro l : libros) {
            if (l.getIsbn().equals(isbn)) {
                return l;
            }
        }
        return null;
    }

    // 6) Filtrar por año de publicación
    public List<Libro> filtrarPorAnio(int anio) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro l : libros) {
            if (l.getAnioPublicacion() == anio) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    // 7) Eliminar libro por ISBN
    public boolean eliminarPorIsbn(String isbn) {
        Libro encontrado = buscarPorIsbn(isbn);
        if (encontrado != null) {
            return libros.remove(encontrado);
        }
        return false;
    }

    // 8) Cantidad total de libros
    public int contarLibros() {
        return libros.size();
    }

    // 9) Listar todos los autores de los libros en la biblioteca (sin repetidos)
    public List<Autor> listarAutores() {
        Set<Autor> autores = new HashSet<>();
        for (Libro l : libros) {
            autores.add(l.getAutor());
        }
        return new ArrayList<>(autores);
    }
}
