package feip.poo.examen.e29; // Identifica el paquete de esta clase.

public class Camion extends Vehiculo { // Especializa el vehículo.
    private final int carga; // Atributo exclusivo del camión.
    public Camion(String marca, int velocidad, int carga) { // Inicializa ambos niveles.
        super(marca, velocidad); // Delega el estado común a la superclase.
        this.carga = carga; // Guarda la carga propia.
    } // Fin del constructor.
    public int getCarga() { // Consulta la carga.
        return carga; // Devuelve el atributo.
    } // Fin del getter.
    @Override // Sobrescribe la descripción heredada.
    public String descripcion() { // Agrega información específica.
        return super.descripcion() + " - carga: " + carga; // Reutiliza el texto del padre.
    } // Fin del método.
} // Fin de la clase.
