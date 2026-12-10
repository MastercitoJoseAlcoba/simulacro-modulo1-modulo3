package LoQueVaRealmenteParaUnExamenDeFEIP.feip.poo.examen.e27; // Identifica el paquete de esta clase.

public class Multifuncion implements Imprimible, Escaneable { // Cumple dos contratos.
    private String documento; // Documento cargado.
    public Multifuncion(String documento) { // Inicializa el equipo.
        this.documento = documento; // Guarda el documento.
    } // Fin del constructor.
    public void cargar(String documento) { // Reemplaza el documento.
        this.documento = documento; // Actualiza el estado interno.
    } // Fin del método.
    @Override // Implementa Imprimible.
    public String imprimir(String texto) { // Simula la impresión.
        return "Imprimiendo: " + texto; // Devuelve la descripción.
    } // Fin del método.
    @Override // Implementa Escaneable.
    public String escanear() { // Simula el escaneo.
        return "Escaneado: " + documento; // Devuelve la descripción.
    } // Fin del método.
} // Fin de la clase.
