package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Mascota { // Define el tipo de objeto Mascota.
    private String nombre; // Atributo encapsulado: nombre.
    private int edad; // Atributo encapsulado: edad.

    public Mascota(String nombre, int edad) { // Constructor: inicializa el objeto.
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

    public void cumplirAnios() { // Método de comportamiento.
        edad++; // Aumenta la edad en un año.
    } // Fin del método.

    public String describir() { // Método de comportamiento.
        return nombre + ": " + edad; // Devuelve nombre y edad con el formato solicitado.
    } // Fin del método.
} // Fin de la clase.
