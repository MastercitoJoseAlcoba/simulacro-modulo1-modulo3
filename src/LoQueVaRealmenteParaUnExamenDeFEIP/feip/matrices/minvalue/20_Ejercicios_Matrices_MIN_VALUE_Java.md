# 20 ejercicios de matrices en Java — Integer.MIN_VALUE

**Paquete:** `feip.matrices.minvalue`.

## Convenciones

- Los métodos reciben una matriz rectangular `int[][]`, no nula, con al menos una fila y una columna; ninguna fila es nula. Los ejercicios de diagonales requieren matriz cuadrada; el interior requiere al menos 3 × 3.
- No se modifica la matriz original. Los índices empiezan en 0. En caso de empate se conserva la primera posición cuando corresponda.
- Para las sumas se garantiza que todas las sumas parciales y finales caben en `int`.
- Los ejercicios 01–10 retornan un resultado; 11–20 imprimen el resultado con `void`. No se requiere `main` en CodeRunner.
- La matriz de ejemplo común es:

```java
int[][] matriz = {
    {-9, -3, -8},
    {-4, -2, -7},
    {-6, -5, -1}
};
```

Se eligieron valores negativos para mostrar por qué iniciar el máximo en cero puede producir un resultado incorrecto.


## Nivel 1 — Con retorno

### 01 — Máximo de toda la matriz

**Letra:** Recorrer todas las celdas y determinar el mayor entero. Devolver el valor máximo.

**Firma:** `public int maximo(int[][] matriz)`

**Código comentado:**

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

**Ejemplo (matriz común):** valor retornado: `-1`.

---

### 02 — Máximo de cada fila

**Letra:** Obtener el máximo de cada fila, en orden de índice. Devolver un array con los máximos.

