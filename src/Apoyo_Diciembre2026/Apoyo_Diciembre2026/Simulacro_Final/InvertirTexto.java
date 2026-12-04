package Apoyo_Diciembre2026.Apoyo_Diciembre2026.Simulacro_Final;

public class InvertirTexto {
    public String invertirTexto(String texto) {
        String resultado = "";
        for (int i = texto.length() - 1; i >= 0; i--) {
            resultado += texto.charAt(i);
        }
        return resultado;
    }
}
