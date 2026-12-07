package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;

import java.util.*;
public class Ejercicio09_LinkedList {
    public static void main(String[] args) {
        List<String> nombres = new LinkedList<>();
        nombres.add("Pedro"); // [Pedro]
        nombres.add("Ana"); // [Pedro, Ana]
        nombres.set(0, "Carlos"); // [Carlos, Ana]
        nombres.add("Lucia"); // [Carlos, Ana, Lucia]
        nombres.add("Bruno"); // [Carlos, Ana, Lucia, Bruno]
        nombres.add("Diego"); // [Carlos, Ana, Lucia, Bruno, Diego]
        nombres.remove(2); // [Carlos, Ana, Bruno, Diego]
        nombres.set(1, "Elena"); // [Carlos, Elena, Bruno, Diego]
        Collections.sort(nombres); // [Bruno, Carlos, Diego, Elena]
        Collections.reverse(nombres); // [Elena, Diego, Carlos, Bruno]
        nombres.add("Sofia"); // [Elena, Diego, Carlos, Bruno, Sofia]
        nombres.add(2, "Maria"); // [Elena, Diego, Maria, Carlos, Bruno, Sofia]
        System.out.println(nombres);
    }

}
