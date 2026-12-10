# Teórico breve — Matrices e Integer.MIN_VALUE

## 1. ¿Qué es Integer.MIN_VALUE?

`Integer.MIN_VALUE` es una constante de Java que representa el menor valor del tipo `int`: **-2147483648** (−2³¹). Se utiliza como valor inicial cuando buscamos un máximo sin saber qué datos contiene la matriz. `Integer.MAX_VALUE` (2147483647) se usa normalmente para inicializar una búsqueda de mínimo, no de máximo.

```java
int mayor = Integer.MIN_VALUE; // Punto de partida para buscar un máximo.
```

Si inicializás `mayor = 0` y todos los datos son negativos, ningún dato supera a cero. El resultado sería 0, aunque no exista en la matriz.

## 2. Ejemplo detallado: máximo de toda la matriz

**Letra:** Recibir una matriz rectangular de enteros no nula y no vacía y devolver su máximo, sin modificarla.

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio01_MaximoMatrizRetorno { // Declarar la clase del ejercicio.

    public int maximo(int[][] matriz) { // Recibir la matriz y devolver int.
        int mayor = Integer.MIN_VALUE; // Iniciar con el menor int posible, no con cero.
        for (int i = 0; i < matriz.length; i++) { // Recorrer todas las filas.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de la fila actual.
                if (matriz[i][j] > mayor) { // Comparar la celda con el máximo guardado.
                    mayor = matriz[i][j]; // Actualizar el máximo.
                } // Fin del if.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        return mayor; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

Entrada:

```java
int[][] matriz = {
    {-8, -3},
    {-10, -2}
};
```

### Traza de escritorio

| i | j | Valor actual | Mayor antes | ¿Valor > mayor? | Mayor después |
|---|---|---|---|---|---|
| 0 | 0 | -8 | -2147483648 | Sí | -8 |
| 0 | 1 | -3 | -8 | Sí | -3 |
| 1 | 0 | -10 | -3 | No | -3 |
| 1 | 1 | -2 | -3 | Sí | -2 |

Resultado: `-2`.

## 3. El mismo ejemplo sin retorno

**Letra:** Imprimir el mayor entero de la matriz usando un método `void`.

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio11_MaximoMatrizVoid { // Declarar la clase del ejercicio.

    public void maximoMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Iniciar con el menor int posible, no con cero.
        for (int i = 0; i < matriz.length; i++) { // Recorrer todas las filas.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de la fila actual.
                if (matriz[i][j] > mayor) { // Comparar la celda con el máximo guardado.
                    mayor = matriz[i][j]; // Actualizar el máximo.
                } // Fin del if.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        System.out.println(mayor); // Imprimir el máximo después de terminar el recorrido.
    } // Fin del método.
} // Fin de la clase.
```

Salida por consola: `-2`.

| Con retorno | Sin retorno |
|---|---|
| `public int maximo(int[][] matriz)` | `public void maximoMostrar(int[][] matriz)` |
| `return mayor;` | `System.out.println(mayor);` |
| Devuelve un valor al método que llama. | Imprime el valor; no devuelve un dato. |
| `int x = objeto.maximo(matriz);` | `objeto.maximoMostrar(matriz);` |

Un método `void` puede usar `return;` sin valor para terminar anticipadamente, pero no `return mayor;`.

## 4. Máximo de una fila vs. fila con mayor suma

En una fila buscás el mayor elemento reiniciando `mayor` en cada fila. Para encontrar la fila de mayor suma, mantenés `mayorSuma` **fuera** del recorrido de filas y reiniciás `suma` **dentro**.

```java
int mayorSuma = Integer.MIN_VALUE; // Conserva el máximo entre todas las filas.
int filaMayor = 0; // Índice inicial válido.
for (int i = 0; i < matriz.length; i++) { // Recorrer filas.
    int suma = 0; // Reiniciar la suma de la fila actual.
    for (int j = 0; j < matriz[i].length; j++) { // Recorrer columnas.
        suma += matriz[i][j]; // Acumular la fila.
    } // Fin del for interno.
    if (suma > mayorSuma) { // Comparar sumas cuando la fila está completa.
        mayorSuma = suma; // Guardar la mejor suma.
        filaMayor = i; // Guardar el índice ganador.
    } // Fin del if.
} // Fin del for externo.
```

Este fragmento supone matriz rectangular no vacía y sumas que caben en `int`.

## 5. Condiciones y recorridos útiles

| Objetivo | Patrón |
|---|---|
| Número mayor | `valor > mayor` |
| Todas las filas | `i < matriz.length` |
| Columnas de una fila | `j < matriz[i].length` |
| Diagonal principal (cuadrada) | `matriz[i][i]` |
| Diagonal secundaria (cuadrada) | `matriz[i][n - 1 - i]` |
| Borde exterior | primera o última fila, o primera o última columna (`||`) |
| Interior | iniciar en 1 y terminar antes del último índice |

## 6. Errores frecuentes

- Usar cero como máximo inicial cuando hay negativos.
- Reiniciar `mayor` en cada celda, perdiendo el máximo previo.
- Confundir `i` (fila) con `j` (columna).
- Colocar `return` o la impresión del máximo global dentro de un `for`, antes de terminar el recorrido.
- Usar `>=` si la letra pide conservar la primera aparición en caso de empate.
- Confundir `Integer.MIN_VALUE` con un indicador inequívoco de error: puede ser un dato válido. Si se permite una matriz vacía, debe definirse un comportamiento específico, por ejemplo una excepción o un retorno opcional.
- Usar `int` para sumas fuera de rango: en ese caso se debe considerar `long` y `Long.MIN_VALUE`.

**Complejidad:** recorrer una matriz rectangular completa cuesta O(filas × columnas). Recorrer una sola diagonal de una matriz cuadrada cuesta O(n). Para el máximo global se utiliza O(1) de memoria adicional.
