package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e23; // Identifica el paquete de esta clase.

public class Carrito { // Calcula el total de una compra.
    public double total(Producto[] productos) { // Recibe productos de distintos tipos.
        double total = 0; // Inicializa el acumulador.
        for (Producto producto : productos) { // Recorre todos los productos.
            total += producto.precioFinal(); // Aplica el comportamiento polimórfico.
        } // Fin del for.
        return total; // Devuelve el total.
    } // Fin del método.
} // Fin de la clase.
