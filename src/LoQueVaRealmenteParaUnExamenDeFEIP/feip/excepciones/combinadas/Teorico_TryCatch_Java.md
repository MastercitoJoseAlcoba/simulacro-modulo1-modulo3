# Teórico breve — try, catch, throw y finally en Java

`try` contiene instrucciones que pueden fallar. Si se lanza una excepción, se interrumpe el bloque y se busca el primer `catch` compatible. `throw` permite lanzar una excepción de manera explícita. `finally` se ejecuta normalmente tanto si hay una excepción como si no, incluso antes de salir mediante return; no se garantiza ante una terminación abrupta de la JVM.

## Excepciones frecuentes

| Instrucción | Excepción posible |
|---|---|
| `Integer.parseInt(texto)` | `NumberFormatException` (también con null) |
| `numeros[indice]` | `ArrayIndexOutOfBoundsException` |
| `lista.get(indice)` | `IndexOutOfBoundsException` |
| `texto.charAt(i)` o `substring(...)` fuera de rango | `IndexOutOfBoundsException` (habitualmente `StringIndexOutOfBoundsException` para String) |
| Acceso a referencia null | `NullPointerException` |
| División o módulo entero por cero | `ArithmeticException` |
| `throw new IllegalArgumentException(...)` | `IllegalArgumentException` |

`NumberFormatException` hereda de `IllegalArgumentException`. Los catch específicos van antes de los generales. No colocar `catch (Exception e)` antes de otros catch más específicos. Las excepciones no se producen por el tipo del parámetro en sí, sino por la operación realizada.

## Ejemplo detallado (parámetros combinados)

**Letra:** recibir un índice, un divisor en texto y un array de enteros. Convertir el divisor, obtener el elemento, dividir y devolver un mensaje. Capturar las cuatro excepciones posibles. Añadir ` - Fin` mediante finally.

```java
public String procesar(int indice, String texto, int[] numeros) {
    // Inicializar un mensaje que se completará al final.
    String resultado = "";

    // Ejecutar las operaciones susceptibles de fallar.
    try {
        // Convertir texto a entero.
        int divisor = Integer.parseInt(texto);

        // Obtener el elemento del array.
        int valor = numeros[indice];

        // Dividir enteros y guardar el mensaje.
        resultado = "Resultado: " + (valor / divisor);

    } catch (NumberFormatException e) {
        // La conversión falló.
        resultado = "Texto invalido";
    } catch (ArrayIndexOutOfBoundsException e) {
        // El índice no existe en el array.
        resultado = "Indice invalido";
    } catch (NullPointerException e) {
        // El array es null.
        resultado = "Array nulo";
    } catch (ArithmeticException e) {
        // El divisor es cero.
        resultado = "Division por cero";
    } finally {
        // Añadir el cierre independientemente del camino anterior.
        resultado += " - Fin";
    }

    // Retornar luego de ejecutar finally.
    return resultado;
}
```

## Traza de escritorio

| indice | texto | numeros | Primera operación que falla | Retorno |
|---|---|---|---|---|
| 1 | "2" | [10,20,30] | Ninguna | Resultado: 10 - Fin |
| 9 | "x" | [10,20,30] | parseInt | Texto invalido - Fin |
| 9 | "2" | [10,20,30] | numeros[9] | Indice invalido - Fin |
| 0 | "2" | null | numeros[0] | Array nulo - Fin |
| 1 | "0" | [10,20,30] | 20 / 0 | Division por cero - Fin |

Con `indice=9` y `texto="x"`, nunca se intenta acceder al array: la conversión falla primero. Después se ejecuta el catch correspondiente y finally. El resto del try se omite.

## Plantilla mental

```java
String resultado = "";
try {
    // Operaciones en el orden de la letra.
} catch (NumberFormatException e) {
    resultado = "Dato invalido";
} finally {
    resultado += " - Fin";
}
return resultado;
```

Adaptar los catch a las instrucciones y mensajes solicitados. Si no se necesita modificar el mensaje en finally, es válido retornar directamente desde try y catch. Si se retorna un String antes de finally, cambiar luego la variable local no cambia el String ya evaluado para el retorno. Por eso el ejemplo retorna al final.

**En examen:** identificar operaciones, asociar cada una con su excepción, respetar el orden y comprobar los casos de prueba.
