/**
 * excepción lanzada cuando no hay copias disponibles de un libro
 */
public class LibroNoDisponibleException extends Exception {
    public LibroNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}