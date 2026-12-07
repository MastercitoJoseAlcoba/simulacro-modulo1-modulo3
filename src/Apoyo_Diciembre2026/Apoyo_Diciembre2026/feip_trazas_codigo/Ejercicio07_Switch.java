package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;


public class Ejercicio07_Switch {
    public static void main(String[] args) {
        for (int i = 5; i > 0; i--) {
            switch (i - 2) {
                case 0: System.out.print("A-"); break;
                case 1: System.out.print("B-"); // Sin break: sigue al caso 2.
                case 2: System.out.print("C-"); break;
                default: System.out.print("D-");
            }
            // i=5: D-; i=4: C-; i=3: B-C-; i=2: A-; i=1: D-
        }
        // Salida: D-C-B-C-A-D-
    }

}
