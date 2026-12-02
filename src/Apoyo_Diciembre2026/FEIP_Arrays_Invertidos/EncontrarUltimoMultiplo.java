package Apoyo_Diciembre2026.FEIP_Arrays_Invertidos;

public class EncontrarUltimoMultiplo {

    public int encontrarUltimoMultiplo(int[] numeros) {

        for (int i = numeros.length - 1; i >= 0; i--) {

            if (numeros[i] % 3 == 0) {
                return numeros[i];
            }
        }

        return -1;
    }
}
