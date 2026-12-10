package feip.poo.examen.e22; // Identifica el paquete de esta clase.

public class EmpleadoFijo implements Pagable { // Pago fijo.
    private final double sueldo; // Importe mensual.
    public EmpleadoFijo(double sueldo) { // Inicializa el sueldo.
        this.sueldo = sueldo; // Guarda el importe.
    } // Fin del constructor.
    @Override // Implementa el contrato.
    public double calcularPago() { // Calcula el pago fijo.
        return sueldo; // Devuelve el sueldo.
    } // Fin del método.
} // Fin de la clase.
