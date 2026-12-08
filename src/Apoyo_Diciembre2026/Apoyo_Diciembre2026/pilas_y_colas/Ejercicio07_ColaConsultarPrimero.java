import java.util.Queue;
import java.util.LinkedList;

public class Ejercicio07_ColaConsultarPrimero {
    public static void main(String[] args) {
        Queue<String> cola = new LinkedList<>();
        
        cola.offer("Ana");
        cola.offer("Pedro");
        cola.offer("Luis");
        System.out.println(cola.peek());
        System.out.println(cola);
    }
}
