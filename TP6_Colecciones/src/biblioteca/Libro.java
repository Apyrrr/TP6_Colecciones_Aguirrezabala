package biblioteca;

public class Libro {
    private String isbn;
    private String titulo;
    private Autor autor;
    private int anioPublicacion;

    public Libro(String isbn, String titulo, Autor autor, int anioPublicacion) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    @Override
    public String toString() {
        return "Libro{" +
               "isbn='" + isbn + '\'' +
               ", titulo='" + titulo + '\'' +
               ", autor=" + autor +
               ", anioPublicacion=" + anioPublicacion +
               '}';
    }
}


