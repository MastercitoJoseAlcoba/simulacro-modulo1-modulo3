package feip.poo.examen.e17; // Identifica el paquete de esta clase.

public class CalculadoraFiguras { // Servicio de cálculo.
    public double sumarAreas(Figura[] figuras) { // Recibe referencias del tipo base.
        double total = 0; // Inicializa el acumulador.
        for (Figura figura : figuras) { // Recorre todas las figuras.
            total += figura.area(); // Java ejecuta el método del tipo real.
        } // Fin del recorrido.
        return total; // Devuelve la suma.
    } // Fin del método.
} // Fin de la clase.
