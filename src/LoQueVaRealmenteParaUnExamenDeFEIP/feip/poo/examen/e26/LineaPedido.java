package feip.poo.examen.e26; // Identifica el paquete de esta clase.

public class LineaPedido { // Representa un detalle de compra.
    private final String producto; // Nombre del artículo.
    private final int cantidad; // Unidades solicitadas.
    private final double precioUnitario; // Precio por unidad.
    public LineaPedido(String producto, int cantidad, double precioUnitario) { // Inicializa la línea.
        this.producto = producto; // Guarda el nombre.
        this.cantidad = cantidad; // Guarda las unidades.
        this.precioUnitario = precioUnitario; // Guarda el precio.
    } // Fin del constructor.
    public double subtotal() { // Calcula el importe de la línea.
        return cantidad * precioUnitario; // Multiplica unidades por precio.
    } // Fin del método.
} // Fin de la clase.
