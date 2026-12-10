package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e23; // Identifica el paquete de esta clase.

public class ProductoPromocion extends Producto { // Producto con promoción.
    public ProductoPromocion(String nombre, double precio) { // Recibe atributos comunes.
        super(nombre, precio); // Inicializa la superclase.
    } // Fin del constructor.
    @Override // Implementa el método abstracto.
    public double precioFinal() { // Aplica el descuento.
        return getPrecio() * 0.85; // Cobra el 85 % del precio base.
    } // Fin del método.
} // Fin de la clase.
