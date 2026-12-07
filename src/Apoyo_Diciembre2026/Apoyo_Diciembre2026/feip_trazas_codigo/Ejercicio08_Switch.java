package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;


public class Ejercicio08_Switch {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            switch (i) {
                case 0: System.out.print("X-"); // Sin break.
                case 1: System.out.print("Y-"); break;
                case 2: System.out.print("Z-"); // Sin break.
                case 3: System.out.print("W-"); break;
                default: System.out.print("F-");
            }
            // i=0: X-Y-; i=1: Y-; i=2: Z-W-; i=3: W-; i=4: F-
        }
        // Salida: X-Y-Y-Z-W-W-F-
    }

}
