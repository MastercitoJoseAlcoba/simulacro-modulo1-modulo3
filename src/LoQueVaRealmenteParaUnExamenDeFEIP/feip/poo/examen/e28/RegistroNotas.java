package feip.poo.examen.e28; // Identifica el paquete de esta clase.

import java.util.Arrays; // Utilidades para copiar arrays.
public class RegistroNotas { // Encapsula un array mutable.
    private final int[] notas; // Referencia privada al array propio.
    public RegistroNotas(int[] notas) { // Recibe los datos iniciales.
        this.notas = Arrays.copyOf(notas, notas.length); // Evita compartir el array externo.
    } // Fin del constructor.
    public int[] getNotas() { // Permite consultar las notas.
        return Arrays.copyOf(notas, notas.length); // Devuelve una copia defensiva.
    } // Fin del getter.
    public int mayorNota() { // Busca el mayor valor.
        int mayor = Integer.MIN_VALUE; // Inicializa con el menor int posible.
        for (int nota : notas) { // Recorre todas las notas.
            if (nota > mayor) { // Compara con el máximo actual.
                mayor = nota; // Actualiza el máximo.
            } // Fin del if.
        } // Fin del for.
        return mayor; // Devuelve el máximo o el centinela si está vacío.
    } // Fin del método.
    public double promedio() { // Calcula la media.
        if (notas.length == 0) { // Evita dividir por cero.
            return 0.0; // Resultado definido para array vacío.
        } // Fin de la condición.
        double suma = 0; // Acumula en double para evitar división entera.
        for (int nota : notas) { // Recorre las notas.
            suma += nota; // Suma el valor actual.
        } // Fin del for.
        return suma / notas.length; // Calcula el promedio real.
    } // Fin del método.
} // Fin de la clase.
