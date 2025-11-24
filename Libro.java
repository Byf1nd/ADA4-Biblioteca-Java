/**
 * representa un libro en la biblioteca
 */
public class Libro {
    private String isbn;
    private String titulo;
    private String autor;
    private int copiasDisponibles;

    public Libro(String isbn, String titulo, String autor, int copiasDisponibles) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.copiasDisponibles = copiasDisponibles;
    }

    // getters y setters
    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public int getCopiasDisponibles() { return copiasDisponibles; }

    public void prestarCopia() {
        if (copiasDisponibles > 0) {
            this.copiasDisponibles--;
        }
    }

    public void devolverCopia() {
        this.copiasDisponibles++;
    }

    @Override
    public String toString() {
        return "ISBN: " + isbn + " | Título: " + titulo + " | Autor: " + autor + " | Copias: " + copiasDisponibles;
    }
}