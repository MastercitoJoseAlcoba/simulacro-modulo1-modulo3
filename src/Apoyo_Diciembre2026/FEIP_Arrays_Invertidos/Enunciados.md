# FEIP — Práctica de arrays en Java

## Ejercicio 1 — Procesar temperaturas

Implementar el método:

```java
public int[] procesarTemperaturas(int[] temperaturas)
```

El método recibe un array de temperaturas expresadas en grados Fahrenheit.

Debe:

1. Crear un nuevo array del mismo tamaño que el original.
2. Recorrer el array original de forma invertida.
3. Convertir cada temperatura de Fahrenheit a Celsius.
4. Guardar las temperaturas convertidas en el nuevo array.
5. Retornar el nuevo array sin modificar el original.

**Fórmula:** `Celsius = (Fahrenheit - 32) * 5 / 9`

Utilizar aritmética entera.

| Entrada | Resultado esperado |
| --- | --- |
| `[32, 50, 68]` | `[20, 10, 0]` |
| `[86, 104]` | `[40, 30]` |
| `[32]` | `[0]` |
| `[]` | `[]` |

## Ejercicio 2 — Encontrar el último múltiplo de 3

Implementar el método:

```java
public int encontrarUltimoMultiplo(int[] numeros)
```

El método recibe un array de números enteros. Debe encontrar y retornar el último número divisible entre 3. Si no existe ningún número que cumpla dicha condición, retornar `-1`.

| Entrada | Resultado esperado |
| --- | --- |
| `[3, 7, 9, 5, 8]` | `9` |
| `[6, 12, 15]` | `15` |
| `[2, 4, 8]` | `-1` |
| `[7, 21, 10, 4]` | `21` |
| `[]` | `-1` |

## Ejercicio 3 — Invertir y modificar

Implementar el método:

```java
public int[] invertirModificar(int[] numeros)
```

El método recibe un array de números enteros.

Debe:

1. Crear un nuevo array del mismo tamaño que el original.
2. Recorrer el array original de forma invertida.
3. Si el número es par, multiplicarlo por 2.
4. Si el número es impar, multiplicarlo por 3.
5. Retornar el nuevo array sin modificar el original.

| Entrada | Resultado esperado |
| --- | --- |
| `[2, 3, 4, 5]` | `[15, 8, 9, 4]` |
| `[1, 6, 7]` | `[21, 12, 3]` |
| `[8, 10]` | `[20, 16]` |
| `[0, -3, -4]` | `[-8, -9, 0]` |
| `[]` | `[]` |
