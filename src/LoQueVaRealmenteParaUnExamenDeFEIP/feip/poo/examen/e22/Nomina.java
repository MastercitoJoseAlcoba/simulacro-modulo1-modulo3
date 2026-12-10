package feip.poo.examen.e22; // Identifica el paquete de esta clase.

public class Nomina { // Procesa objetos pagables.
    public double total(Pagable[] personas) { // Recibe un array polimórfico.
        double suma = 0; // Inicializa el acumulador.
        for (Pagable persona : personas) { // Recorre los empleados.
            suma += persona.calcularPago(); // Invoca la implementación real.
        } // Fin del for.
        return suma; // Devuelve el total de pagos.
    } // Fin del método.
} // Fin de la clase.
