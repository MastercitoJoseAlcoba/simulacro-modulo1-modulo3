# 20 ejercicios de try-catch — Java / FEIP

Ejercicios originales, no oficiales. Usar Java 17 o posterior, sin Streams. Los métodos reciben los parámetros directamente, sin Scanner ni main. No modificar las estructuras recibidas. Los índices comienzan en cero. Las operaciones enteras se suponen dentro del rango de int; la división entera trunca hacia cero. Integer.parseInt no acepta espacios exteriores. Cuando varias operaciones fallan, gana la primera excepción en orden de ejecución. Las operaciones y los mensajes se especifican en cada letra.


## 01 — Dividir elemento por texto

Implementar `public String procesar(int indice, String texto, int[] numeros)` en la clase `Ejercicio01`.

**Operaciones en orden:**

1. Convertir el texto a entero, sin recortar espacios.
2. Leer el elemento en la posición indicada.
3. Dividir como enteros y devolver el resultado.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Texto invalido` |
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |
| `ArithmeticException` | `Division por cero` |

**Ejemplos (argumentos Java → String devuelto):**

- `1, "2", new int[]{10,20,30}` → `Resultado: 10`
- `1, "x", null` → `Texto invalido`
- `0, "0", new int[]{10}` → `Division por cero`
- `4, "2", new int[]{10}` → `Indice invalido`
- `0, "2", null` → `Array nulo`

```java
public String procesar(int indice, String texto, int[] numeros) {
    // Completar
}
```


## 02 — Sumar un valor convertido

Implementar `public String procesar(int indice, String texto, int[] numeros)` en la clase `Ejercicio02`.

**Operaciones en orden:**

1. Leer el valor del array.
2. Convertir el texto a entero.
3. Devolver la suma.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |
| `NumberFormatException` | `Texto invalido` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "5", new int[]{7}` → `Resultado: 12`
- `4, "x", new int[]{7}` → `Indice invalido`

```java
public String procesar(int indice, String texto, int[] numeros) {
    // Completar
}
```


## 03 — Dividir texto por elemento

Implementar `public String procesar(int indice, String texto, int[] numeros)` en la clase `Ejercicio03`.

**Operaciones en orden:**

