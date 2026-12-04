# Ejercicio 05 – Diferencia entre columnas pares y filas impares

## Enunciado

Implemente un método llamado `diferenciaParesImpares`
que reciba una matriz de números enteros.

El método debe:

- Sumar todos los valores que se encuentren en **columnas
  pares** (índices 0, 2, 4, …).
- Sumar todos los valores que se encuentren en **filas
  impares** (índices 1, 3, 5, …).
- Calcular la resta entre ambas sumas.
- Retornar el valor absoluto de dicha resta.

## Requisitos

- Recorrer todos los elementos de la matriz.
- Identificar las columnas con índice par.
- Identificar las filas con índice impar.
- Los elementos que cumplan ambas condiciones deben
  incluirse en ambas sumas.
- Retornar un número entero no negativo.
- No modificar la matriz original.
- No imprimir por consola.
- No incluir el método `main`.

## Ejemplo

```java
int[][] matriz = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};
```

### Suma de columnas pares

- Columna 0: 1 + 4 + 7 = 12
- Columna 2: 3 + 6 + 9 = 18

**Total: 30**

### Suma de filas impares

- Fila 1: 4 + 5 + 6 = 15

**Total: 15**

### Resultado esperado

```text
|30 - 15| = 15
```

El método debe retornar `15`.

## Código inicial

```java
public int diferenciaParesImpares(int[][] matriz) {

    // Complete el código aquí.

}
```

## Importante

Se debe comprobar si los índices de las filas y columnas
son pares o impares, no los valores contenidos en la matriz.