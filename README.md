# Sistema de Gestión de Biblioteca Universitaria
## Unidad 4: Manejo de errores y excepciones

Este proyecto consiste en un sistema de consola en Java para gestionar préstamos de libros, diseñado específicamente para ser **tolerante a fallas**. Implementa un manejo robusto de excepciones y utiliza aserciones para validar la lógica del negocio.

### 👥 Integrantes del Equipo
* Paula Méndez Ortega

### 🚀 Descripción del Proyecto
El sistema permite:
* Registrar libros (validando copias no negativas).
* Registrar usuarios.
* Realizar préstamos (validando existencia de usuario, libro y stock).
* Generar reportes de estado.

**Conceptos aplicados:**
* Manejo de excepciones nativas (`NumberFormatException`, `NullPointerException`, `IllegalArgumentException`).
* Creación y uso de excepciones personalizadas (`LibroNoEncontradoException`, `LibroNoDisponibleException`).
* Uso de **Aserciones** (`assert`) para depuración y validación de invariantes.

### 🛠️ Instrucciones de Compilación y Ejecución
Para ejecutar el programa correctamente y activar las aserciones, sigue estos pasos en la terminal:

1. **Compilar el código:**
   ```bash
   javac *.java
   java -ea Main
