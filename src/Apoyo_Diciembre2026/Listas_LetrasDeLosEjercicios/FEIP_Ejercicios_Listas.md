# FEIP — Ejercicios de listas en Java

## Ejercicio 1 — Filtrar por longitud

Implementar el método:

```java
public List<String> filtrarLongitud(List<String> palabras)
```

El método recibe una lista de palabras y debe retornar una nueva lista que contenga únicamente las palabras cuya longitud sea mayor o igual a cinco caracteres. Conservar el orden original y no modificar la lista recibida.

| Entrada | Resultado esperado |
|---|---|
| `[Casa, Perro, Sol, Mesa]` | `[Perro]` |
| `[Java, Programacion, Lista]` | `[Programacion, Lista]` |
| `[Sol, Mar]` | `[]` |
| `[]` | `[]` |

---

## Ejercicio 2 — Filtrar palabras

Implementar el método:

```java
public List<String> filtrarPalabras(List<String> palabras)
```

Retornar una nueva lista que contenga únicamente las palabras que tengan simultáneamente las letras `a` y `e`, independientemente de si están escritas en mayúsculas o minúsculas. Conservar las palabras tal como aparecen en la lista original y mantener su orden.

| Entrada | Resultado esperado |
|---|---|
| `[Casa, Mesa, Perro, Escalera]` | `[Mesa, Escalera]` |
| `[JAVA, ABEJA, Arena]` | `[ABEJA, Arena]` |
| `[Sol, Luna]` | `[]` |
| `[]` | `[]` |

---

## Ejercicio 3 — Filtrar números pares

Implementar el método:

```java
public List<Integer> filtrarPares(List<Integer> numeros)
```

Crear una nueva lista que contenga únicamente los números pares de la lista recibida, conservando su orden original. Retornar la nueva lista sin modificar la original.

| Entrada | Resultado esperado |
|---|---|
| `[1, 2, 3, 4, 5, 6]` | `[2, 4, 6]` |
| `[7, 9, 11]` | `[]` |
| `[0, -2, 5, 8]` | `[0, -2, 8]` |
| `[]` | `[]` |

---

## Ejercicio 4 — Eliminar duplicados

Implementar el método:

```java
public List<Integer> eliminarDuplicados(List<Integer> numeros)
```

Crear y retornar una nueva lista que contenga los números de la lista original sin elementos repetidos. Conservar el orden de la primera aparición de cada número y no modificar la lista original.

| Entrada | Resultado esperado |
|---|---|
| `[1, 2, 2, 3, 1, 4]` | `[1, 2, 3, 4]` |
| `[5, 5, 5]` | `[5]` |
| `[3, 2, 1]` | `[3, 2, 1]` |
| `[]` | `[]` |

---

## Ejercicio 5 — Invertir y modificar una lista

Implementar el método:

```java
public List<Integer> invertirModificar(List<Integer> numeros)
```

El método debe:

1. Crear una nueva lista.
2. Recorrer los elementos de la lista original en orden inverso.
3. Si el número es par, multiplicarlo por 2.
4. Si el número es impar, multiplicarlo por 3.
5. Retornar la nueva lista sin modificar la original.

| Entrada | Resultado esperado |
|---|---|
| `[2, 3, 4, 5]` | `[15, 8, 9, 4]` |
| `[1, 6, 7]` | `[21, 12, 3]` |
| `[0, -3, -4]` | `[-8, -9, 0]` |
| `[]` | `[]` |
