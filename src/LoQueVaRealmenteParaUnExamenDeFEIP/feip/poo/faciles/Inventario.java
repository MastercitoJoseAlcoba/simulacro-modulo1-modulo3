package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Inventario { // Define el tipo de objeto Inventario.
    private String producto; // Atributo encapsulado: producto.
    private int stock; // Atributo encapsulado: stock.

    public Inventario(String producto, int stock) { // Constructor: inicializa el objeto.
        this.producto = producto; // Asigna el parámetro al atributo de la instancia.
        this.stock = stock; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getProducto() { // Permite consultar producto.
        return producto; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setProducto(String producto) { // Permite modificar producto.
        this.producto = producto; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public int getStock() { // Permite consultar stock.
        return stock; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void agregar(int cantidad) { // Método de comportamiento.
        if (cantidad > 0) { // Valida la cantidad entrante.
            stock += cantidad; // Incrementa el stock.
        } // Fin de la validación.
    } // Fin del método.

    public boolean vender(int cantidad) { // Método de comportamiento.
        if (cantidad > 0 && cantidad <= stock) { // Valida cantidad y disponibilidad.
            stock -= cantidad; // Descuenta las unidades vendidas.
            return true; // Confirma la venta.
        } // Fin de la validación.
        return false; // Rechaza la venta.
    } // Fin del método.
} // Fin de la clase.
