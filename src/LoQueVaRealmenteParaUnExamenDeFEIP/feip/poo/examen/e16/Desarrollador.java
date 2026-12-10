package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e16; // Identifica el paquete de esta clase.

public class Desarrollador extends Empleado { // Especialización de Empleado.
    public Desarrollador(String nombre, double sueldo) { // Recibe los datos base.
        super(nombre, sueldo); // Invoca el constructor padre.
    } // Fin del constructor.
    @Override // Sobrescribe el método heredado.
    public double calcularSueldo() { // Calcula el sueldo específico.
        return super.calcularSueldo() * 1.20; // Agrega un 20 %.
    } // Fin del método.
} // Fin de la clase.
