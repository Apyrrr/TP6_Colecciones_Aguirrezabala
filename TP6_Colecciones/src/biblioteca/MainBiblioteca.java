package biblioteca;

import java.util.List;

public class MainBiblioteca {
    public static void main(String[] args) {

        // 1. Creamos una biblioteca.
        Biblioteca biblio = new Biblioteca("Biblioteca Central");

        // 2. Crear al menos tres autores
        Autor autor1 = new Autor("J.R.R. Tolkien", "Británico");
        Autor autor2 = new Autor("Gabriel García Márquez", "Colombiano");
        Autor autor3 = new Autor("Julio Cortázar", "Argentino");

        // 3. Agregar 5 libros asociados a alguno de los Autores a la biblioteca.
        biblio.agregarLibro(new Libro("ISBN-001", "El Hobbit", autor1, 1937));
        biblio.agregarLibro(new Libro("ISBN-002", "El Señor de los Anillos", autor1, 1954));
        biblio.agregarLibro(new Libro("ISBN-003", "Cien años de soledad", autor2, 1967));
        biblio.agregarLibro(new Libro("ISBN-004", "Rayuela", autor3, 1963));
        biblio.agregarLibro(new Libro("ISBN-005", "Bestiario", autor3, 1951));

        // 4. Listar todos los libros con su información y la del autor.
        System.out.println("=== 4) LISTA COMPLETA DE LIBROS ===");
        for (Libro l : biblio.listarLibros()) {
            System.out.println(l);
        }

        // 5. Buscar un libro por su ISBN y mostrar su información.
        System.out.println("\n=== 5) BUSCAR LIBRO POR ISBN (ISBN-003) ===");
        Libro buscado = biblio.buscarPorIsbn("ISBN-003");
        if (buscado != null) {
            System.out.println("Encontrado: " + buscado);
        } else {
            System.out.println("No se encontró el libro con ese ISBN.");
        }

        // 6. Filtrar y mostrar los libros publicados en un año específico.
        int anioFiltro = 1954;
        System.out.println("\n=== 6) LIBROS PUBLICADOS EN EL AÑO " + anioFiltro + " ===");
        List<Libro> filtradosPorAnio = biblio.filtrarPorAnio(anioFiltro);
        if (filtradosPorAnio.isEmpty()) {
            System.out.println("No hay libros de ese año.");
        } else {
            for (Libro l : filtradosPorAnio) {
                System.out.println(l);
            }
        }

        // 7. Eliminar un libro por su ISBN y listar los libros restantes.
        System.out.println("\n=== 7) ELIMINAR LIBRO ISBN-002 Y LISTAR RESTANTES ===");
        boolean eliminado = biblio.eliminarPorIsbn("ISBN-002");
        System.out.println("¿Se eliminó? " + eliminado);
        System.out.println("Libros restantes:");
        for (Libro l : biblio.listarLibros()) {
            System.out.println(l);
        }

        // 8. Mostrar la cantidad total de libros en la biblioteca.
        System.out.println("\n=== 8) CANTIDAD TOTAL DE LIBROS EN LA BIBLIOTECA ===");
        System.out.println("Total de libros: " + biblio.contarLibros());

        // 9. Listar todos los autores de los libros disponibles en la biblioteca.
        System.out.println("\n=== 9) AUTORES PRESENTES EN LA BIBLIOTECA ===");
        for (Autor a : biblio.listarAutores()) {
            System.out.println(a);
        }
    }
}