**Firma:** `public int[] maximosFilas(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio02_MaximosFilasRetorno { // Declarar la clase del ejercicio.

    public int[] maximosFilas(int[][] matriz) { // Recibir la matriz y devolver int[].
        int[] resultado = new int[matriz.length]; // Reservar una posición por fila.
        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas.
            int mayor = Integer.MIN_VALUE; // Reiniciar el máximo al comenzar cada fila.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de esta fila.
                if (matriz[i][j] > mayor) { // Verificar si aparece un valor superior.
                    mayor = matriz[i][j]; // Guardar el nuevo máximo de la fila.
                } // Fin del if.
            } // Fin del for de columnas.
            resultado[i] = mayor; // Guardar el máximo al terminar la fila.
        } // Fin del for de filas.
        
        return resultado; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** valor retornado: `[-3, -2, -1]`.

---

### 03 — Máximo de cada columna

**Letra:** Obtener el máximo de cada columna, en orden de índice. Devolver un array con los máximos.

**Firma:** `public int[] maximosColumnas(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio03_MaximosColumnasRetorno { // Declarar la clase del ejercicio.

    public int[] maximosColumnas(int[][] matriz) { // Recibir la matriz y devolver int[].
        int[] resultado = new int[matriz[0].length]; // Reservar una posición por columna.
        for (int j = 0; j < matriz[0].length; j++) { // Recorrer primero las columnas.
            int mayor = Integer.MIN_VALUE; // Reiniciar el máximo para la columna actual.
            for (int i = 0; i < matriz.length; i++) { // Recorrer todas las filas de esta columna.
                if (matriz[i][j] > mayor) { // Comparar la celda con el máximo de la columna.
                    mayor = matriz[i][j]; // Actualizar el máximo.
                } // Fin del if.
            } // Fin del for de filas.
            resultado[j] = mayor; // Guardar el máximo de la columna terminada.
        } // Fin del for de columnas.
        
        return resultado; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** valor retornado: `[-4, -2, -1]`.

---

### 04 — Fila con mayor suma

**Letra:** Sumar cada fila y determinar el índice de la fila cuya suma sea mayor. En empate, elegir la primera. Se garantiza que las sumas parciales y finales caben en int. Devolver el índice correspondiente.

**Firma:** `public int filaMayorSuma(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio04_FilaMayorSumaRetorno { // Declarar la clase del ejercicio.

    public int filaMayorSuma(int[][] matriz) { // Recibir la matriz y devolver int.
        int mayorSuma = Integer.MIN_VALUE; // Inicializar la mayor suma posible encontrada.
        int filaMayor = 0; // Elegir inicialmente la primera fila; los índices empiezan en cero.
        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas.
            int suma = 0; // Reiniciar el acumulador para la fila actual.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de esta fila.
                suma += matriz[i][j]; // Acumular el valor de cada celda.
            } // Fin del for de columnas.
            if (suma > mayorSuma) { // Comparar sumas completas, no celdas individuales.
                mayorSuma = suma; // Guardar la mayor suma encontrada.
                filaMayor = i; // Guardar el índice de la fila ganadora.
            } // Fin del if; en empate se conserva la primera fila.
        } // Fin del for de filas.
        
        return filaMayor; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** valor retornado: `2`.

---

### 05 — Columna con mayor suma

**Letra:** Sumar cada columna y determinar el índice de la columna cuya suma sea mayor. En empate, elegir la primera. Se garantiza que las sumas parciales y finales caben en int. Devolver el índice correspondiente.

**Firma:** `public int columnaMayorSuma(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio05_ColumnaMayorSumaRetorno { // Declarar la clase del ejercicio.

    public int columnaMayorSuma(int[][] matriz) { // Recibir la matriz y devolver int.
        int mayorSuma = Integer.MIN_VALUE; // Inicializar la mayor suma con el menor int.
        int columnaMayor = 0; // Elegir inicialmente la primera columna.
        for (int j = 0; j < matriz[0].length; j++) { // Recorrer las columnas.
            int suma = 0; // Reiniciar el acumulador para cada columna.
            for (int i = 0; i < matriz.length; i++) { // Recorrer las filas de esta columna.
                suma += matriz[i][j]; // Sumar el valor de la celda actual.
            } // Fin del for de filas.
            if (suma > mayorSuma) { // Comparar la suma completa con la mayor anterior.
                mayorSuma = suma; // Actualizar la mayor suma.
                columnaMayor = j; // Guardar el índice de la columna ganadora.
            } // Fin del if; conservar la primera columna en empate.
        } // Fin del for de columnas.
        
        return columnaMayor; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** valor retornado: `1`.

---

### 06 — Máximo de la diagonal principal

**Letra:** Buscar el mayor valor de la diagonal principal (fila igual a columna). La matriz debe ser cuadrada. Devolver el valor máximo.

**Firma:** `public int maximoDiagonalPrincipal(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio06_MaximoDiagonalPrincipalRetorno { // Declarar la clase del ejercicio.

    public int maximoDiagonalPrincipal(int[][] matriz) { // Recibir la matriz y devolver int.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 0; i < matriz.length; i++) { // Recorrer los índices de la diagonal.
            int valor = matriz[i][i]; // Obtener la celda cuya fila y columna coinciden.
            if (valor > mayor) { // Comparar el elemento diagonal con el máximo.
                mayor = valor; // Actualizar el máximo de la diagonal.
            } // Fin del if.
        } // Fin del for.
        
        return mayor; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** valor retornado: `-1`.

---

### 07 — Máximo de la diagonal secundaria

**Letra:** Buscar el mayor valor de la diagonal secundaria (fila más columna igual a n - 1). La matriz debe ser cuadrada. Devolver el valor máximo.

**Firma:** `public int maximoDiagonalSecundaria(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio07_MaximoDiagonalSecundariaRetorno { // Declarar la clase del ejercicio.

    public int maximoDiagonalSecundaria(int[][] matriz) { // Recibir la matriz y devolver int.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        int n = matriz.length; // Guardar el tamaño de la matriz cuadrada.
        for (int i = 0; i < n; i++) { // Recorrer cada fila de la diagonal.
            int j = n - 1 - i; // Calcular la columna desde la derecha hacia la izquierda.
            int valor = matriz[i][j]; // Leer la celda correspondiente de la diagonal.
            if (valor > mayor) { // Comparar el valor con el máximo guardado.
                mayor = valor; // Actualizar el máximo.
            } // Fin del if.
        } // Fin del for.
        
        return mayor; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** valor retornado: `-2`.

---

### 08 — Máximo del perímetro

**Letra:** Buscar el mayor valor de las celdas del borde exterior. No considerar las celdas interiores. Devolver el valor máximo.

**Firma:** `public int maximoPerimetro(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio08_MaximoPerimetroRetorno { // Declarar la clase del ejercicio.

    public int maximoPerimetro(int[][] matriz) { // Recibir la matriz y devolver int.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 0; i < matriz.length; i++) { // Recorrer todas las filas.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de la fila.
                if (i == 0 || i == matriz.length - 1 || // Primera o última fila.
                    j == 0 || j == matriz[i].length - 1) { // Primera o última columna.
                    if (matriz[i][j] > mayor) { // Comparar solo si la celda está en el borde.
                        mayor = matriz[i][j]; // Actualizar el máximo del perímetro.
                    } // Fin del if de comparación.
                } // Fin del if del perímetro.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        return mayor; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** valor retornado: `-1`.

---

### 09 — Máximo del interior

**Letra:** Buscar el mayor valor de las celdas interiores, excluyendo el perímetro. La matriz debe tener al menos 3 filas y 3 columnas. Devolver el valor máximo.

**Firma:** `public int maximoInterior(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio09_MaximoInteriorRetorno { // Declarar la clase del ejercicio.

    public int maximoInterior(int[][] matriz) { // Recibir la matriz y devolver int.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 1; i < matriz.length - 1; i++) { // Omitir la primera y última fila.
            for (int j = 1; j < matriz[i].length - 1; j++) { // Omitir primera y última columna.
                if (matriz[i][j] > mayor) { // Comparar únicamente las celdas interiores.
                    mayor = matriz[i][j]; // Actualizar el máximo interior.
                } // Fin del if.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        return mayor; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** valor retornado: `-2`.

---

### 10 — Posición del máximo

**Letra:** Encontrar los índices de fila y columna del mayor elemento. En empate, elegir la primera aparición recorriendo por filas. Devolver un array de dos posiciones `[fila, columna]`.

**Firma:** `public int[] posicionMaximo(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio10_PosicionMaximoRetorno { // Declarar la clase del ejercicio.

    public int[] posicionMaximo(int[][] matriz) { // Recibir la matriz y devolver int[].
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        int fila = 0; // Guardar la fila de la primera celda como posición inicial válida.
        int columna = 0; // Guardar la columna de la primera celda.
        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas en orden.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas en orden.
                if (matriz[i][j] > mayor) { // Actualizar solo si el valor es estrictamente mayor.
                    mayor = matriz[i][j]; // Guardar el nuevo máximo.
                    fila = i; // Guardar el índice de su fila.
                    columna = j; // Guardar el índice de su columna.
                } // Fin del if; un empate no reemplaza la primera posición.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        int[] resultado = {fila, columna}; // Construir el array con las dos coordenadas.
        
        return resultado; // Devolver el resultado al terminar todos los recorridos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** valor retornado: `[2, 2]`.

---

## Nivel 2 — Sin retorno (`void`)

### 11 — Máximo de toda la matriz

**Letra:** Recorrer todas las celdas y determinar el mayor entero. Imprimir el resultado como se muestra en el ejemplo. El método debe ser `void`.

**Firma:** `public void maximoMostrar(int[][] matriz)`

**Código comentado:**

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

**Ejemplo (matriz común):** salida por consola: `-1`.

---

### 12 — Máximo de cada fila

**Letra:** Obtener el máximo de cada fila, en orden de índice. Imprimir el resultado como se muestra en el ejemplo. El método debe ser `void`.

**Firma:** `public void maximosFilasMostrar(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

import java.util.Arrays; // Permite imprimir el contenido de un array.

public class Ejercicio12_MaximosFilasVoid { // Declarar la clase del ejercicio.

    public void maximosFilasMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int[] resultado = new int[matriz.length]; // Reservar una posición por fila.
        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas.
            int mayor = Integer.MIN_VALUE; // Reiniciar el máximo al comenzar cada fila.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de esta fila.
                if (matriz[i][j] > mayor) { // Verificar si aparece un valor superior.
                    mayor = matriz[i][j]; // Guardar el nuevo máximo de la fila.
                } // Fin del if.
            } // Fin del for de columnas.
            resultado[i] = mayor; // Guardar el máximo al terminar la fila.
        } // Fin del for de filas.
        
        System.out.println(Arrays.toString(resultado)); // Convertir el array a texto e imprimir sus valores.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** salida por consola: `[-3, -2, -1]`.

---

### 13 — Máximo de cada columna

**Letra:** Obtener el máximo de cada columna, en orden de índice. Imprimir el resultado como se muestra en el ejemplo. El método debe ser `void`.

**Firma:** `public void maximosColumnasMostrar(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

import java.util.Arrays; // Permite imprimir el contenido de un array.

public class Ejercicio13_MaximosColumnasVoid { // Declarar la clase del ejercicio.

    public void maximosColumnasMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int[] resultado = new int[matriz[0].length]; // Reservar una posición por columna.
        for (int j = 0; j < matriz[0].length; j++) { // Recorrer primero las columnas.
            int mayor = Integer.MIN_VALUE; // Reiniciar el máximo para la columna actual.
            for (int i = 0; i < matriz.length; i++) { // Recorrer todas las filas de esta columna.
                if (matriz[i][j] > mayor) { // Comparar la celda con el máximo de la columna.
                    mayor = matriz[i][j]; // Actualizar el máximo.
                } // Fin del if.
            } // Fin del for de filas.
            resultado[j] = mayor; // Guardar el máximo de la columna terminada.
        } // Fin del for de columnas.
        
        System.out.println(Arrays.toString(resultado)); // Convertir el array a texto e imprimir sus valores.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** salida por consola: `[-4, -2, -1]`.

---

### 14 — Fila con mayor suma

**Letra:** Sumar cada fila y determinar el índice de la fila cuya suma sea mayor. En empate, elegir la primera. Se garantiza que las sumas parciales y finales caben en int. Imprimir el resultado como índice y suma. El método debe ser `void`.

**Firma:** `public void filaMayorSumaMostrar(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio14_FilaMayorSumaVoid { // Declarar la clase del ejercicio.

    public void filaMayorSumaMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayorSuma = Integer.MIN_VALUE; // Inicializar la mayor suma posible encontrada.
        int filaMayor = 0; // Elegir inicialmente la primera fila; los índices empiezan en cero.
        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas.
            int suma = 0; // Reiniciar el acumulador para la fila actual.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de esta fila.
                suma += matriz[i][j]; // Acumular el valor de cada celda.
            } // Fin del for de columnas.
            if (suma > mayorSuma) { // Comparar sumas completas, no celdas individuales.
                mayorSuma = suma; // Guardar la mayor suma encontrada.
                filaMayor = i; // Guardar el índice de la fila ganadora.
            } // Fin del if; en empate se conserva la primera fila.
        } // Fin del for de filas.
        
        System.out.println("Fila " + filaMayor + ": " + mayorSuma); // Imprimir el índice y la suma de la fila ganadora.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** salida por consola: `Fila 2: -12`.

---

### 15 — Columna con mayor suma

**Letra:** Sumar cada columna y determinar el índice de la columna cuya suma sea mayor. En empate, elegir la primera. Se garantiza que las sumas parciales y finales caben en int. Imprimir el resultado como índice y suma. El método debe ser `void`.

**Firma:** `public void columnaMayorSumaMostrar(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio15_ColumnaMayorSumaVoid { // Declarar la clase del ejercicio.

    public void columnaMayorSumaMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayorSuma = Integer.MIN_VALUE; // Inicializar la mayor suma con el menor int.
        int columnaMayor = 0; // Elegir inicialmente la primera columna.
        for (int j = 0; j < matriz[0].length; j++) { // Recorrer las columnas.
            int suma = 0; // Reiniciar el acumulador para cada columna.
            for (int i = 0; i < matriz.length; i++) { // Recorrer las filas de esta columna.
                suma += matriz[i][j]; // Sumar el valor de la celda actual.
            } // Fin del for de filas.
            if (suma > mayorSuma) { // Comparar la suma completa con la mayor anterior.
                mayorSuma = suma; // Actualizar la mayor suma.
                columnaMayor = j; // Guardar el índice de la columna ganadora.
            } // Fin del if; conservar la primera columna en empate.
        } // Fin del for de columnas.
        
        System.out.println("Columna " + columnaMayor + ": " + mayorSuma); // Imprimir el índice y la suma de la columna ganadora.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** salida por consola: `Columna 1: -10`.

---

### 16 — Máximo de la diagonal principal

**Letra:** Buscar el mayor valor de la diagonal principal (fila igual a columna). La matriz debe ser cuadrada. Imprimir el resultado como se muestra en el ejemplo. El método debe ser `void`.

**Firma:** `public void maximoDiagonalPrincipalMostrar(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio16_MaximoDiagonalPrincipalVoid { // Declarar la clase del ejercicio.

    public void maximoDiagonalPrincipalMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 0; i < matriz.length; i++) { // Recorrer los índices de la diagonal.
            int valor = matriz[i][i]; // Obtener la celda cuya fila y columna coinciden.
            if (valor > mayor) { // Comparar el elemento diagonal con el máximo.
                mayor = valor; // Actualizar el máximo de la diagonal.
            } // Fin del if.
        } // Fin del for.
        
        System.out.println(mayor); // Imprimir el máximo después de terminar el recorrido.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** salida por consola: `-1`.

---

### 17 — Máximo de la diagonal secundaria

**Letra:** Buscar el mayor valor de la diagonal secundaria (fila más columna igual a n - 1). La matriz debe ser cuadrada. Imprimir el resultado como se muestra en el ejemplo. El método debe ser `void`.

**Firma:** `public void maximoDiagonalSecundariaMostrar(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio17_MaximoDiagonalSecundariaVoid { // Declarar la clase del ejercicio.

    public void maximoDiagonalSecundariaMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        int n = matriz.length; // Guardar el tamaño de la matriz cuadrada.
        for (int i = 0; i < n; i++) { // Recorrer cada fila de la diagonal.
            int j = n - 1 - i; // Calcular la columna desde la derecha hacia la izquierda.
            int valor = matriz[i][j]; // Leer la celda correspondiente de la diagonal.
            if (valor > mayor) { // Comparar el valor con el máximo guardado.
                mayor = valor; // Actualizar el máximo.
            } // Fin del if.
        } // Fin del for.
        
        System.out.println(mayor); // Imprimir el máximo después de terminar el recorrido.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** salida por consola: `-2`.

---

### 18 — Máximo del perímetro

**Letra:** Buscar el mayor valor de las celdas del borde exterior. No considerar las celdas interiores. Imprimir el resultado como se muestra en el ejemplo. El método debe ser `void`.

**Firma:** `public void maximoPerimetroMostrar(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio18_MaximoPerimetroVoid { // Declarar la clase del ejercicio.

    public void maximoPerimetroMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 0; i < matriz.length; i++) { // Recorrer todas las filas.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas de la fila.
                if (i == 0 || i == matriz.length - 1 || // Primera o última fila.
                    j == 0 || j == matriz[i].length - 1) { // Primera o última columna.
                    if (matriz[i][j] > mayor) { // Comparar solo si la celda está en el borde.
                        mayor = matriz[i][j]; // Actualizar el máximo del perímetro.
                    } // Fin del if de comparación.
                } // Fin del if del perímetro.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        System.out.println(mayor); // Imprimir el máximo después de terminar el recorrido.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** salida por consola: `-1`.

---

### 19 — Máximo del interior

**Letra:** Buscar el mayor valor de las celdas interiores, excluyendo el perímetro. La matriz debe tener al menos 3 filas y 3 columnas. Imprimir el resultado como se muestra en el ejemplo. El método debe ser `void`.

**Firma:** `public void maximoInteriorMostrar(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio19_MaximoInteriorVoid { // Declarar la clase del ejercicio.

    public void maximoInteriorMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        for (int i = 1; i < matriz.length - 1; i++) { // Omitir la primera y última fila.
            for (int j = 1; j < matriz[i].length - 1; j++) { // Omitir primera y última columna.
                if (matriz[i][j] > mayor) { // Comparar únicamente las celdas interiores.
                    mayor = matriz[i][j]; // Actualizar el máximo interior.
                } // Fin del if.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        System.out.println(mayor); // Imprimir el máximo después de terminar el recorrido.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** salida por consola: `-2`.

---

### 20 — Posición del máximo

**Letra:** Encontrar los índices de fila y columna del mayor elemento. En empate, elegir la primera aparición recorriendo por filas. Imprimir el resultado como fila, columna y valor máximo. El método debe ser `void`.

**Firma:** `public void posicionMaximoMostrar(int[][] matriz)`

**Código comentado:**

```java
package feip.matrices.minvalue; // Ubicar la clase dentro del paquete del proyecto.

public class Ejercicio20_PosicionMaximoVoid { // Declarar la clase del ejercicio.

    public void posicionMaximoMostrar(int[][] matriz) { // Recibir la matriz sin devolver un valor.
        int mayor = Integer.MIN_VALUE; // Inicializar el máximo con el menor int.
        int fila = 0; // Guardar la fila de la primera celda como posición inicial válida.
        int columna = 0; // Guardar la columna de la primera celda.
        for (int i = 0; i < matriz.length; i++) { // Recorrer las filas en orden.
            for (int j = 0; j < matriz[i].length; j++) { // Recorrer las columnas en orden.
                if (matriz[i][j] > mayor) { // Actualizar solo si el valor es estrictamente mayor.
                    mayor = matriz[i][j]; // Guardar el nuevo máximo.
                    fila = i; // Guardar el índice de su fila.
                    columna = j; // Guardar el índice de su columna.
                } // Fin del if; un empate no reemplaza la primera posición.
            } // Fin del for de columnas.
        } // Fin del for de filas.
        
        System.out.println("Fila " + fila + ", columna " + columna + ": " + mayor); // Imprimir coordenadas y valor máximo.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo (matriz común):** salida por consola: `Fila 2, columna 2: -1`.

---
