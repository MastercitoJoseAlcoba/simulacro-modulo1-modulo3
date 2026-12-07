package Apoyo_Diciembre2026.Apoyo_Diciembre2026.feip_trazas_codigo;

import java.util.Stack;
public class Ejercicio11_Stack {
    public static void main(String[] args) {
        Stack<String> nombres = new Stack<>();
        nombres.push("Lucas"); // [Lucas]
        nombres.push("Elena"); // [Lucas, Elena]
        nombres.push("Mateo"); // [Lucas, Elena, Mateo]
        nombres.push("Sofia"); // [Lucas, Elena, Mateo, Sofia]
        nombres.pop(); // Elimina Sofia.
        nombres.push("Javier"); // [Lucas, Elena, Mateo, Javier]
        nombres.pop(); // Elimina Javier.
        nombres.pop(); // Elimina Mateo.
        nombres.push("Pablo"); // [Lucas, Elena, Pablo]
        System.out.println(nombres);
    }

}
