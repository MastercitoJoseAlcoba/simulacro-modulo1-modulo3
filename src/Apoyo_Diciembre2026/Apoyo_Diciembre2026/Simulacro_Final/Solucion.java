package Apoyo_Diciembre2026.Apoyo_Diciembre2026.Simulacro_Final;

import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

// Ejercicio 3: Agrupar productos por categoría.
class Solucion {
    public static Map<String, ArrayList<String>> agruparPorCategoria(
            String[] categorias, String[] productos) {
        Map<String, ArrayList<String>> resultado = new HashMap<>();
        if (categorias == null || productos == null) {
            return resultado;
        }
        int limite = Math.min(categorias.length, productos.length);
        for (int i = 0; i < limite; i++) {
            String categoria = categorias[i];
            String producto = productos[i];
            if (categoria != null && !categoria.isEmpty() &&
                producto != null && !producto.isEmpty()) {
                if (!resultado.containsKey(categoria)) {
                    resultado.put(categoria, new ArrayList<>());
                }
                resultado.get(categoria).add(producto);
            }
        }
        return resultado;
    }
}
