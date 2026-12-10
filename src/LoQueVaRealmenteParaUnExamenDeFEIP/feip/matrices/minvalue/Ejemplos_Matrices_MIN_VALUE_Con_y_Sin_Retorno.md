# Matrices en Java — Integer.MIN_VALUE

Dos ejemplos estilo CodeRunner para buscar el máximo de una matriz, con retorno y sin retorno. Se supone que la matriz no es `null`, que sus filas no son `null` y que contiene al menos un elemento.

## 01 — Con retorno (`int`)

**Letra:** implementar un método que reciba una matriz de enteros y devuelva su elemento mayor. No modificar la matriz original.

```java
package feip.matrices.minvalue.conretorno;

// Clase que contiene el método de búsqueda
public class MaximoConRetorno {

    // Recibir una matriz y devolver un entero
    public int buscarMayor(int[][] matriz) {

        // Inicializar con el menor entero posible (-2147483648)
        int mayor = Integer.MIN_VALUE;

        // Recorrer las filas de la matriz
        for (int i = 0; i < matriz.length; i++) {

            // Recorrer las columnas de la fila actual
            for (int j = 0; j < matriz[i].length; j++) {

                // Comparar la celda actual con el mayor encontrado
                if (matriz[i][j] > mayor) {

                    // Actualizar el mayor si encontramos un valor superior
                    mayor = matriz[i][j];

                } // Fin del if

            } // Fin del for de columnas

        } // Fin del for de filas

        // Devolver el mayor después de recorrer toda la matriz
        return mayor;

    } // Fin del método

} // Fin de la clase
```

**Ejemplo:** `buscarMayor(new int[][] {{-8, -3, -10}, {-2, -15, -6}})` devuelve `-2`.

## 02 — Sin retorno (`void`)

**Letra:** implementar un método que reciba una matriz de enteros e imprima su elemento mayor. El método no debe devolver ningún valor ni modificar la matriz original.

```java
package feip.matrices.minvalue.sinretorno;

// Clase que contiene el método de búsqueda e impresión
public class MaximoSinRetorno {

    // Recibir una matriz sin devolver un valor
    public void mostrarMayor(int[][] matriz) {

        // Inicializar con el menor entero posible (-2147483648)
        int mayor = Integer.MIN_VALUE;

        // Recorrer las filas de la matriz
        for (int i = 0; i < matriz.length; i++) {

            // Recorrer las columnas de la fila actual
            for (int j = 0; j < matriz[i].length; j++) {

                // Comparar la celda actual con el mayor encontrado
                if (matriz[i][j] > mayor) {

                    // Actualizar el mayor si encontramos un valor superior
                    mayor = matriz[i][j];

                } // Fin del if

            } // Fin del for de columnas

        } // Fin del for de filas

        // Imprimir el mayor después de recorrer toda la matriz
        System.out.println(mayor);

    } // Fin del método

} // Fin de la clase
```

**Ejemplo:** `mostrarMayor(new int[][] {{-8, -3, -10}, {-2, -15, -6}})` imprime `-2`.

## Traza de escritorio (válida para ambos ejemplos)

| i | j | Valor actual | Mayor anterior | ¿Es mayor? | Mayor actualizado |
|---|---|---:|---:|---|---:|
| 0 | 0 | -8 | -2147483648 | Sí | -8 |
| 0 | 1 | -3 | -8 | Sí | -3 |
| 0 | 2 | -10 | -3 | No | -3 |
| 1 | 0 | -2 | -3 | Sí | -2 |
| 1 | 1 | -15 | -2 | No | -2 |
| 1 | 2 | -6 | -2 | No | -2 |

## Diferencias fundamentales

| Con retorno | Sin retorno |
|---|---|
| `public int buscarMayor(int[][] matriz)` | `public void mostrarMayor(int[][] matriz)` |
| `return mayor;` | `System.out.println(mayor);` |
| Permite almacenar el resultado en otra variable | Imprime el resultado sin devolverlo |

Se utiliza `Integer.MIN_VALUE` porque iniciar `mayor` en `0` produciría un resultado incorrecto cuando todos los elementos son negativos. El máximo se busca con `>`, no con `<`.

En IntelliJ IDEA, cada clase pública debe guardarse en un archivo con su mismo nombre, dentro de su paquete correspondiente. En CodeRunner, si solo se solicita el método, copiar únicamente el método y respetar la firma de la letra.
