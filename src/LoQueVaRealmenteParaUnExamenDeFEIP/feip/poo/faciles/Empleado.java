package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Empleado { // Define el tipo de objeto Empleado.
    private String nombre; // Atributo encapsulado: nombre.
    private double sueldo; // Atributo encapsulado: sueldo.

    public Empleado(String nombre, double sueldo) { // Constructor: inicializa el objeto.
        this.nombre = nombre; // Asigna el parámetro al atributo de la instancia.
        this.sueldo = sueldo; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getNombre() { // Permite consultar nombre.
        return nombre; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNombre(String nombre) { // Permite modificar nombre.
        this.nombre = nombre; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getSueldo() { // Permite consultar sueldo.
        return sueldo; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setSueldo(double sueldo) { // Permite modificar sueldo.
        this.sueldo = sueldo; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double sueldoConBono() { // Método de comportamiento.
        return sueldo * 1.10; // Agrega un 10 % al sueldo base.
    } // Fin del método.
} // Fin de la clase.
