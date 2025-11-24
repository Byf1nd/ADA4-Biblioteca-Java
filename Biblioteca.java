import java.util.ArrayList;
import java.util.List;

/**
 * clase gestora que administra libros, usuarios y préstamos
 * contiene la lógica de aserciones y validaciones
 */
public class Biblioteca {
    private List<Libro> libros;
    private List<Usuario> usuarios;
    private List<String> registroPrestamos; // guardamos un string simple para el reporte

    public Biblioteca() {
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.registroPrestamos = new ArrayList<>();
    }

    /**
     * registra un nuevo libro en el sistema
     * @param libro objeto libro a registrar
     */
    public void registrarLibro(Libro libro) {
        // ASERCIÓN 1: verificar que el libro no sea nulo antes de agregarlo (depuración)
        assert libro != null : "El objeto libro no puede ser nulo";
        
        libros.add(libro);
        System.out.println("Libro registrado exitosamente.");
    }

    /**
     * registra un nuevo usuario.
     * @param usuario objeto usuario a registrar
     */
    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        System.out.println("Usuario registrado exitosamente.");
    }

    /**
     * realiza el préstamo de un libro
     * @param nombreUsuario nombre del usuario que solicita
     * @param isbn ISBN del libro
     * @param fecha fecha del préstamo
     * @throws LibroNoEncontradoException si el ISBN no existe
     * @throws LibroNoDisponibleException si no hay copias
     * @throws NullPointerException si ocurre un error interno de búsqueda
     */
    public void realizarPrestamo(String nombreUsuario, String isbn, String fecha) 
            throws LibroNoEncontradoException, LibroNoDisponibleException, NullPointerException {
        
        Libro libroSeleccionado = buscarLibroPorIsbn(isbn);
        Usuario usuarioSeleccionado = buscarUsuarioPorNombre(nombreUsuario);

        // simulación de manejo de NullPointerException requerido en la actividad
        if (usuarioSeleccionado == null) {
            // aunque podríamos manejarlo con un if, lanzamos null pointer para demostrar su captura o
            // simplemente indicamos que el objeto es nulo
            throw new NullPointerException("El objeto Usuario es nulo (Usuario no encontrado).");
        }

        if (libroSeleccionado == null) {
            throw new LibroNoEncontradoException("El libro con ISBN " + isbn + " no se encuentra en el catálogo.");
        }

        // ASERCIÓN 2: validar consistencia de datos antes de operar
        assert libroSeleccionado.getCopiasDisponibles() >= 0 : "Error lógico: Copias negativas detectadas";

        if (libroSeleccionado.getCopiasDisponibles() == 0) {
            throw new LibroNoDisponibleException("El libro '" + libroSeleccionado.getTitulo() + "' no tiene copias disponibles.");
        }

        // proceso de préstamo
        libroSeleccionado.prestarCopia();
        String registro = "FECHA: " + fecha + " | USUARIO: " + nombreUsuario + " | LIBRO: " + libroSeleccionado.getTitulo();
        registroPrestamos.add(registro);
        System.out.println("Préstamo realizado con éxito.");
    }

    public void generarReporte() {
        System.out.println("\n--- LIBROS DISPONIBLES ---");
        for (Libro l : libros) {
            System.out.println(l);
        }
        System.out.println("\n--- HISTORIAL DE PRÉSTAMOS ---");
        if (registroPrestamos.isEmpty()) {
            System.out.println("No hay préstamos registrados.");
        } else {
            for (String r : registroPrestamos) {
                System.out.println(r);
            }
        }
    }

    private Libro buscarLibroPorIsbn(String isbn) {
        for (Libro l : libros) {
            if (l.getIsbn().equals(isbn)) {
                return l;
            }
        }
        return null;
    }

    private Usuario buscarUsuarioPorNombre(String nombre) {
        for (Usuario u : usuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                return u;
            }
        }
        return null;
    }
}