# 50 ejercicios de arrays invertidos en Java

## Convenciones

- Estilo CodeRunner: cada clase contiene un método público de instancia `invertir`, sin `main`. En CodeRunner, pegar solo el método si la plataforma ya proporciona la clase.
- El array original no se modifica. Se devuelve un nuevo array, excepto si la entrada es `null` (se devuelve `null`). Una entrada vacía produce un nuevo array vacío.
- Los valores `int` y sus transformaciones se consideran representables en `int` (sin desbordamiento). La división entre enteros trunca hacia cero. Cero es par y múltiplo de cualquier entero no nulo.
- Los elementos de `String[]` no son `null`. Para vocales se consideran a, e, i, o, u sin tildes. `length()` mide unidades UTF-16; los ejemplos usan caracteres comunes.
- Salvo en los filtros explícitos, la longitud del resultado coincide con la de la entrada. Los índices comienzan en cero.
- En IntelliJ marcar `src` como Sources Root. Los paquetes coinciden con sus carpetas.

## Breve teórico

Invertir un array significa colocar el último elemento en la primera posición y continuar hasta colocar el primero en la última posición. No equivale necesariamente a invertir los caracteres de un String.

```java
int[] resultado = new int[numeros.length]; // Nuevo array independiente.
for (int i = 0; i < numeros.length; i++) { // Avanzar por el destino.
    int valor = numeros[numeros.length - 1 - i]; // Leer desde el final.
    if (valor % 2 == 0) { // Evaluar el valor, no el índice.
        valor = valor * 2; // Duplicar si es par.
    } else { // En otro caso es impar.
        valor = valor * 3; // Triplicar si es impar.
    } // Fin del if/else.
    resultado[i] = valor; // Guardar en el destino.
} // Fin del for.
return resultado; // Devolver después del recorrido completo.
```

Traza con `[2, 3, -4, 5]`:

| i | length - 1 - i | valor | Par | transformación | resultado parcial |
|---:|---:|---:|---|---:|---|
| 0 | 3 | 5 | no | 15 | [15, 0, 0, 0] |
| 1 | 2 | -4 | sí | -8 | [15, -8, 0, 0] |
| 2 | 1 | 3 | no | 9 | [15, -8, 9, 0] |
| 3 | 0 | 2 | sí | 4 | [15, -8, 9, 4] |

Para invertir y filtrar se cuentan primero los elementos válidos y se recorre después el original de atrás hacia adelante (`i--`), usando otro índice para el resultado. Para arrays de cadenas se usa `String valor`, `valor.length()` para la cadena y `datos.length` para el array. `contains()` recibe un String; `charAt()` devuelve un char.

Complejidad: O(n) en transformaciones numéricas y filtros de dos pasadas; cuando se procesan caracteres también cuenta la longitud de las cadenas. Espacio del nuevo array: O(n) como máximo.



## Bloque 1 — Inversión con pares e impares