1. Convertir el texto a entero.
2. Obtener el divisor del array.
3. Calcular la división entera.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Texto invalido` |
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |
| `ArithmeticException` | `Division por cero` |

**Ejemplos (argumentos Java → String devuelto):**

- `1, "21", new int[]{3,4}` → `Resultado: 5`
- `0, "21", new int[]{0}` → `Division por cero`

```java
public String procesar(int indice, String texto, int[] numeros) {
    // Completar
}
```


## 04 — Acceder a un carácter de una palabra

Implementar `public String procesar(int indice, String texto, String[] palabras)` en la clase `Ejercicio04`.

**Operaciones en orden:**

1. Convertir el texto a un índice de carácter.
2. Seleccionar una cadena.
3. Leer el carácter indicado.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Texto invalido` |
| `ArrayIndexOutOfBoundsException` | `Indice de array invalido` |
| `StringIndexOutOfBoundsException` | `Indice de cadena invalido` |
| `NullPointerException` | `Dato nulo` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "2", new String[]{"Java"}` → `Caracter: v`
- `0, "5", new String[]{"Java"}` → `Indice de cadena invalido`
- `0, "0", new String[]{null}` → `Dato nulo`

```java
public String procesar(int indice, String texto, String[] palabras) {
    // Completar
}
```


## 05 — Comparar un número con un límite

Implementar `public String procesar(int indice, String texto, int[] numeros)` en la clase `Ejercicio05`.

**Operaciones en orden:**

1. Convertir el límite.
2. Obtener el valor del array.
3. Comparar y devolver el mensaje correspondiente.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Limite invalido` |
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "8", new int[]{10}` → `Supera limite`
- `0, "10", new int[]{10}` → `No supera limite`

```java
public String procesar(int indice, String texto, int[] numeros) {
    // Completar
}
```


## 06 — Convertir una cadena del array

Implementar `public String procesar(int indice, String texto, String[] datos)` en la clase `Ejercicio06`.

**Operaciones en orden:**

1. Obtener y convertir el elemento seleccionado.
2. Convertir el segundo texto.
3. Dividir los enteros.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |
| `NumberFormatException` | `Numero invalido` |
| `ArithmeticException` | `Division por cero` |

**Ejemplos (argumentos Java → String devuelto):**

- `1, "3", new String[]{"9","12"}` → `Resultado: 4`
- `0, "2", new String[]{null}` → `Numero invalido`

```java
public String procesar(int indice, String texto, String[] datos) {
    // Completar
}
```


## 07 — Extraer prefijo de una cadena

Implementar `public String procesar(int indice, String texto, String[] palabras)` en la clase `Ejercicio07`.

**Operaciones en orden:**

1. Convertir el texto a longitud del prefijo.
2. Seleccionar la palabra.
3. Extraer desde cero hasta la longitud exclusiva.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Longitud invalida` |
| `ArrayIndexOutOfBoundsException` | `Indice de array invalido` |
| `StringIndexOutOfBoundsException` | `Longitud fuera de rango` |
| `NullPointerException` | `Dato nulo` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "3", new String[]{"Java"}` → `Prefijo: Jav`
- `0, "-1", new String[]{"Java"}` → `Longitud fuera de rango`

```java
public String procesar(int indice, String texto, String[] palabras) {
    // Completar
}
```


## 08 — Multiplicar con validación de factor

Implementar `public String procesar(int indice, String texto, int[] numeros)` en la clase `Ejercicio08`.

**Operaciones en orden:**

1. Convertir el factor.
2. Rechazar factores menores o iguales a cero.
3. Leer el elemento y multiplicarlo.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Factor invalido` |
| `IllegalArgumentException` | `Factor no positivo` |
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "3", new int[]{5}` → `Resultado: 15`
- `0, "0", null` → `Factor no positivo`

```java
public String procesar(int indice, String texto, int[] numeros) {
    // Completar
}
```


## 09 — Calcular resto de división

Implementar `public String procesar(int indice, String texto, int[] numeros)` en la clase `Ejercicio09`.

**Operaciones en orden:**

1. Obtener el valor seleccionado.
2. Convertir el divisor.
3. Calcular el resto con el operador módulo.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |
| `NumberFormatException` | `Divisor invalido` |
| `ArithmeticException` | `Division por cero` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "3", new int[]{11}` → `Resto: 2`
- `0, "0", new int[]{11}` → `Division por cero`

```java
public String procesar(int indice, String texto, int[] numeros) {
    // Completar
}
```


## 10 — Buscar texto en una palabra

Implementar `public String procesar(int indice, String texto, String[] palabras)` en la clase `Ejercicio10`.

**Operaciones en orden:**

1. Leer la palabra seleccionada.
2. Comprobar si contiene el texto, distinguiendo mayúsculas.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Dato nulo` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "av", new String[]{"Java"}` → `Encontrado`
- `0, null, new String[]{"Java"}` → `Dato nulo`

```java
public String procesar(int indice, String texto, String[] palabras) {
    // Completar
}
```


## 11 — Dividir una celda de matriz

Implementar `public String procesar(int fila, String texto, int[][] matriz)` en la clase `Ejercicio11`.

**Operaciones en orden:**

