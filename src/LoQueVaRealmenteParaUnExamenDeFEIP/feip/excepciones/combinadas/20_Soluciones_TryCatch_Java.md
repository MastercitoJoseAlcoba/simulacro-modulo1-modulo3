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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio01 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto a entero, sin recortar espacios.
            int divisor = Integer.parseInt(texto);

            // Leer el elemento en la posición indicada.
            int valor = numeros[indice];

            // Dividir como enteros y devolver el resultado.
            return "Resultado: " + (valor / divisor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Texto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio02 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Leer el valor del array.
            int valor = numeros[indice];

            // Convertir el texto a entero.
            int extra = Integer.parseInt(texto);

            // Devolver la suma.
            return "Resultado: " + (valor + extra);
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Texto invalido";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio03 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto a entero.
            int dividendo = Integer.parseInt(texto);

            // Obtener el divisor del array.
            int divisor = numeros[indice];

            // Calcular la división entera.
            return "Resultado: " + (dividendo / divisor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Texto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio04 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, String[] palabras) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto a un índice de carácter.
            int posicion = Integer.parseInt(texto);

            // Seleccionar una cadena.
            String palabra = palabras[indice];

            // Leer el carácter indicado.
            return "Caracter: " + palabra.charAt(posicion);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Texto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice de array invalido";
        } catch (StringIndexOutOfBoundsException e) {
            // La posición o rango de caracteres es inválido.
            return "Indice de cadena invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Dato nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio05 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el límite.
            int limite = Integer.parseInt(texto);

            // Obtener el valor del array.
            int valor = numeros[indice];

            // Comparar y devolver el mensaje correspondiente.
            return valor > limite ? "Supera limite" : "No supera limite";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Limite invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio06 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, String[] datos) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Obtener y convertir el elemento seleccionado.
            int valor = Integer.parseInt(datos[indice]);

            // Convertir el segundo texto.
            int divisor = Integer.parseInt(texto);

            // Dividir los enteros.
            return "Resultado: " + (valor / divisor);
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Numero invalido";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio07 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, String[] palabras) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto a longitud del prefijo.
            int longitud = Integer.parseInt(texto);

            // Seleccionar la palabra.
            String palabra = palabras[indice];

            // Extraer desde cero hasta la longitud exclusiva.
            return "Prefijo: " + palabra.substring(0, longitud);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Longitud invalida";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice de array invalido";
        } catch (StringIndexOutOfBoundsException e) {
            // La posición o rango de caracteres es inválido.
            return "Longitud fuera de rango";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Dato nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio08 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el factor.
            int factor = Integer.parseInt(texto);

            // Rechazar factores menores o iguales a cero.
            if (factor <= 0) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Factor no positivo");
            } // Fin del bloque

            // Leer el elemento y multiplicarlo.
            return "Resultado: " + (numeros[indice] * factor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Factor invalido";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            return "Factor no positivo";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio09 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Obtener el valor seleccionado.
            int valor = numeros[indice];

            // Convertir el divisor.
            int divisor = Integer.parseInt(texto);

            // Calcular el resto con el operador módulo.
            return "Resto: " + (valor % divisor);
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Divisor invalido";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.combinadas;

// Clase independiente del ejercicio.
public class Ejercicio10 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, String[] palabras) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Leer la palabra seleccionada.
            String palabra = palabras[indice];

            // Comprobar si contiene el texto, distinguiendo mayúsculas.
            return palabra.contains(texto) ? "Encontrado" : "No encontrado";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Dato nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio11 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int fila, String texto, int[][] matriz) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto a columna.
            int columna = Integer.parseInt(texto);

            // Acceder a la celda.
            int valor = matriz[fila][columna];

            // Dividir 100 por el valor de la celda.
            return "Resultado: " + (100 / valor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Columna invalida";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Posicion invalida";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Matriz o fila nula";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio12 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int fila, String texto, int[][] matriz) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el ajuste a entero.
            int ajuste = Integer.parseInt(texto);

            // Obtener la fila indicada.
            int[] valores = matriz[fila];

            // Inicializar la suma.
            int suma = 0;

            // Recorrer y sumar los elementos.
            for (int valor : valores) {
                // Acumular el valor de esta iteración.
                suma += valor;
            } // Fin del bloque

            // Calcular el promedio entero y agregar el ajuste.
            return "Resultado: " + (suma / valores.length + ajuste);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Ajuste invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Fila invalida";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Matriz o fila nula";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Fila vacia";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Importar la interfaz de listas.
import java.util.List;

// Clase independiente del ejercicio.
public class Ejercicio13 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, List<Integer> numeros) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el divisor.
            int divisor = Integer.parseInt(texto);

            // Obtener el elemento con get y convertir Integer a int.
            int valor = numeros.get(indice);

            // Dividir como enteros.
            return "Resultado: " + (valor / divisor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Divisor invalido";
        } catch (IndexOutOfBoundsException e) {
            // El índice de la lista está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Lista o elemento nulo";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            return "Division por cero";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Importar la interfaz de listas.
import java.util.List;

// Clase independiente del ejercicio.
public class Ejercicio14 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, List<String> datos) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Leer la cadena indicada y convertirla.
            int valor = Integer.parseInt(datos.get(indice));

            // Convertir el ajuste.
            int ajuste = Integer.parseInt(texto);

            // Devolver la suma.
            return "Resultado: " + (valor + ajuste);
        } catch (IndexOutOfBoundsException e) {
            // El índice de la lista está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Lista nula";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Numero invalido";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio15 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] notas) {
        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el mínimo de aprobación.
            int minimo = Integer.parseInt(texto);

            // Rechazar mínimos fuera de 0 a 100.
            if (minimo < 0 || minimo > 100) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Fuera de rango");
            } // Fin del bloque

            // Leer la nota seleccionada.
            int nota = notas[indice];

            // Rechazar notas fuera de 0 a 100.
            if (nota < 0 || nota > 100) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Fuera de rango");
            } // Fin del bloque

            // Comparar con el mínimo.
            return nota >= minimo ? "Aprobado" : "No aprobado";
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            return "Minimo invalido";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            return "Fuera de rango";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            return "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            return "Array nulo";
        } // Fin de try/catch
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio16 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] numeros) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el divisor.
            int divisor = Integer.parseInt(texto);

            // Leer el elemento seleccionado.
            int valor = numeros[indice];

            // Guardar el resultado de la división.
            resultado = "Resultado: " + (valor / divisor);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Texto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Array nulo";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            resultado = "Division por cero";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Fin";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio17 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, String[] palabras) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el texto en posición interna.
            int posicion = Integer.parseInt(texto);

            // Leer la palabra y extraer el carácter.
            resultado = "Caracter: " + palabras[indice].charAt(posicion);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Texto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Indice de array invalido";
        } catch (StringIndexOutOfBoundsException e) {
            // La posición o rango de caracteres es inválido.
            resultado = "Indice de cadena invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Dato nulo";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Proceso terminado";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio18 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int inicio, String texto, int[] numeros) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el extremo final, inclusive.
            int fin = Integer.parseInt(texto);

            // Rechazar intervalos invertidos.
            if (fin < inicio) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Intervalo invertido");
            } // Fin del bloque

            // Inicializar la suma.
            int suma = 0;

            // Recorrer desde inicio hasta fin inclusive y acumular.
            for (int i = inicio; i <= fin; i++) {
                // Acumular el valor de esta iteración.
                suma += numeros[i];
            } // Fin del bloque

            // Guardar la suma.
            resultado = "Resultado: " + suma;
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Fin invalido";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            resultado = "Intervalo invertido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Array nulo";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Fin";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio19 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int indice, String texto, int[] saldos) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir el monto de retiro.
            int retiro = Integer.parseInt(texto);

            // Leer el saldo seleccionado.
            int saldo = saldos[indice];

            // Rechazar montos no positivos o mayores al saldo.
            if (retiro <= 0 || retiro > saldo) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Retiro invalido");
            } // Fin del bloque

            // Calcular el saldo restante sin modificar el array.
            resultado = "Saldo: " + (saldo - retiro);
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Monto invalido";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Indice invalido";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Array nulo";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            resultado = "Retiro invalido";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Operacion finalizada";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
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
package feip.excepciones.examen;

