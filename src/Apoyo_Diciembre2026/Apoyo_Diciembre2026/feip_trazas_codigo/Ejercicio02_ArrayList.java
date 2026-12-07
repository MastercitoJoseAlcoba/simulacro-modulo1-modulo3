package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;

import java.util.*;
public class Ejercicio02_ArrayList {
    public static void main(String[] args) {
        List<String> colores = new ArrayList<>();
        colores.add("Rojo"); // [Rojo]
        colores.add("Azul"); // [Rojo, Azul]
        colores.add("Verde"); // [Rojo, Azul, Verde]
        colores.add(0, "Blanco"); // [Blanco, Rojo, Azul, Verde]
        colores.set(2, "Negro"); // [Blanco, Rojo, Negro, Verde]
        colores.add(1, "Amarillo"); // [Blanco, Amarillo, Rojo, Negro, Verde]
        colores.remove("Azul"); // No existe; no modifica la lista.
        colores.remove(3); // [Blanco, Amarillo, Rojo, Verde]
        colores.remove(0); // [Amarillo, Rojo, Verde]
        System.out.println(colores);
    }

}
