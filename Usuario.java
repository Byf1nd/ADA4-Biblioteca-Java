/**
 * representa un usuario de la biblioteca universitaria
 */
public class Usuario {
    private String claveUsuario;
    private String nombre;
    private String licenciatura;
    private int semestre;

    public Usuario(String claveUsuario, String nombre, String licenciatura, int semestre) {
        this.claveUsuario = claveUsuario;
        this.nombre = nombre;
        this.licenciatura = licenciatura;
        this.semestre = semestre;
    }

    public String getNombre() { return nombre; }
    
    @Override
    public String toString() {
        return "Clave: " + claveUsuario + " | Nombre: " + nombre + " | Licenciatura: " + licenciatura + " | Semestre: " + semestre;
    }
}