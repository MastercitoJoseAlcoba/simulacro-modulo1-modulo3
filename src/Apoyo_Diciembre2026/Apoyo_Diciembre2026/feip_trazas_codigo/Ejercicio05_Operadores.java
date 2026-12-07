package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;


public class Ejercicio05_Operadores {
    public static void main(String[] args) {
        int a = 15, b = -10, c = 30;
        a--; // 14
        a--; // 13
        b++; // -9
        for (int i = 1; i < 6; i++) {
            b++; // -8, -7, -6, -5, -4
        }
        boolean oper = a + b > 10 || c + b < 20; // false || false
        int suma = a + b + c; // 39
        System.out.println(oper); // false
        System.out.println(suma); // 39
    }

}
