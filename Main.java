import java.util.Scanner;

/**
 * clase principal que contiene el menú y el manejo de excepciones de entrada
 * integrantes del equipo: Paula Méndez Ortega
 */
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("Bienvenido al sistema de gestión de biblioteca");

        while (continuar) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Registrar libro");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Realizar préstamo");
            System.out.println("4. Generar reporte");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                String entrada = scanner.nextLine();
                int opcion = Integer.parseInt(entrada); // puede lanzar NumberFormatException

                switch (opcion) {
                    case 1:
                        try {
                            System.out.print("ISBN: ");
                            String isbn = scanner.nextLine();
                            System.out.print("Título: ");
                            String titulo = scanner.nextLine();
                            System.out.print("Autor: ");
                            String autor = scanner.nextLine();
                            System.out.print("Número de copias: ");
                            int copias = Integer.parseInt(scanner.nextLine());

                            // Validación manual para lanzar IllegalArgumentException
                            if (copias < 0) {
                                throw new IllegalArgumentException("El número de copias no puede ser negativo.");
                            }

                            biblioteca.registrarLibro(new Libro(isbn, titulo, autor, copias));

                        } catch (NumberFormatException e) {
                            System.err.println("Error: Debe ingresar un número válido para las copias.");
                        } catch (IllegalArgumentException e) {
                            System.err.println("Error de argumento: " + e.getMessage());
                        }
                        break;

                    case 2:
                        try {
                            System.out.print("Clave Usuario: ");
                            String clave = scanner.nextLine();
                            System.out.print("Nombre: ");
                            String nombre = scanner.nextLine();
                            System.out.print("Licenciatura: ");
                            String lic = scanner.nextLine();
                            System.out.print("Semestre: ");
                            int sem = Integer.parseInt(scanner.nextLine());

                            biblioteca.registrarUsuario(new Usuario(clave, nombre, lic, sem));
                        } catch (NumberFormatException e) {
                            System.err.println("Error: El semestre debe ser un número entero.");
                        }
                        break;

                    case 3:
                        System.out.print("Nombre del Usuario: ");
                        String nombreU = scanner.nextLine();
                        System.out.print("ISBN del Libro: ");
                        String isbnL = scanner.nextLine();
                        System.out.print("Fecha (DD/MM/AAAA): ");
                        String fecha = scanner.nextLine();

                        try {
                            biblioteca.realizarPrestamo(nombreU, isbnL, fecha);
                        } catch (LibroNoEncontradoException | LibroNoDisponibleException e) {
                            System.err.println("Error de Préstamo: " + e.getMessage());
                        } catch (NullPointerException e) {
                            System.err.println("Error Crítico: " + e.getMessage());
                            System.out.println("Nota: Asegúrese de que el usuario esté registrado.");
                        }
                        break;

                    case 4:
                        biblioteca.generarReporte();
                        break;

                    case 5:
                        continuar = false;
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } catch (NumberFormatException e) {
                System.err.println("Error: Debe ingresar un número para seleccionar la opción del menú.");
            } catch (Exception e) {
                System.err.println("Ocurrió un error inesperado: " + e.getMessage());
            } finally {
                System.out.println("[Operación finalizada]");
            }
        }
        scanner.close();
    }
}