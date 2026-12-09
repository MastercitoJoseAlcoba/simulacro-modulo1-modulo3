# Excepciones en Java - Repaso FEIP

## 1. Principales excepciones

| Excepción | Cuándo se produce | Ejemplo |
|---|---|---|
| ArithmeticException | División entera entre cero. | `10 / 0` |
| NumberFormatException | Conversión inválida de texto a número. | `Integer.parseInt("3.5")` |
| NullPointerException | Utilizar una referencia nula. | `texto.length()` cuando texto es null. |
| ArrayIndexOutOfBoundsException | Índice inexistente de un array. | `numeros[5]` en un array de 3 elementos. |
| StringIndexOutOfBoundsException | Índice inexistente de un String. | `"Java".charAt(4)` |
| IllegalArgumentException | Argumento inválido. | `throw new IllegalArgumentException()` |
| IndexOutOfBoundsException | Índice inválido de una colección. | `lista.get(10)` |
| EmptyStackException | Retirar o consultar una pila vacía. | `pila.pop()` |
| NoSuchElementException | Solicitar un elemento inexistente. | `cola.remove()` estando vacía. |
| Exception | Clase general que permite capturar sus excepciones derivadas. | `catch (Exception e)` |

---

## 2. ArithmeticException

Se produce cuando el divisor de una división entera es cero.

| Operación | ¿Excepción? | Resultado |
|---|---|---|
| `10 / 0` | Sí | ArithmeticException |
| `0 / 10` | No | 0 |
| `10 / 2` | No | 5 |
| `0 / 0` | Sí | ArithmeticException |
| `5 / 2` | No | 2 |
| `20 / (5 - 5)` | Sí | ArithmeticException |
| `(5 - 5) / 20` | No | 0 |

### Regla mental

El problema es dividir ENTRE cero, no dividir cero.

```java
int a = 10;
int b = 0;

int resultado = a / b; // ERROR
```

IMPORTANTE: esta regla corresponde a divisiones enteras.
Las divisiones con double o float entre cero pueden
producir Infinity o NaN sin lanzar ArithmeticException.

---

## 3. NumberFormatException

Se produce cuando intentamos convertir un texto a un
número y su formato no es válido para la conversión.

| Operación | ¿Excepción? |
|---|---|
| `Integer.parseInt("25")` | No |
| `Integer.parseInt("-25")` | No |
| `Integer.parseInt("0")` | No |
| `Integer.parseInt("25.0")` | Sí |
| `Integer.parseInt("3.5")` | Sí |
| `Integer.parseInt("Hola")` | Sí |
| `Integer.parseInt("")` | Sí |
| `Double.parseDouble("3.5")` | No |
| `Double.parseDouble("25")` | No |
| `Double.parseDouble("Hola")` | Sí |

### Regla mental

- Integer.parseInt() convierte textos que representan enteros.
- Double.parseDouble() admite decimales.
- Aunque 3.0 sea matemáticamente igual a 3,
  Integer.parseInt("3.0") genera una excepción.

---

## 4. NullPointerException

Se produce al intentar utilizar un objeto mediante
una referencia que vale null.

```java
String texto = null;           // Correcto
int longitud = texto.length(); // ERROR
```

| Operación | ¿Excepción? | Resultado |
|---|---|---|
| `String texto = null;` | No | Referencia nula |
| `"Java".length()` | No | 4 |
| `"".length()` | No | 0 |
| `" ".length()` | No | 1 |
| `texto.length()` siendo null | Sí | NullPointerException |

### Regla mental

Un String vacío NO es lo mismo que null.

```java
String texto = "";    // Existe, pero está vacío.
String texto = null;  // No referencia ningún objeto.
```

---

## 5. ArrayIndexOutOfBoundsException

Se produce cuando accedemos a un índice inexistente
de un array.

```java
int[] numeros = {10, 20, 30};
```

| Índice | Valor | ¿Excepción? |
|---|---|---|
| -1 | No existe | Sí |
| 0 | 10 | No |
| 1 | 20 | No |
| 2 | 30 | No |
| 3 | No existe | Sí |
| 5 | No existe | Sí |

### Regla mental

- Primer índice: 0.
- Último índice: array.length - 1.
- array.length no es un índice válido.
- Los índices negativos tampoco son válidos.

