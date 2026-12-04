# Ejercicio 02 – Suma de las filas de una matriz

## Enunciado

Complete el método sumarFilas.

El método recibe una matriz de números enteros y debe
recorrer cada una de sus filas para calcular la suma
de sus elementos.

Por cada fila deberá mostrar su índice y la suma de
todos sus elementos.

Al finalizar, deberá mostrar el índice de la fila
que obtuvo la mayor suma y el valor de dicha suma.

## Requisitos

- La matriz puede ser rectangular o escalonada.
- Cada fila debe recorrerse utilizando su propia longitud.
- Los elementos pueden ser positivos, negativos o cero.
- Si una fila está vacía, su suma será 0.
- En caso de empate, conservar la primera fila.
- Contemplar que todas las sumas puedan ser negativas.
- No incluir el método main.

## Ejemplo

```java
int[][] matriz = {
    {3, -1, 4},
    {10},
    {2, 2, 2, 2},
    {-5, -1}
};
```

## Salida esperada

```text
Fila 0: 6
Fila 1: 10
Fila 2: 8
Fila 3: -6
La fila con mayor suma es la fila 1, con una suma de 10.
```

## Formato obligatorio

Para cada fila:

Fila indice: suma

Al finalizar:

La fila con mayor suma es la fila indice, con una suma de suma.

## Código inicial

```java
public void sumarFilas(int[][] matriz) {
    // Complete el código aquí.
}
```