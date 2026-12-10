package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e16; // Identifica el paquete de esta clase.

public class Empleado { // Superclase común.
    private final String nombre; // Identifica al empleado.
    private final double sueldo; // Guarda el sueldo base.
    public Empleado(String nombre, double sueldo) { // Inicializa los datos comunes.
        this.nombre = nombre; // Guarda el nombre.
        this.sueldo = sueldo; // Guarda el sueldo.
    } // Fin del constructor.
    public String getNombre() { // Consulta el nombre.
        return nombre; // Devuelve el atributo.
    } // Fin del getter.
    public double getSueldo() { // Consulta el sueldo base.
        return sueldo; // Devuelve el atributo.
    } // Fin del getter.
    public double calcularSueldo() { // Comportamiento base.
        return sueldo; // No aplica bono.
    } // Fin del método.
} // Fin de la clase.