### 01 — DuplicarParesTriplicarImpares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Duplicar los pares y triplicar los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[21, 8, 3, 0, -4, -9]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio01_DuplicarParesTriplicarImpares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor * 2;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor * 3;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 02 — TriplicarParesDuplicarImpares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Triplicar los pares y duplicar los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[14, 12, 2, 0, -6, -6]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio02_TriplicarParesDuplicarImpares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor * 3;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor * 2;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 03 — ParesMasDiezImparesMenosCinco

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Sumar 10 a los pares y restar 5 a los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[2, 14, -4, 10, 8, -8]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio03_ParesMasDiezImparesMenosCinco {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor + 10;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor - 5;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 04 — MitadParesImparesIntactos

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Dividir los pares entre 2 y conservar los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[7, 2, 1, 0, -1, -3]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio04_MitadParesImparesIntactos {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor / 2;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 05 — ParesIntactosDobleImpares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Conservar los pares y duplicar los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[14, 4, 2, 0, -2, -6]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio05_ParesIntactosDobleImpares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor * 2;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 06 — CuadradoParesCuboImpares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Elevar los pares al cuadrado y los impares al cubo. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[343, 16, 1, 0, 4, -27]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio06_CuadradoParesCuboImpares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor * valor;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor * valor * valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 07 — ParesCeroImparesOriginales

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Reemplazar los pares por 0 y conservar los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[7, 0, 1, 0, 0, -3]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio07_ParesCeroImparesOriginales {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = 0;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 08 — ParesOriginalesImparesMenosUno

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Conservar los pares y reemplazar los impares por -1. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[-1, 4, -1, 0, -2, -1]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio08_ParesOriginalesImparesMenosUno {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = -1;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 09 — MarcarParidad

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Reemplazar los pares por 1 y los impares por 0. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[0, 1, 0, 1, 1, 0]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio09_MarcarParidad {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = 1;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = 0;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 10 — NegarPares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Cambiar el signo de los pares y conservar los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[7, -4, 1, 0, 2, -3]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio10_NegarPares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = -valor;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 11 — NegarImpares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Conservar los pares y cambiar el signo de los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[-7, 4, -1, 0, -2, 3]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio11_NegarImpares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = -valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 12 — ConvertirEnImpares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Sumar 1 a los pares y conservar los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[7, 5, 1, 1, -1, -3]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio12_ConvertirEnImpares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor + 1;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 13 — ConvertirEnPares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Conservar los pares y sumar 1 a los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[8, 4, 2, 0, -2, -2]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio13_ConvertirEnPares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor + 1;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 14 — ParesCuadrupleImparesAbsoluto

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Multiplicar los pares por 4 y obtener el valor absoluto de los impares. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[7, 16, 1, 0, -8, 3]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio14_ParesCuadrupleImparesAbsoluto {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor * 4;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = Math.abs(valor);
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 15 — ParesMitadImparesCuadrado

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden del array. Dividir los pares entre 2 y elevar los impares al cuadrado. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[49, 2, 1, 0, -1, 9]`

```java
// Paquete que agrupa ejercicios de parimpar.
package feip.arrays.invertidos.parimpar;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio15_ParesMitadImparesCuadrado {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El resto de dividir entre 2 es cero si el valor es par (también el 0 y los pares negativos).
            if (valor % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor / 2;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor * valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```


## Bloque 2 — Otras condiciones numéricas

### 16 — InvertirSinTransformar

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir el orden sin cambiar los valores. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[15, 12, 10, 4, 0, -3, -8]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio16_InvertirSinTransformar {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Copiar el valor sin transformarlo.
            resultado[i] = valor;

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 17 — MayoresDiezMitad

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; dividir entre 2 (división entera) los mayores de 10 y triplicar los demás. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[7, 6, 30, 12, 0, -9, -24]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio17_MayoresDiezMitad {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la regla numérica indicada en la letra.
            if (valor > 10) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor / 2;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor * 3;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 18 — NegativosAbsolutos

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; convertir negativos en positivos y conservar los demás. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[15, 12, 10, 4, 0, 3, 8]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio18_NegativosAbsolutos {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la regla numérica indicada en la letra.
            if (valor < 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = -valor;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 19 — PositivosDoble

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; duplicar los positivos y conservar los demás. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[30, 24, 20, 8, 0, -3, -8]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio19_PositivosDoble {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la regla numérica indicada en la letra.
            if (valor > 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor * 2;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 20 — MultiplosCuatro

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; duplicar múltiplos de 4 y conservar los demás. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[15, 24, 10, 8, 0, -3, -16]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio20_MultiplosCuatro {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la regla numérica indicada en la letra.
            if (valor % 4 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor * 2;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 21 — MultiplosTres

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; sumar 3 a múltiplos de 3 y restar 1 a los demás. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[18, 15, 9, 3, 3, 0, -9]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio21_MultiplosTres {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la regla numérica indicada en la letra.
            if (valor % 3 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor + 3;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor - 1;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 22 — LimitarMaximo

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; reemplazar valores mayores de 10 por 10. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[10, 10, 10, 4, 0, -3, -8]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio22_LimitarMaximo {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la regla numérica indicada en la letra.
            if (valor > 10) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = 10;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 23 — LimitarMinimo

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; reemplazar valores menores de 0 por 0. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[15, 12, 10, 4, 0, 0, 0]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio23_LimitarMinimo {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la regla numérica indicada en la letra.
            if (valor < 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = 0;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 24 — ReemplazarCeros

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; reemplazar los ceros por 100. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[15, 12, 10, 4, 100, -3, -8]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio24_ReemplazarCeros {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la regla numérica indicada en la letra.
            if (valor == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = 100;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 25 — DentroRango

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; marcar con 1 los valores entre 0 y 10 inclusive y con 0 los demás. Aplicar las convenciones generales.

**Entrada:** `[-8, -3, 0, 4, 10, 12, 15]`

**Salida esperada:** `[0, 0, 1, 1, 1, 0, 0]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio25_DentroRango {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la regla numérica indicada en la letra.
            if (valor >= 0 && valor <= 10) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = 1;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = 0;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```


## Bloque 3 — Temperaturas, índices y filtros

### 26 — CelsiusAFahrenheit

**Letra:** Implementar `public double[] invertir(double[] datos)`. Invertir temperaturas Celsius y convertirlas a Fahrenheit con precisión decimal. Aplicar las convenciones generales.

**Entrada:** `[-40.0, 0.0, 10.0, 25.0]`

**Salida esperada:** `[77.0, 50.0, 32.0, -40.0]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio26_CelsiusAFahrenheit {

    // Recibe un array de double y devuelve un nuevo array de double.
    public double[] invertir(double[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        double[] resultado = new double[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            double valor = datos[datos.length - 1 - i];

            // Aplicar F = C × 9/5 + 32 con división decimal.
            resultado[i] = valor * 9.0 / 5.0 + 32;

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 27 — FahrenheitACelsius

**Letra:** Implementar `public double[] invertir(double[] datos)`. Invertir temperaturas Fahrenheit y convertirlas a Celsius. Aplicar las convenciones generales.

**Entrada:** `[-40.0, 32.0, 50.0, 77.0]`

**Salida esperada:** `[25.0, 10.0, 0.0, -40.0]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio27_FahrenheitACelsius {

    // Recibe un array de double y devuelve un nuevo array de double.
    public double[] invertir(double[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        double[] resultado = new double[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            double valor = datos[datos.length - 1 - i];

            // Restar 32 y multiplicar por 5/9 usando decimales.
            resultado[i] = (valor - 32) * 5.0 / 9.0;

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 28 — TemperaturasBajoCero

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir temperaturas Celsius; sumar 5 a las negativas y restar 2 a las demás. Aplicar las convenciones generales.

**Entrada:** `[-10, 0, 15, 20]`

**Salida esperada:** `[18, 13, -2, -5]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio28_TemperaturasBajoCero {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Comprobar si la temperatura es negativa.
            if (valor < 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor + 5;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor - 2;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 29 — IndiceDestinoPar

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; duplicar el valor si su índice de destino es par, conservarlo en otro caso. Aplicar las convenciones generales.

**Entrada:** `[1, 2, 3, 4, 5]`

**Salida esperada:** `[10, 4, 6, 2, 2]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio29_IndiceDestinoPar {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Evaluar la paridad del índice de destino, no del valor.
            if (i % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor * 2;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 30 — IndiceOrigenPar

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; triplicar el valor si su índice de origen es par y conservarlo en otro caso. Aplicar las convenciones generales.

**Entrada:** `[1, 2, 3, 4]`

**Salida esperada:** `[4, 9, 2, 3]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio30_IndiceOrigenPar {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Calcular el índice original y comprobar su paridad.
            if ((datos.length - 1 - i) % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor * 3;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 31 — SumarIndiceDestino

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir y sumar a cada valor su índice de destino. Aplicar las convenciones generales.

**Entrada:** `[10, 20, 30, 40]`

**Salida esperada:** `[40, 31, 22, 13]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio31_SumarIndiceDestino {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Sumar la posición de destino al valor leído.
            resultado[i] = valor + i;

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 32 — ExtremosDuplicados

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir y duplicar únicamente el primer y el último valor del resultado (una sola vez si hay uno). Aplicar las convenciones generales.

**Entrada:** `[1, 2, 3, 4]`

**Salida esperada:** `[8, 3, 2, 2]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio32_ExtremosDuplicados {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // Comprobar si la posición de destino es un extremo.
            if (i == 0 || i == datos.length - 1) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor * 2;
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 33 — DiferenciaConAnterior

**Letra:** Implementar `public int[] invertir(int[] datos)`. Invertir; conservar el primer valor invertido; cada posición siguiente es el valor invertido actual menos el valor invertido anterior original. Aplicar las convenciones generales.

**Entrada:** `[2, 5, 9, 12]`

**Salida esperada:** `[12, -3, -4, -3]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio33_DiferenciaConAnterior {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        int[] resultado = new int[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            int valor = datos[datos.length - 1 - i];

            // El primer valor no tiene un anterior en el orden invertido.
            if (i == 0) {
                // Copiar el primer valor.
                resultado[i] = valor;
            } else {
                // Leer el anterior desde el array original, no desde resultado.
                int anterior = datos[datos.length - i];
                // Guardar la diferencia.
                resultado[i] = valor - anterior;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 34 — InvertirSoloPares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Devolver únicamente los pares en orden inverso. El resultado puede tener menor longitud. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[4, 0, -2]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio34_InvertirSoloPares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Contar los elementos que cumplen la condición.
        int cantidad = 0;

        // Primera pasada: calcular el tamaño exacto del resultado.
        for (int valor : datos) {
            // Comprobar si el número es par.
            if (valor % 2 == 0) {
                // Incrementar la cantidad de elementos aceptados.
                cantidad++;
            } // Fin del if.
        } // Fin del primer for.

        // Crear un array con espacio solo para los elementos aceptados.
        int[] resultado = new int[cantidad];

        // Guardar el próximo índice libre del resultado.
        int posicion = 0;

        // Segunda pasada: recorrer desde el último índice hasta cero.
        for (int i = datos.length - 1; i >= 0; i--) {
            // Obtener el valor actual desde el array original.
            int valor = datos[i];
            // Aplicar exactamente el mismo filtro de la primera pasada.
            if (valor % 2 == 0) {
                // Guardar el valor aceptado en el orden invertido.
                resultado[posicion] = valor;
                // Avanzar al siguiente índice libre.
                posicion++;
            } // Fin del if.
        } // Fin del segundo for.

        // Devolver el array filtrado en orden inverso.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 35 — InvertirSoloImpares

**Letra:** Implementar `public int[] invertir(int[] datos)`. Devolver únicamente los impares en orden inverso. El resultado puede tener menor longitud. Aplicar las convenciones generales.

**Entrada:** `[-3, -2, 0, 1, 4, 7]`

**Salida esperada:** `[7, 1, -3]`

```java
// Paquete que agrupa ejercicios de numericos.
package feip.arrays.invertidos.numericos;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio35_InvertirSoloImpares {

    // Recibe un array de int y devuelve un nuevo array de int.
    public int[] invertir(int[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Contar los elementos que cumplen la condición.
        int cantidad = 0;

        // Primera pasada: calcular el tamaño exacto del resultado.
        for (int valor : datos) {
            // Comprobar si el número es impar.
            if (valor % 2 != 0) {
                // Incrementar la cantidad de elementos aceptados.
                cantidad++;
            } // Fin del if.
        } // Fin del primer for.

        // Crear un array con espacio solo para los elementos aceptados.
        int[] resultado = new int[cantidad];

        // Guardar el próximo índice libre del resultado.
        int posicion = 0;

        // Segunda pasada: recorrer desde el último índice hasta cero.
        for (int i = datos.length - 1; i >= 0; i--) {
            // Obtener el valor actual desde el array original.
            int valor = datos[i];
            // Aplicar exactamente el mismo filtro de la primera pasada.
            if (valor % 2 != 0) {
                // Guardar el valor aceptado en el orden invertido.
                resultado[posicion] = valor;
                // Avanzar al siguiente índice libre.
                posicion++;
            } // Fin del if.
        } // Fin del segundo for.

        // Devolver el array filtrado en orden inverso.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```


## Bloque 4 — Arrays de String

### 36 — InvertirOrdenCadenas

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir el orden de las palabras sin cambiar su contenido. Aplicar las convenciones generales.

**Entrada:** `["Java", "Sol", "Casa"]`

**Salida esperada:** `["Casa", "Sol", "Java"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio36_InvertirOrdenCadenas {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // Copiar la cadena completa sin modificar sus caracteres.
            resultado[i] = valor;

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 37 — InvertirMayusculas

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir el orden y convertir cada cadena a mayúsculas. Aplicar las convenciones generales.

**Entrada:** `["Java", "Sol", "Casa"]`

**Salida esperada:** `["CASA", "SOL", "JAVA"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio37_InvertirMayusculas {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // Convertir a mayúsculas con una configuración regional fija.
            resultado[i] = valor.toUpperCase(java.util.Locale.ROOT);

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 38 — InvertirMinusculas

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir el orden y convertir cada cadena a minúsculas. Aplicar las convenciones generales.

**Entrada:** `["JAVA", "Sol", "CASA"]`

**Salida esperada:** `["casa", "sol", "java"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio38_InvertirMinusculas {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // Convertir a minúsculas con una configuración regional fija.
            resultado[i] = valor.toLowerCase(java.util.Locale.ROOT);

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 39 — InvertirOrdenYCaracteres

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir el orden de las palabras e invertir los caracteres de cada una. Aplicar las convenciones generales.

**Entrada:** `["Java", "Sol", "Casa"]`

**Salida esperada:** `["asaC", "loS", "avaJ"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio39_InvertirOrdenYCaracteres {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // Crear un StringBuilder para poder invertir los caracteres.
            StringBuilder texto = new StringBuilder(valor);
            // reverse() invierte el contenido; toString() devuelve un String.
            resultado[i] = texto.reverse().toString();

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 40 — LongitudParMayusculas

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir el orden; convertir a mayúsculas las cadenas de longitud par y a minúsculas las impares. Aplicar las convenciones generales.

**Entrada:** `["Java", "SOL", "Casa", ""]`

**Salida esperada:** `["", "CASA", "sol", "JAVA"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio40_LongitudParMayusculas {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // Evaluar la paridad de la longitud de la cadena.
            if (valor.length() % 2 == 0) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor.toUpperCase(java.util.Locale.ROOT);
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor.toLowerCase(java.util.Locale.ROOT);
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 41 — ContieneAMayusculas

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir; convertir a mayúsculas las cadenas que contienen a o A; conservar las demás. Aplicar las convenciones generales.

**Entrada:** `["Avion", "Sol", "casa"]`

**Salida esperada:** `["CASA", "Sol", "AVION"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio41_ContieneAMayusculas {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // Normalizar la cadena antes de comprobar si contiene a.
            if (valor.toLowerCase(java.util.Locale.ROOT).contains("a")) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor.toUpperCase(java.util.Locale.ROOT);
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 42 — PrefijoYLongitud

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir y anteponer a cada palabra su longitud y dos puntos. Aplicar las convenciones generales.

**Entrada:** `["Java", "Sol", ""]`

**Salida esperada:** `["0:", "3:Sol", "4:Java"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio42_PrefijoYLongitud {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // Concatenar la longitud, el separador y la cadena original.
            resultado[i] = valor.length() + ":" + valor;

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 43 — ReemplazarVacias

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir y reemplazar las cadenas vacías por "SIN DATO". Aplicar las convenciones generales.

**Entrada:** `["Java", "", "Sol"]`

**Salida esperada:** `["Sol", "SIN DATO", "Java"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio43_ReemplazarVacias {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // isEmpty() comprueba si la longitud es cero.
            if (valor.isEmpty()) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = "SIN DATO";
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 44 — RecortarEspacios

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir y quitar los espacios en blanco de los extremos de cada cadena usando trim(). Aplicar las convenciones generales.

**Entrada:** `[" Java ", " Sol", "Casa "]`

**Salida esperada:** `["Casa", "Sol", "Java"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio44_RecortarEspacios {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // trim() elimina caracteres de los extremos con código <= U+0020.
            resultado[i] = valor.trim();

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 45 — PrimerosTresCaracteres

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir y conservar como máximo los primeros tres caracteres de cada palabra. Aplicar las convenciones generales.

**Entrada:** `["Java", "Sol", "A", ""]`

**Salida esperada:** `["", "A", "Sol", "Jav"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio45_PrimerosTresCaracteres {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Crear un array nuevo con la misma cantidad de elementos.
        String[] resultado = new String[datos.length];

        // Recorrer las posiciones de destino desde 0 hasta length - 1.
        for (int i = 0; i < datos.length; i++) {
            // Leer el elemento de origen desde el extremo opuesto.
            String valor = datos[datos.length - 1 - i];

            // Verificar la longitud antes de usar substring para evitar índices inválidos.
            if (valor.length() > 3) {
                // Guardar la transformación correspondiente a la condición verdadera.
                resultado[i] = valor.substring(0, 3);
            } else {
                // Guardar la transformación correspondiente a la condición falsa.
                resultado[i] = valor;
            } // Fin del if/else.

        } // Fin del for.

        // Devolver el nuevo array una vez terminado el recorrido.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```


## Bloque 5 — Filtrado de String en orden inverso

### 46 — FiltrarLongitudMayor

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir el orden y conservar solo cadenas de más de 4 caracteres. Aplicar las convenciones generales.

**Entrada:** `["Java", "Sistema", "Sol", "Perro"]`

**Salida esperada:** `["Perro", "Sistema"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio46_FiltrarLongitudMayor {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Contar los elementos que cumplen la condición.
        int cantidad = 0;

        // Primera pasada: calcular el tamaño exacto del resultado.
        for (String valor : datos) {
            // Comprobar si tiene más de cuatro caracteres.
            if (valor.length() > 4) {
                // Incrementar la cantidad de elementos aceptados.
                cantidad++;
            } // Fin del if.
        } // Fin del primer for.

        // Crear un array con espacio solo para los elementos aceptados.
        String[] resultado = new String[cantidad];

        // Guardar el próximo índice libre del resultado.
        int posicion = 0;

        // Segunda pasada: recorrer desde el último índice hasta cero.
        for (int i = datos.length - 1; i >= 0; i--) {
            // Obtener el valor actual desde el array original.
            String valor = datos[i];
            // Aplicar exactamente el mismo filtro de la primera pasada.
            if (valor.length() > 4) {
                // Guardar el valor aceptado en el orden invertido.
                resultado[posicion] = valor;
                // Avanzar al siguiente índice libre.
                posicion++;
            } // Fin del if.
        } // Fin del segundo for.

        // Devolver el array filtrado en orden inverso.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 47 — FiltrarContieneA

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir y conservar cadenas que contienen a o A, manteniendo su contenido original. Aplicar las convenciones generales.

**Entrada:** `["JAVA", "Sol", "Casa", "Perro"]`

**Salida esperada:** `["Casa", "JAVA"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio47_FiltrarContieneA {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Contar los elementos que cumplen la condición.
        int cantidad = 0;

        // Primera pasada: calcular el tamaño exacto del resultado.
        for (String valor : datos) {
            // Convertir a minúsculas solo para comprobar el contenido.
            if (valor.toLowerCase(java.util.Locale.ROOT).contains("a")) {
                // Incrementar la cantidad de elementos aceptados.
                cantidad++;
            } // Fin del if.
        } // Fin del primer for.

        // Crear un array con espacio solo para los elementos aceptados.
        String[] resultado = new String[cantidad];

        // Guardar el próximo índice libre del resultado.
        int posicion = 0;

        // Segunda pasada: recorrer desde el último índice hasta cero.
        for (int i = datos.length - 1; i >= 0; i--) {
            // Obtener el valor actual desde el array original.
            String valor = datos[i];
            // Aplicar exactamente el mismo filtro de la primera pasada.
            if (valor.toLowerCase(java.util.Locale.ROOT).contains("a")) {
                // Guardar el valor aceptado en el orden invertido.
                resultado[posicion] = valor;
                // Avanzar al siguiente índice libre.
                posicion++;
            } // Fin del if.
        } // Fin del segundo for.

        // Devolver el array filtrado en orden inverso.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 48 — FiltrarInicioVocal

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir y conservar cadenas que empiezan por una vocal a, e, i, o, u, sin distinguir mayúsculas. Aplicar las convenciones generales.

**Entrada:** `["Avion", "", "Sol", "uva", "Oso"]`

**Salida esperada:** `["Oso", "uva", "Avion"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio48_FiltrarInicioVocal {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Contar los elementos que cumplen la condición.
        int cantidad = 0;

        // Primera pasada: calcular el tamaño exacto del resultado.
        for (String valor : datos) {
            // Evitar charAt(0) en cadenas vacías y comprobar la primera letra.
            if (!valor.isEmpty() && "aeiou".indexOf(Character.toLowerCase(valor.charAt(0))) >= 0) {
                // Incrementar la cantidad de elementos aceptados.
                cantidad++;
            } // Fin del if.
        } // Fin del primer for.

        // Crear un array con espacio solo para los elementos aceptados.
        String[] resultado = new String[cantidad];

        // Guardar el próximo índice libre del resultado.
        int posicion = 0;

        // Segunda pasada: recorrer desde el último índice hasta cero.
        for (int i = datos.length - 1; i >= 0; i--) {
            // Obtener el valor actual desde el array original.
            String valor = datos[i];
            // Aplicar exactamente el mismo filtro de la primera pasada.
            if (!valor.isEmpty() && "aeiou".indexOf(Character.toLowerCase(valor.charAt(0))) >= 0) {
                // Guardar el valor aceptado en el orden invertido.
                resultado[posicion] = valor;
                // Avanzar al siguiente índice libre.
                posicion++;
            } // Fin del if.
        } // Fin del segundo for.

        // Devolver el array filtrado en orden inverso.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 49 — FiltrarNoVacias

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir y eliminar las cadenas vacías (no elimina cadenas formadas solo por espacios). Aplicar las convenciones generales.

**Entrada:** `["Java", "", " ", "Sol"]`

**Salida esperada:** `["Sol", " ", "Java"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio49_FiltrarNoVacias {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Contar los elementos que cumplen la condición.
        int cantidad = 0;

        // Primera pasada: calcular el tamaño exacto del resultado.
        for (String valor : datos) {
            // Negar isEmpty() para conservar las cadenas no vacías.
            if (!valor.isEmpty()) {
                // Incrementar la cantidad de elementos aceptados.
                cantidad++;
            } // Fin del if.
        } // Fin del primer for.

        // Crear un array con espacio solo para los elementos aceptados.
        String[] resultado = new String[cantidad];

        // Guardar el próximo índice libre del resultado.
        int posicion = 0;

        // Segunda pasada: recorrer desde el último índice hasta cero.
        for (int i = datos.length - 1; i >= 0; i--) {
            // Obtener el valor actual desde el array original.
            String valor = datos[i];
            // Aplicar exactamente el mismo filtro de la primera pasada.
            if (!valor.isEmpty()) {
                // Guardar el valor aceptado en el orden invertido.
                resultado[posicion] = valor;
                // Avanzar al siguiente índice libre.
                posicion++;
            } // Fin del if.
        } // Fin del segundo for.

        // Devolver el array filtrado en orden inverso.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```

### 50 — FiltrarYTransformar

**Letra:** Implementar `public String[] invertir(String[] datos)`. Invertir; conservar cadenas con longitud par mayor que cero y convertirlas a mayúsculas. Aplicar las convenciones generales.

**Entrada:** `["Java", "Sol", "", "Casa", "UTEC"]`

**Salida esperada:** `["UTEC", "CASA", "JAVA"]`

```java
// Paquete que agrupa ejercicios de cadenas.
package feip.arrays.invertidos.cadenas;

// Clase independiente para practicar en IntelliJ o CodeRunner.
public class Ejercicio50_FiltrarYTransformar {

    // Recibe un array de String y devuelve un nuevo array de String.
    public String[] invertir(String[] datos) {

        // Si no existe un array de entrada, devolvemos null.
        if (datos == null) {
            // Terminamos el método antes de acceder a length.
            return null;
        } // Fin de la validación.

        // Contar los elementos que cumplen la condición.
        int cantidad = 0;

        // Primera pasada: calcular el tamaño exacto del resultado.
        for (String valor : datos) {
            // Exigir longitud positiva y par al mismo tiempo.
            if (!valor.isEmpty() && valor.length() % 2 == 0) {
                // Incrementar la cantidad de elementos aceptados.
                cantidad++;
            } // Fin del if.
        } // Fin del primer for.

        // Crear un array con espacio solo para los elementos aceptados.
        String[] resultado = new String[cantidad];

        // Guardar el próximo índice libre del resultado.
        int posicion = 0;

        // Segunda pasada: recorrer desde el último índice hasta cero.
        for (int i = datos.length - 1; i >= 0; i--) {
            // Obtener el valor actual desde el array original.
            String valor = datos[i];
            // Aplicar exactamente el mismo filtro de la primera pasada.
            if (!valor.isEmpty() && valor.length() % 2 == 0) {
                // Guardar el valor aceptado en el orden invertido.
                resultado[posicion] = valor.toUpperCase(java.util.Locale.ROOT);
                // Avanzar al siguiente índice libre.
                posicion++;
            } // Fin del if.
        } // Fin del segundo for.

        // Devolver el array filtrado en orden inverso.
        return resultado;
    } // Fin del método.
} // Fin de la clase.
```


## Verificación

Se compilaron las 50 clases con javac y se comprobaron 150 casos (50 ejemplos, 50 entradas null y 50 arrays vacíos), además de que los ejemplos no modifican el original ni devuelven la misma referencia. No constituyen pruebas exhaustivas.
