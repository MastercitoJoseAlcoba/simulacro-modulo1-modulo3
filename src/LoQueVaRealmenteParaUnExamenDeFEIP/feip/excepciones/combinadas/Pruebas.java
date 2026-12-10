import java.util.*;
public class Pruebas {
static void check(String a,String b,String n){if(!Objects.equals(a,b))throw new AssertionError(n+": "+a+" != "+b);}
public static void main(String[] args){
check(new feip.excepciones.combinadas.Ejercicio01().procesar(1, "2", new int[]{10,20,30}), "Resultado: 10", "Ejercicio01");
check(new feip.excepciones.combinadas.Ejercicio01().procesar(1, "x", null), "Texto invalido", "Ejercicio01");
check(new feip.excepciones.combinadas.Ejercicio01().procesar(0, "0", new int[]{10}), "Division por cero", "Ejercicio01");
check(new feip.excepciones.combinadas.Ejercicio01().procesar(4, "2", new int[]{10}), "Indice invalido", "Ejercicio01");
check(new feip.excepciones.combinadas.Ejercicio01().procesar(0, "2", null), "Array nulo", "Ejercicio01");
check(new feip.excepciones.combinadas.Ejercicio02().procesar(0, "5", new int[]{7}), "Resultado: 12", "Ejercicio02");
check(new feip.excepciones.combinadas.Ejercicio02().procesar(4, "x", new int[]{7}), "Indice invalido", "Ejercicio02");
check(new feip.excepciones.combinadas.Ejercicio03().procesar(1, "21", new int[]{3,4}), "Resultado: 5", "Ejercicio03");
check(new feip.excepciones.combinadas.Ejercicio03().procesar(0, "21", new int[]{0}), "Division por cero", "Ejercicio03");
check(new feip.excepciones.combinadas.Ejercicio04().procesar(0, "2", new String[]{"Java"}), "Caracter: v", "Ejercicio04");
check(new feip.excepciones.combinadas.Ejercicio04().procesar(0, "5", new String[]{"Java"}), "Indice de cadena invalido", "Ejercicio04");
check(new feip.excepciones.combinadas.Ejercicio04().procesar(0, "0", new String[]{null}), "Dato nulo", "Ejercicio04");
check(new feip.excepciones.combinadas.Ejercicio05().procesar(0, "8", new int[]{10}), "Supera limite", "Ejercicio05");
check(new feip.excepciones.combinadas.Ejercicio05().procesar(0, "10", new int[]{10}), "No supera limite", "Ejercicio05");
check(new feip.excepciones.combinadas.Ejercicio06().procesar(1, "3", new String[]{"9","12"}), "Resultado: 4", "Ejercicio06");
check(new feip.excepciones.combinadas.Ejercicio06().procesar(0, "2", new String[]{null}), "Numero invalido", "Ejercicio06");
check(new feip.excepciones.combinadas.Ejercicio07().procesar(0, "3", new String[]{"Java"}), "Prefijo: Jav", "Ejercicio07");
check(new feip.excepciones.combinadas.Ejercicio07().procesar(0, "-1", new String[]{"Java"}), "Longitud fuera de rango", "Ejercicio07");
check(new feip.excepciones.combinadas.Ejercicio08().procesar(0, "3", new int[]{5}), "Resultado: 15", "Ejercicio08");
check(new feip.excepciones.combinadas.Ejercicio08().procesar(0, "0", null), "Factor no positivo", "Ejercicio08");
check(new feip.excepciones.combinadas.Ejercicio09().procesar(0, "3", new int[]{11}), "Resto: 2", "Ejercicio09");
check(new feip.excepciones.combinadas.Ejercicio09().procesar(0, "0", new int[]{11}), "Division por cero", "Ejercicio09");
check(new feip.excepciones.combinadas.Ejercicio10().procesar(0, "av", new String[]{"Java"}), "Encontrado", "Ejercicio10");
check(new feip.excepciones.combinadas.Ejercicio10().procesar(0, null, new String[]{"Java"}), "Dato nulo", "Ejercicio10");
check(new feip.excepciones.examen.Ejercicio11().procesar(1, "0", new int[][]{{2},{5}}), "Resultado: 20", "Ejercicio11");
check(new feip.excepciones.examen.Ejercicio11().procesar(0, "0", new int[][]{null}), "Matriz o fila nula", "Ejercicio11");
check(new feip.excepciones.examen.Ejercicio12().procesar(0, "2", new int[][]{{4,8}}), "Resultado: 8", "Ejercicio12");
check(new feip.excepciones.examen.Ejercicio12().procesar(0, "2", new int[][]{{}}), "Fila vacia", "Ejercicio12");
check(new feip.excepciones.examen.Ejercicio13().procesar(1, "2", List.of(8,12)), "Resultado: 6", "Ejercicio13");
check(new feip.excepciones.examen.Ejercicio13().procesar(0, "2", Arrays.asList((Integer)null)), "Lista o elemento nulo", "Ejercicio13");
check(new feip.excepciones.examen.Ejercicio14().procesar(0, "7", List.of("5")), "Resultado: 12", "Ejercicio14");
check(new feip.excepciones.examen.Ejercicio14().procesar(0, "7", Arrays.asList((String)null)), "Numero invalido", "Ejercicio14");
check(new feip.excepciones.examen.Ejercicio15().procesar(0, "60", new int[]{80}), "Aprobado", "Ejercicio15");
check(new feip.excepciones.examen.Ejercicio15().procesar(0, "60", new int[]{101}), "Fuera de rango", "Ejercicio15");
check(new feip.excepciones.examen.Ejercicio16().procesar(0, "2", new int[]{8}), "Resultado: 4 - Fin", "Ejercicio16");
check(new feip.excepciones.examen.Ejercicio16().procesar(0, "0", new int[]{8}), "Division por cero - Fin", "Ejercicio16");
check(new feip.excepciones.examen.Ejercicio17().procesar(0, "1", new String[]{"Java"}), "Caracter: a - Proceso terminado", "Ejercicio17");
check(new feip.excepciones.examen.Ejercicio17().procesar(0, "9", new String[]{"Java"}), "Indice de cadena invalido - Proceso terminado", "Ejercicio17");
check(new feip.excepciones.examen.Ejercicio18().procesar(1, "2", new int[]{3,4,5}), "Resultado: 9 - Fin", "Ejercicio18");
check(new feip.excepciones.examen.Ejercicio18().procesar(2, "1", new int[]{3,4,5}), "Intervalo invertido - Fin", "Ejercicio18");
check(new feip.excepciones.examen.Ejercicio19().procesar(0, "30", new int[]{100}), "Saldo: 70 - Operacion finalizada", "Ejercicio19");
check(new feip.excepciones.examen.Ejercicio19().procesar(0, "101", new int[]{100}), "Retiro invalido - Operacion finalizada", "Ejercicio19");
check(new feip.excepciones.examen.Ejercicio20().procesar(0, "2", new int[][]{{8,5}}), "Resultado: 6 - Control finalizado", "Ejercicio20");
check(new feip.excepciones.examen.Ejercicio20().procesar(0, "0", new int[][]{{8}}), "Division por cero - Control finalizado", "Ejercicio20");
check(new feip.excepciones.examen.Ejercicio20().procesar(0, "0", new int[][]{{}}), "Resultado: 0 - Control finalizado", "Ejercicio20");
System.out.println("45 ejemplos correctos");
}
}
