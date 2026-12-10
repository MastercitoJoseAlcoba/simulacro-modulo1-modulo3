package feip.poo.examen.e25; // Identifica el paquete de esta clase.

public class Usuario { // Modelo de usuario con identidad propia.
    private static int siguienteId = 1; // Contador compartido por todas las instancias.
    private final int id; // Identificador único de esta instancia.
    private final String nombre; // Nombre de esta instancia.
    public Usuario(String nombre) { // Construye un nuevo usuario.
        this.nombre = nombre; // Guarda el nombre.
        this.id = siguienteId; // Asigna el identificador disponible.
        siguienteId++; // Reserva el siguiente identificador para otro objeto.
    } // Fin del constructor.
    public int getId() { // Consulta el identificador.
        return id; // Devuelve el id de esta instancia.
    } // Fin del getter.
    public String getNombre() { // Consulta el nombre.
        return nombre; // Devuelve el nombre.
    } // Fin del getter.
    public static int cantidadCreados() { // Consulta el contador de toda la clase.
        return siguienteId - 1; // Resta el id aún no asignado.
    } // Fin del método estático.
} // Fin de la clase.
