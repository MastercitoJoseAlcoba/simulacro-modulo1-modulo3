package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;

import java.util.*;
public class Ejercicio01_ArrayList {
    public static void main(String[] args) {
        List<String> frutas = new ArrayList<>();
        frutas.add("Pera"); // [Pera]
        frutas.add("Manzana"); // [Pera, Manzana]
        frutas.add("Kiwi"); // [Pera, Manzana, Kiwi]
        frutas.add(1, "Uva"); // [Pera, Uva, Manzana, Kiwi]
        frutas.set(2, "Naranja"); // [Pera, Uva, Naranja, Kiwi]
        frutas.add("Banana"); // [Pera, Uva, Naranja, Kiwi, Banana]
        frutas.remove("Pera"); // [Uva, Naranja, Kiwi, Banana]
        frutas.remove("Manzana"); // No existe; no modifica la lista.
        frutas.remove(2); // [Uva, Naranja, Banana]
        System.out.println(frutas);
    }

}