1. Convertir el texto a columna.
2. Acceder a la celda.
3. Dividir 100 por el valor de la celda.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Columna invalida` |
| `ArrayIndexOutOfBoundsException` | `Posicion invalida` |
| `NullPointerException` | `Matriz o fila nula` |
| `ArithmeticException` | `Division por cero` |

**Ejemplos (argumentos Java → String devuelto):**

- `1, "0", new int[][]{{2},{5}}` → `Resultado: 20`
- `0, "0", new int[][]{null}` → `Matriz o fila nula`

```java
public String procesar(int fila, String texto, int[][] matriz) {
    // Completar
}
```


## 12 — Promedio entero de una fila

Implementar `public String procesar(int fila, String texto, int[][] matriz)` en la clase `Ejercicio12`.

**Operaciones en orden:**

1. Convertir el ajuste a entero.
2. Obtener la fila indicada.
3. Inicializar la suma.
4. Recorrer y sumar los elementos.
5. Calcular el promedio entero y agregar el ajuste.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Ajuste invalido` |
| `ArrayIndexOutOfBoundsException` | `Fila invalida` |
| `NullPointerException` | `Matriz o fila nula` |
| `ArithmeticException` | `Fila vacia` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "2", new int[][]{{4,8}}` → `Resultado: 8`
- `0, "2", new int[][]{{}}` → `Fila vacia`

```java
public String procesar(int fila, String texto, int[][] matriz) {
    // Completar
}
```


## 13 — Dividir un elemento de lista

Implementar `public String procesar(int indice, String texto, List<Integer> numeros)` en la clase `Ejercicio13`.

**Operaciones en orden:**

1. Convertir el divisor.
2. Obtener el elemento con get y convertir Integer a int.
3. Dividir como enteros.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Divisor invalido` |
| `IndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Lista o elemento nulo` |
| `ArithmeticException` | `Division por cero` |

**Ejemplos (argumentos Java → String devuelto):**

- `1, "2", List.of(8,12)` → `Resultado: 6`
- `0, "2", Arrays.asList((Integer)null)` → `Lista o elemento nulo`

```java
public String procesar(int indice, String texto, List<Integer> numeros) {
    // Completar
}
```


## 14 — Convertir y sumar cadenas de una lista

Implementar `public String procesar(int indice, String texto, List<String> datos)` en la clase `Ejercicio14`.

**Operaciones en orden:**

1. Leer la cadena indicada y convertirla.
2. Convertir el ajuste.
3. Devolver la suma.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `IndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Lista nula` |
| `NumberFormatException` | `Numero invalido` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "7", List.of("5")` → `Resultado: 12`
- `0, "7", Arrays.asList((String)null)` → `Numero invalido`

```java
public String procesar(int indice, String texto, List<String> datos) {
    // Completar
}
```


## 15 — Validar nota de un array

Implementar `public String procesar(int indice, String texto, int[] notas)` en la clase `Ejercicio15`.

**Operaciones en orden:**

1. Convertir el mínimo de aprobación.
2. Rechazar mínimos fuera de 0 a 100.
3. Leer la nota seleccionada.
4. Rechazar notas fuera de 0 a 100.
5. Comparar con el mínimo.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Minimo invalido` |
| `IllegalArgumentException` | `Fuera de rango` |
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |

**Ejemplos (argumentos Java → String devuelto):**

- `0, "60", new int[]{80}` → `Aprobado`
- `0, "60", new int[]{101}` → `Fuera de rango`

```java
public String procesar(int indice, String texto, int[] notas) {
    // Completar
}
```


## 16 — División con mensaje de cierre

Implementar `public String procesar(int indice, String texto, int[] numeros)` en la clase `Ejercicio16`.

**Operaciones en orden:**

1. Convertir el divisor.
2. Leer el elemento seleccionado.
3. Guardar el resultado de la división.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Texto invalido` |
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |
| `ArithmeticException` | `Division por cero` |

Usar `finally` para concatenar ` - Fin` al resultado, tanto en éxito como en error. Devolver el resultado después del bloque.

**Ejemplos (argumentos Java → String devuelto):**

- `0, "2", new int[]{8}` → `Resultado: 4 - Fin`
- `0, "0", new int[]{8}` → `Division por cero - Fin`

```java
public String procesar(int indice, String texto, int[] numeros) {
    // Completar
}
```


## 17 — Extraer carácter con cierre

Implementar `public String procesar(int indice, String texto, String[] palabras)` en la clase `Ejercicio17`.

**Operaciones en orden:**

1. Convertir el texto en posición interna.
2. Leer la palabra y extraer el carácter.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Texto invalido` |
| `ArrayIndexOutOfBoundsException` | `Indice de array invalido` |
| `StringIndexOutOfBoundsException` | `Indice de cadena invalido` |
| `NullPointerException` | `Dato nulo` |

