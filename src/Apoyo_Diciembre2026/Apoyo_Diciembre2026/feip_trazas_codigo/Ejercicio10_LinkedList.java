package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;

import java.util.*;
public class Ejercicio10_LinkedList {
    public static void main(String[] args) {
        List<String> nombres = new LinkedList<>();
        nombres.add("Martin"); // [Martin]
        nombres.add("Julia"); // [Martin, Julia]
        nombres.add("Andres"); // [Martin, Julia, Andres]
        nombres.add(1, "Beatriz"); // [Martin, Beatriz, Julia, Andres]
        nombres.set(3, "Federico"); // [Martin, Beatriz, Julia, Federico]
        nombres.remove(2); // [Martin, Beatriz, Federico]
        Collections.sort(nombres); // [Beatriz, Federico, Martin]
        nombres.add("Camila"); // [Beatriz, Federico, Martin, Camila]
        Collections.reverse(nombres); // [Camila, Martin, Federico, Beatriz]
        nombres.add(1, "Valeria"); // [Camila, Valeria, Martin, Federico, Beatriz]
        System.out.println(nombres);
    }

}
