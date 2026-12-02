package Apoyo_Diciembre2026.Listas_LetrasDeLosEjercicios;

import java.util.*;

public class AtenderClientes {

    public static List<String> atenderClientes(Queue<String> cola, int cantidad) {

        List<String> atendidos = new ArrayList<>();

        for (int i = 0; i < cantidad && !cola.isEmpty(); i++) {
            atendidos.add(cola.poll());
        }

        return atendidos;
    }
}