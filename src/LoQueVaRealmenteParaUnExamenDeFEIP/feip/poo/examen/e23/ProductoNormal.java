package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e23; // Identifica el paquete de esta clase.

public class ProductoNormal extends Producto { // Producto sin descuento.
    public ProductoNormal(String nombre, double precio) { // Recibe atributos comunes.
        super(nombre, precio); // Inicializa la superclase.
    } // Fin del constructor.
    @Override // Implementa el método abstracto.
    public double precioFinal() { // Calcula el precio sin promoción.
        return getPrecio(); // Usa el getter heredado.
    } // Fin del método.
} // Fin de la clase.
