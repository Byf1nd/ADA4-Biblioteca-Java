/**
 * excepción lanzada cuando el ISBN buscado no existe en el sistema
 */
public class LibroNoEncontradoException extends Exception {
    public LibroNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}