Usar `finally` para concatenar ` - Proceso terminado` al resultado, tanto en éxito como en error. Devolver el resultado después del bloque.

**Ejemplos (argumentos Java → String devuelto):**

- `0, "1", new String[]{"Java"}` → `Caracter: a - Proceso terminado`
- `0, "9", new String[]{"Java"}` → `Indice de cadena invalido - Proceso terminado`

```java
public String procesar(int indice, String texto, String[] palabras) {
    // Completar
}
```


## 18 — Sumar intervalo de un array

Implementar `public String procesar(int inicio, String texto, int[] numeros)` en la clase `Ejercicio18`.

**Operaciones en orden:**

1. Convertir el extremo final, inclusive.
2. Rechazar intervalos invertidos.
3. Inicializar la suma.
4. Recorrer desde inicio hasta fin inclusive y acumular.
5. Guardar la suma.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Fin invalido` |
| `IllegalArgumentException` | `Intervalo invertido` |
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |

Usar `finally` para concatenar ` - Fin` al resultado, tanto en éxito como en error. Devolver el resultado después del bloque.

**Ejemplos (argumentos Java → String devuelto):**

- `1, "2", new int[]{3,4,5}` → `Resultado: 9 - Fin`
- `2, "1", new int[]{3,4,5}` → `Intervalo invertido - Fin`

```java
public String procesar(int inicio, String texto, int[] numeros) {
    // Completar
}
```


## 19 — Saldo y retiro con validaciones

Implementar `public String procesar(int indice, String texto, int[] saldos)` en la clase `Ejercicio19`.

**Operaciones en orden:**

1. Convertir el monto de retiro.
2. Leer el saldo seleccionado.
3. Rechazar montos no positivos o mayores al saldo.
4. Calcular el saldo restante sin modificar el array.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Monto invalido` |
| `ArrayIndexOutOfBoundsException` | `Indice invalido` |
| `NullPointerException` | `Array nulo` |
| `IllegalArgumentException` | `Retiro invalido` |

Usar `finally` para concatenar ` - Operacion finalizada` al resultado, tanto en éxito como en error. Devolver el resultado después del bloque.

**Ejemplos (argumentos Java → String devuelto):**

- `0, "30", new int[]{100}` → `Saldo: 70 - Operacion finalizada`
- `0, "101", new int[]{100}` → `Retiro invalido - Operacion finalizada`

```java
public String procesar(int indice, String texto, int[] saldos) {
    // Completar
}
```


## 20 — Procesar matriz con divisor y cierre

Implementar `public String procesar(int fila, String texto, int[][] matriz)` en la clase `Ejercicio20`.

**Operaciones en orden:**

1. Convertir texto a divisor entero.
2. Rechazar divisores negativos mediante throw.
3. Seleccionar la fila.
4. Inicializar la suma.
5. Dividir cada valor y acumular los cocientes enteros.
6. Guardar el resultado.

**Manejo de errores (mensajes exactos):**

| Excepción | Mensaje |
|---|---|
| `NumberFormatException` | `Texto invalido` |
| `IllegalArgumentException` | `Divisor negativo` |
| `ArrayIndexOutOfBoundsException` | `Fila invalida` |
| `NullPointerException` | `Matriz o fila nula` |
| `ArithmeticException` | `Division por cero` |

Usar `finally` para concatenar ` - Control finalizado` al resultado, tanto en éxito como en error. Devolver el resultado después del bloque.

**Ejemplos (argumentos Java → String devuelto):**

- `0, "2", new int[][]{{8,5}}` → `Resultado: 6 - Control finalizado`
- `0, "0", new int[][]{{8}}` → `Division por cero - Control finalizado`
- `0, "0", new int[][]{{}}` → `Resultado: 0 - Control finalizado`

```java
public String procesar(int fila, String texto, int[][] matriz) {
    // Completar
}
```