// Clase independiente del ejercicio.
public class Ejercicio20 {
    // Método público: recibe los datos y devuelve un mensaje.
    public String procesar(int fila, String texto, int[][] matriz) {
        // Guardar el mensaje para poder añadir el cierre en finally.
        String resultado = "";

        // Ejecutar las operaciones que podrían lanzar excepciones.
        try {
            // Convertir texto a divisor entero.
            int divisor = Integer.parseInt(texto);

            // Rechazar divisores negativos mediante throw.
            if (divisor < 0) {
                // Lanzar explícitamente la excepción de validación.
                throw new IllegalArgumentException("Divisor negativo");
            } // Fin del bloque

            // Seleccionar la fila.
            int[] valores = matriz[fila];

            // Inicializar la suma.
            int suma = 0;

            // Dividir cada valor y acumular los cocientes enteros.
            for (int valor : valores) {
                // Acumular el valor de esta iteración.
                suma += valor / divisor;
            } // Fin del bloque

            // Guardar el resultado.
            resultado = "Resultado: " + suma;
        } catch (NumberFormatException e) {
            // El texto no representa un int válido (incluido null).
            resultado = "Texto invalido";
        } catch (IllegalArgumentException e) {
            // Se incumplió una validación explícita.
            resultado = "Divisor negativo";
        } catch (ArrayIndexOutOfBoundsException e) {
            // El índice del array o matriz está fuera de rango.
            resultado = "Fila invalida";
        } catch (NullPointerException e) {
            // Se intentó usar una referencia nula.
            resultado = "Matriz o fila nula";
        } catch (ArithmeticException e) {
            // Se produjo una división o módulo entero por cero.
            resultado = "Division por cero";
        } finally {
            // Añadir el mensaje de cierre tanto si hubo error como si no.
            resultado += " - Control finalizado";
        } // Fin de try/catch/finally
        // Devolver después de ejecutar finally.
        return resultado;
    } // Fin del método
} // Fin de la clase
```
