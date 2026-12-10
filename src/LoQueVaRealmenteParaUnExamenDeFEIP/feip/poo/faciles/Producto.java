package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Producto { // Define el tipo de objeto Producto.
    private String nombre; // Atributo encapsulado: nombre.
    private double precio; // Atributo encapsulado: precio.

    public Producto(String nombre, double precio) { // Constructor: inicializa el objeto.
        this.nombre = nombre; // Asigna el parámetro al atributo de la instancia.
        this.precio = precio; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getNombre() { // Permite consultar nombre.
        return nombre; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNombre(String nombre) { // Permite modificar nombre.
        this.nombre = nombre; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getPrecio() { // Permite consultar precio.
        return precio; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setPrecio(double precio) { // Permite modificar precio.
        this.precio = precio; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double precioConIva() { // Método de comportamiento.
        return precio * 1.22; // Aplica un IVA del 22 %.
    } // Fin del método.
} // Fin de la clase.
