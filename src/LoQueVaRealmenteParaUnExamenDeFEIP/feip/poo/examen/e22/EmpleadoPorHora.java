package feip.poo.examen.e22; // Identifica el paquete de esta clase.

public class EmpleadoPorHora implements Pagable { // Pago variable.
    private final int horas; // Horas trabajadas.
    private final double tarifa; // Importe por hora.
    public EmpleadoPorHora(int horas, double tarifa) { // Inicializa los datos.
        this.horas = horas; // Guarda las horas.
        this.tarifa = tarifa; // Guarda la tarifa.
    } // Fin del constructor.
    @Override // Implementa el contrato.
    public double calcularPago() { // Calcula el pago por hora.
        return horas * tarifa; // Multiplica cantidad por precio unitario.
    } // Fin del método.
} // Fin de la clase.
