package feip.poo.plantilla; // Nombre del paquete (debe coincidir con la carpeta).

public class PlantillaClase { // Declara una clase pública.

    private String nombre; // Atributo privado de instancia.
    private int cantidad; // Guarda el estado del objeto.

    public PlantillaClase(String nombre, int cantidad) { // Constructor: no tiene tipo de retorno.
        this.nombre = nombre; // Distingue el atributo del parámetro.
        this.cantidad = cantidad; // Inicializa la cantidad.
    } // Fin del constructor.

    public String getNombre() { // Getter para consultar el nombre.
        return nombre; // Retorna el atributo.
    } // Fin del getter.

    public void setNombre(String nombre) { // Setter para cambiar el nombre.
        this.nombre = nombre; // Modifica el atributo de la instancia.
    } // Fin del setter.

    public int getCantidad() { // Getter para consultar la cantidad.
        return cantidad; // Retorna el estado actual.
    } // Fin del getter.

    public void setCantidad(int cantidad) { // Setter para cambiar la cantidad.
        this.cantidad = cantidad; // Actualiza el estado.
    } // Fin del setter.

    public int calcularDoble() { // Método con retorno de tipo int.
        return cantidad * 2; // Calcula y devuelve el doble sin cambiar el objeto.
    } // Fin del método.

    public void incrementar(int incremento) { // Método sin retorno.
        if (incremento > 0) { // Verifica que el incremento sea positivo.
            cantidad += incremento; // Modifica el estado del objeto.
        } // Fin del if.
    } // Fin del método.

    public void mostrar() { // Método sin retorno que imprime.
        System.out.println(nombre + ": " + cantidad); // Muestra el estado en consola.
    } // Fin del método.
} // Fin de la clase.
