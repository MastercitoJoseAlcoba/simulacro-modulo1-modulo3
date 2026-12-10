package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Persona { // Define el tipo de objeto Persona.
    private String nombre; // Atributo encapsulado: nombre.
    private int edad; // Atributo encapsulado: edad.

    public Persona(String nombre, int edad) { // Constructor: inicializa el objeto.
        this.nombre = nombre; // Asigna el parámetro al atributo de la instancia.
        this.edad = edad; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getNombre() { // Permite consultar nombre.
        return nombre; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNombre(String nombre) { // Permite modificar nombre.
        this.nombre = nombre; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public int getEdad() { // Permite consultar edad.
        return edad; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setEdad(int edad) { // Permite modificar edad.
        this.edad = edad; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public String presentarse() { // Método de comportamiento.
        return "Hola, soy " + nombre + " y tengo " + edad + " años."; // Construye la presentación.
    } // Fin del método.
} // Fin de la clase.
