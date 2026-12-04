# FEIP — 7 ejercicios de práctica en Java

## 1. Marcar el perímetro de una matriz

Implementar `public int[][] marcarPerimetro(int[][] matriz)`.
Recibe una matriz de enteros inicializada con ceros. Devuelve una **nueva matriz** de iguales dimensiones, con 1 en la primera y última fila y primera y última columna, y 0 en el interior. No modificar la original. Se asume matriz no nula, rectangular, con al menos una fila y una columna.

```java
int[][] matriz = {{0,0,0,0},{0,0,0,0},{0,0,0,0}};
```
Resultado:
```text
1 1 1 1
1 0 0 1
1 1 1 1
```
Para `new int[3][3]`, se espera `{{1,1,1},{1,0,1},{1,1,1}}`.

## 2. Sumar la diagonal válida de una matriz escalonada

Implementar `public static int sumarDiagonalValida(int[][] matriz)`.
Sumar los elementos `matriz[i][i]` únicamente cuando existan. Las filas pueden tener distinta longitud. Si la matriz es nula, devolver 0. Ignorar filas nulas y posiciones diagonales inexistentes.

```java
int[][] matriz = {{4,8,2},{5,7},{9},{1,2,3,6}};
```
Resultado: `17` (4 + 7 + 6).

## 3. Agrupar productos por categoría

Implementar:
```java
public static Map<String, ArrayList<String>> agruparPorCategoria(String[] categorias, String[] productos)
```
Los arreglos se relacionan por posición: `productos[i]` pertenece a `categorias[i]`. Devolver un mapa cuyas claves sean categorías y cuyos valores sean listas de productos, respetando el orden de aparición dentro de cada lista. Si algún arreglo es nulo, devolver un mapa vacío. Procesar únicamente hasta el largo menor. Ignorar posiciones donde categoría o producto sean `null` o `""`.

```java
String[] categorias = {"fruta", "bebida", "fruta", "limpieza", "bebida"};
String[] productos = {"manzana", "agua", "banana", "jabon", "jugo"};
```
Resultado:
```text
fruta -> [manzana, banana]
bebida -> [agua, jugo]
limpieza -> [jabon]
```
Segunda prueba: categorías `{"fruta", "bebida", "limpieza", "ropa"}` y productos `{"pera", "agua"}`. El mapa tiene tamaño 2; fruta contiene `[pera]`, bebida contiene `[agua]` y no contiene la clave limpieza.

En el CodeRunner se invoca `Solucion.agruparPorCategoria(categorias, productos)`.

## 4. Procesamiento seguro de datos con excepciones

Completar:
```java
public int procesarDato(String[] nombres, int[][] matriz, String textoNumero,
                        int a, int b, int posNombre, int fila, int columna)
```
Calcular y devolver la suma de cuatro operaciones:
```java
int total = 0;
total += nombres[posNombre].length();
total += Integer.parseInt(textoNumero);
total += a / b;
total += matriz[fila][columna];
return total;
```
Usar bloques `try-catch`. Si alguna operación produce una excepción, debe aportar 0 y las demás deben continuar. Controlar accesos inválidos, referencias nulas, conversiones inválidas y división entre cero.

Prueba 1:
```java
String[] nombres = {"Ana", "Federico", null};
int[][] matriz = {{4,8},{10},null,{6,7,9}};
System.out.println(procesarDato(nombres, matriz, "25", 20, 4, 1, 3, 2));
```
Resultado: `47` (8 + 25 + 5 + 9).

Prueba 2:
```java
String[] nombres = {"Ana", "Luis"};
int[][] matriz = {{5,2},{8,4}};
System.out.println(procesarDato(nombres, matriz, "abc", 10, 0, 0, 1, 1));
```
Resultado: `7` (3 + 0 + 0 + 4).

## 5. Sumar celdas válidas de una matriz

Implementar `public int sumarCeldasValidas(int[][] matriz, int[] filas, int[] columnas)`.
Cada par de índices indica la celda `matriz[filas[i]][columnas[i]]`. Sumar las celdas válidas. La matriz puede ser escalonada y tener filas nulas. Usar `try-catch` para ignorar accesos inválidos y continuar. Si alguno de los tres parámetros es nulo, devolver 0. Procesar hasta el largo menor de los arreglos de coordenadas.

Prueba 1:
```java
int[][] matriz = {{5,2},{8},null,{1,4,9}};
int[] filas = {0,1,2,3,8};
int[] columnas = {1,0,0,2,0};
```
Resultado: `19` (2 + 8 + 9).

Prueba 2:
```java
int[][] matriz = {{3,6},{10,20,30},{5}};
int[] filas = {0,1,2,1};
int[] columnas = {1,2};
```
Resultado: `36`.

## 6. Invertir texto

Completar el método `public String invertirTexto(String texto)`.
Devolver un nuevo String con los caracteres en orden inverso. El texto no será nulo. Si está vacío, devolver un texto vacío.

| Entrada | Resultado |
|---|---|
| `"Java"` | `"avaJ"` |
| `"hola"` | `"aloh"` |
| `"radar"` | `"radar"` |
| `""` | `""` |

## 7. Contar vocales

Completar el método `public int contarVocales(String texto)`.
Devolver la cantidad de vocales (`a`, `e`, `i`, `o`, `u`), considerando también mayúsculas. El texto no será nulo. Si está vacío, devolver 0.

| Entrada | Resultado |
|---|---|
| `"Java"` | 2 |
| `"Programacion"` | 5 |
| `"UTEC"` | 2 |
| `"xyz"` | 0 |
| `""` | 0 |
