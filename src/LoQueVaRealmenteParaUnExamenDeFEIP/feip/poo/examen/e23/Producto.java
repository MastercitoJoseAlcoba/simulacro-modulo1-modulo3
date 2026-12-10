package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e23; // Identifica el paquete de esta clase.

public abstract class Producto { // Modelo base abstracto.
    private final String nombre; // Identificación del producto.
    private final double precio; // Precio antes de descuentos.
    public Producto(String nombre, double precio) { // Inicializa atributos comunes.
        this.nombre = nombre; // Guarda el nombre.
        this.precio = precio; // Guarda el precio.
    } // Fin del constructor.
    public String getNombre() { // Consulta el nombre.
        return nombre; // Devuelve el dato.
    } // Fin del getter.
    public double getPrecio() { // Consulta el precio base.
        return precio; // Devuelve el dato.
    } // Fin del getter.
    public abstract double precioFinal(); // Cada subclase decide el precio final.
} // Fin de la clase abstracta.
