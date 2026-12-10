package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e16; // Identifica el paquete de esta clase.

public class Gerente extends Empleado { // Hereda atributos y métodos accesibles.
    public Gerente(String nombre, double sueldo) { // Constructor de la subclase.
        super(nombre, sueldo); // Inicializa la parte heredada.
    } // Fin del constructor.
    @Override // Verifica la sobrescritura del método.
    public double calcularSueldo() { // Implementación específica.
        return super.calcularSueldo() * 1.10; // Aplica el bono del 10 %.
    } // Fin del método.
} // Fin de la clase.
