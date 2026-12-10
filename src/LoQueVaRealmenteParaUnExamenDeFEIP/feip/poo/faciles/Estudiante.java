package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Estudiante { // Define el tipo de objeto Estudiante.
    private String nombre; // Atributo encapsulado: nombre.
    private double nota; // Atributo encapsulado: nota.

    public Estudiante(String nombre, double nota) { // Constructor: inicializa el objeto.
        this.nombre = nombre; // Asigna el parámetro al atributo de la instancia.
        this.nota = nota; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getNombre() { // Permite consultar nombre.
        return nombre; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNombre(String nombre) { // Permite modificar nombre.
        this.nombre = nombre; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getNota() { // Permite consultar nota.
        return nota; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNota(double nota) { // Permite modificar nota.
        this.nota = nota; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public boolean estaAprobado() { // Método de comportamiento.
        return nota >= 60; // Compara la nota con el mínimo de aprobación.
    } // Fin del método.
} // Fin de la clase.