---

## 6. StringIndexOutOfBoundsException

Se produce, por ejemplo, al acceder a una posición
inexistente de un String mediante charAt().

```java
String palabra = "Java";
```

| Operación | Resultado | ¿Excepción? |
|---|---|---|
| `palabra.charAt(0)` | J | No |
| `palabra.charAt(1)` | a | No |
| `palabra.charAt(2)` | v | No |
| `palabra.charAt(3)` | a | No |
| `palabra.charAt(4)` | Error | Sí |
| `palabra.charAt(-1)` | Error | Sí |

### Regla mental

El último índice válido es palabra.length() - 1.

---

## 7. IllegalArgumentException

Se utiliza cuando un método recibe un argumento inválido.

```java
int edad = -5;

if (edad < 0) {
    throw new IllegalArgumentException("Edad invalida");
}
```

La instrucción throw permite lanzar explícitamente
una excepción.

---

## 8. Excepciones en pilas y colas

| Operación | Estructura vacía | Resultado |
|---|---|---|
| `pila.pop()` | Sí | EmptyStackException |
| `pila.peek()` | Sí | EmptyStackException |
| `cola.poll()` | Sí | null |
| `cola.peek()` | Sí | null |
| `cola.remove()` | Sí | NoSuchElementException |
| `cola.element()` | Sí | NoSuchElementException |
| `lista.get(0)` | Sí | IndexOutOfBoundsException |

### Recordatorio

- pop(): retira el tope de una Stack.
- poll(): retira el primero de una Queue.
- peek(): consulta sin eliminar.
- isEmpty(): comprueba si está vacía.
- size(): devuelve la cantidad de elementos.

---

## 9. Jerarquía de excepciones

```text
Throwable
├── Error
└── Exception
    └── RuntimeException
        ├── ArithmeticException
        ├── NullPointerException
        ├── IllegalArgumentException
        │   └── NumberFormatException
        ├── IndexOutOfBoundsException
        │   ├── ArrayIndexOutOfBoundsException
        │   └── StringIndexOutOfBoundsException
        ├── EmptyStackException
        └── NoSuchElementException
```

### Importante

- Exception puede capturar las excepciones derivadas.
- NumberFormatException hereda de IllegalArgumentException.
- ArrayIndexOutOfBoundsException hereda de
  IndexOutOfBoundsException.
- StringIndexOutOfBoundsException hereda de
  IndexOutOfBoundsException.
- Exception no captura los objetos de tipo Error.

---

## 10. Bloques try, catch y finally

| Bloque | Función |
|---|---|
| try | Contiene las instrucciones que pueden fallar. |
| catch | Captura una excepción compatible. |
| finally | Se ejecuta al abandonar el try o catch en el flujo normal de Java. |
| throw | Lanza explícitamente una excepción. |
| throws | Declara excepciones que puede propagar un método. |

### Estructura general

```java
try {

    // Instrucciones que pueden generar excepciones.

} catch (ArithmeticException e) {

    // Captura errores aritméticos.

} catch (Exception e) {

    // Captura otras excepciones compatibles.

} finally {

    // Se ejecuta con o sin excepción.

}

// Continúa el programa si termina normalmente.
```

---

## 11. Orden de ejecución

| Situación | try | Primer catch | Segundo catch | finally |
|---|---|---|---|---|
| Sin excepción | Completo | No | No | Sí |
| Excepción compatible con el primero | Interrumpido | Sí | No | Sí |
| Excepción compatible solo con el segundo | Interrumpido | No | Sí | Sí |

### Reglas fundamentales

1. Sin excepción, no se ejecuta ningún catch.
2. Java busca los catch de arriba hacia abajo.
3. Se ejecuta solamente el primer catch compatible.
4. Cuando ocurre una excepción, se abandona el resto del try.
5. No se vuelve al try después de ejecutar el catch.
6. El finally se ejecuta tanto con excepción como sin ella,
   salvo situaciones excepcionales como la terminación de la JVM.
7. Si la excepción fue capturada y los bloques terminan
   normalmente, continúa el programa.
8. Si no existe un catch compatible, se ejecuta el finally
   y la excepción se propaga.

---

## 12. Orden correcto de los catch

Los catch específicos deben colocarse antes de los generales.

### Correcto

