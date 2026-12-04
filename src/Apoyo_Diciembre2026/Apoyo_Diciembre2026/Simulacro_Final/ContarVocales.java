package Apoyo_Diciembre2026.Apoyo_Diciembre2026.Simulacro_Final;

public class ContarVocales {
    public int contarVocales(String texto) {
        int contador = 0;
        texto = texto.toLowerCase(java.util.Locale.ROOT);
        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);
            if (letra == 'a' || letra == 'e' || letra == 'i' ||
                letra == 'o' || letra == 'u') {
                contador++;
            }
        }
        return contador;
    }
}
