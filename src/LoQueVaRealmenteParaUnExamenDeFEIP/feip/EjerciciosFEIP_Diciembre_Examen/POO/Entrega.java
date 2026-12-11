package LoQueVaRealmenteParaUnExamenDeFEIP.feip.EjerciciosFEIP_Diciembre_Examen.POO;

public class Entrega {
    static void main() {
        Entrega entrega = new Entrega("Juan", "Informática", 5);
        System.out.println("Nombre: " + entrega.getNombre());
        System.out.println("Departamento: " + entrega.getDepartamento());
        System.out.println("Cantidad de entregas: " + entrega.getDistanciaMetros());

        Entrega entrega2 = new Entrega("Pedro", "Informática");
        System.out.println("Nombre: " + entrega2.getNombre());
        System.out.println("Departamento: " + entrega2.getDepartamento());
        System.out.println("Cantidad de entregas: " + entrega2.getDistanciaMetros());

        Entrega entrega3 = new Entrega(" ", " ", 0);
        System.out.println("Nombre: " + entrega3.getNombre());
        System.out.println("Departamento: " + entrega3.getDepartamento());
        System.out.println("Cantidad de entregas: " + entrega3.getDistanciaMetros());
    }

    // Atributos
    private String nombre;
    private String departamento;
    private int distanciaMetros;

    // Constructor vacio
    public Entrega(){
        this.nombre = "Departamento sin nombre";
        this.departamento = "Ruta sin definir";
        this.distanciaMetros = 0;
    }

    // Constructor con dos parámetros
    public Entrega(String nombre, String departamento){
        this.nombre = nombre;
        this.departamento = departamento;
        this.distanciaMetros = 0;
    }

    // Constructor con tres parámetros
    public Entrega(String nombre, String departamento, int distanciaMetros) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.distanciaMetros = distanciaMetros;
    }

    // Getter y Setter de nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null != nombre.isEmpty()) {
            this.nombre = nombre;
        }
    }

    // Getter y Setter de departamento
    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        if (departamento == null != departamento.isEmpty()) {
            this.departamento = departamento;
        }
    }

    // Getter y Setter de cantidadEntregas
    public int getDistanciaMetros() {
        return distanciaMetros;
    }

    public void setCantidadEntregas(int cantidadEntregas) {
        if (cantidadEntregas >= 0) {
            this.distanciaMetros = cantidadEntregas;
        }
    }
}