```java
try {

    int numero = Integer.parseInt("Hola");

} catch (NumberFormatException e) {

    System.out.println("Conversion invalida");

} catch (Exception e) {

    System.out.println("Error general");
}
```

### Incorrecto

```java
try {

    int numero = Integer.parseInt("Hola");

} catch (Exception e) {

    System.out.println("Error general");

} catch (NumberFormatException e) {

    System.out.println("Conversion invalida");
}
```

El segundo ejemplo no compila porque Exception ya
captura NumberFormatException y deja inalcanzable
el segundo catch.

---

## 13. Ejemplo tipo examen - Sin excepción

```java
System.out.print("1");

try {
    System.out.print("2");

    int numero = Integer.parseInt("30");

    System.out.print("3");

    int resultado = numero / 2;

    System.out.print("4");

} catch (NumberFormatException e) {
    System.out.print("5");

} catch (ArithmeticException e) {
    System.out.print("6");

} finally {
    System.out.print("7");
}

System.out.print("8");
```

### Resultado

    123478

### Explicación

- La conversión es correcta.
- La división es correcta.
- Se ejecuta todo el try.
- Se saltean ambos catch.
- Se ejecuta finally.
- Continúa el programa.

---

## 14. Ejemplo tipo examen - Primer catch

```java
System.out.print("1");

try {
    System.out.print("2");

    int numero = Integer.parseInt("3.5");

    System.out.print("3");

    int resultado = numero / 2;

    System.out.print("4");

} catch (NumberFormatException e) {
    System.out.print("5");

} catch (ArithmeticException e) {
    System.out.print("6");

} finally {
    System.out.print("7");
}

System.out.print("8");
```

### Resultado

    12578

### Explicación

- Integer.parseInt("3.5") genera NumberFormatException.
- No imprime 3 ni 4.
- Ejecuta el primer catch.
- Saltea el segundo catch.
- Ejecuta finally.
- Continúa el programa.

---

## 15. Ejemplo tipo examen - Segundo catch

```java
System.out.print("1");

try {
    System.out.print("2");

    int numero = Integer.parseInt("30");

    System.out.print("3");

    int resultado = numero / 0;

    System.out.print("4");

} catch (NumberFormatException e) {
    System.out.print("5");

} catch (ArithmeticException e) {
    System.out.print("6");

} finally {
    System.out.print("7");
}

System.out.print("8");
```

### Resultado

    123678

### Explicación

- Integer.parseInt("30") es correcto.
- Imprime el número 3.
- La división entre cero genera ArithmeticException.
- No imprime el número 4.
- Saltea el primer catch.
- Ejecuta el segundo catch.
- Ejecuta finally.
- Continúa el programa.

---

## 16. Machete mental para FEIP

| Excepción | Palabra clave |
|---|---|
| ArithmeticException | División entre cero |
| NumberFormatException | Conversión inválida |
| NullPointerException | Referencia null |
| ArrayIndexOutOfBoundsException | Índice de array |
| StringIndexOutOfBoundsException | Índice de String |
| IllegalArgumentException | Argumento inválido |
| IndexOutOfBoundsException | Índice de colección |
| EmptyStackException | Pila vacía |
| NoSuchElementException | Elemento inexistente |
| Exception | Captura general |

---

## 17. Estrategia para resolver el examen

1. Leer el código línea por línea.
2. Identificar si realmente existe una excepción.
3. Identificar el tipo de excepción.
4. Marcar las impresiones anteriores al error.
5. Saltear las instrucciones restantes del try.
6. Buscar el primer catch compatible.
7. Saltear los demás catch.
8. Ejecutar el finally.
9. Revisar si el programa continúa fuera del bloque.
10. Comprobar el resultado antes de responder.

---

## REGLA DE ORO

SIN EXCEPCION:
TRY -> FINALLY -> CONTINUA

CON EXCEPCION CAPTURADA:
TRY -> ERROR -> CATCH COMPATIBLE -> FINALLY -> CONTINUA

CON EXCEPCION NO CAPTURADA:
TRY -> ERROR -> FINALLY -> PROPAGACION

Nunca ejecutar todos los catch por el simple hecho
de que estén escritos.

No memorizar los números ni las letras.
Entender el recorrido del programa.

# Vamos arriba FEIP 2026