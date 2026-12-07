package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;


public class Ejercicio06_Operadores {
    public static void main(String[] args) {
        int a = 8, b = 12, c = 20;
        a++; // 9
        b--; // 11
        c--; // 19
        for (int i = 5; i > 1; i--) {
            a++;
            b--;
            // i=5: a=10, b=10; i=4: a=11, b=9
            // i=3: a=12, b=8; i=2: a=13, b=7
        }
        boolean oper = a > b && c + b > 30; // true && false
        int suma = a + b + c; // 39
        System.out.println(oper); // false
        System.out.println(suma); // 39
    }

}
