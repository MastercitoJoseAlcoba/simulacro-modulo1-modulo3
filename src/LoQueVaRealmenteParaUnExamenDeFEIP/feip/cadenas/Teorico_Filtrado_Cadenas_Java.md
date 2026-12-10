# Teórico — Filtrado de cadenas en Java

## 1. ¿Qué significa filtrar cadenas?

Filtrar cadenas consiste en recorrer una colección de elementos de tipo `String`, evaluar una condición y seleccionar únicamente los elementos que la cumplen.

La estructura básica del algoritmo es:

1. Crear una nueva lista.
2. Recorrer la lista original.
3. Evaluar una condición mediante un `if`.
4. Agregar los elementos que cumplen la condición.
5. Devolver la nueva lista.

## 2. Métodos principales de String

| Método | Descripción | Ejemplo |
|---|---|---|
| `length()` | Obtiene la longitud en unidades UTF-16 | `"Java".length()` → `4` |
| `contains()` | Busca un texto | `"Java".contains("av")` → `true` |
| `startsWith()` | Comprueba el comienzo | `"Java".startsWith("J")` → `true` |
| `endsWith()` | Comprueba la terminación | `"Java".endsWith("a")` → `true` |
| `toLowerCase()` | Convierte a minúsculas | `"JAVA"` → `"java"` |
| `toUpperCase()` | Convierte a mayúsculas | `"java"` → `"JAVA"` |
| `equals()` | Compara el contenido | `"Java".equals("Java")` → `true` |
| `equalsIgnoreCase()` | Compara ignorando mayúsculas | `"Java".equalsIgnoreCase("JAVA")` → `true` |
| `isEmpty()` | Comprueba si está vacía | `"".isEmpty()` → `true` |
| `charAt()` | Obtiene un `char` por índice | `"Java".charAt(0)` → `'J'` |
| `substring()` | Extrae una parte | `"Java".substring(0, 2)` → `"Ja"` |
| `trim()` | Elimina espacios comunes de los extremos | `" Java ".trim()` → `"Java"` |

## 3. Ejemplo detallado estilo CodeRunner

### Letra del ejercicio

Implementar un método llamado `filtrarCadenas` que reciba una lista de cadenas y devuelva una nueva lista con aquellas palabras que:

- Contengan la letra `"a"`, independientemente de las mayúsculas y minúsculas.
- Tengan más de cuatro caracteres.
- Conserven su contenido y orden original.

No modificar la lista original. Se supone que la lista y sus elementos no son `null`. Si la lista está vacía, devolver una nueva lista vacía.

### Código explicado línea por línea

```java
// Importar la interfaz List
import java.util.List;

// Importar la implementación ArrayList
import java.util.ArrayList;

// Declarar la clase
public class FiltrarCadenas {

    // Método público que recibe y devuelve una lista de cadenas
    public List<String> filtrarCadenas(List<String> palabras) {

        // Crear una nueva lista vacía e independiente de la original
        List<String> resultado = new ArrayList<>();

        // Recorrer cada elemento de la lista original
        // palabra contiene una cadena diferente en cada iteración
        for (String palabra : palabras) {

            // toLowerCase() genera una versión en minúsculas
            // contains("a") comprueba si contiene la letra a
            // && exige que ambas condiciones sean verdaderas
            // length() > 4 exige más de cuatro caracteres
            if (palabra.toLowerCase().contains("a") &&
                palabra.length() > 4) {

                // Agregar la palabra ORIGINAL, sin transformarla
                resultado.add(palabra);

            } // Fin del if

        } // Fin del for-each

        // Devolver la lista después de recorrer todos los elementos
        return resultado;

    } // Fin del método

} // Fin de la clase
```

## 4. Ejecución paso a paso

**Entrada:**

```java
List.of("Java", "AVION", "Perro", "Casa", "Manzana", "Agua")
```

### Traza de escritorio

| Palabra | Versión en minúsculas | Contiene `"a"` | Longitud | `length() > 4` | Lista resultado |
|---|---|---|---:|---|---|
| Java | java | true | 4 | false | `[]` |
| AVION | avion | true | 5 | true | `[AVION]` |
| Perro | perro | false | 5 | No se evalúa* | `[AVION]` |
| Casa | casa | true | 4 | false | `[AVION]` |
| Manzana | manzana | true | 7 | true | `[AVION, Manzana]` |
| Agua | agua | true | 4 | false | `[AVION, Manzana]` |

\* Java utiliza evaluación de cortocircuito: si la primera condición de `&&` es falsa, no evalúa la segunda.

**Salida:**

```text
[AVION, Manzana]
```

Observá que `AVION` conserva sus mayúsculas: utilizamos `toLowerCase()` para evaluar la condición, pero agregamos `palabra`, no la versión transformada. Los objetos `String` son inmutables.

## 5. Operadores lógicos y de comparación

| Operador | Significado | Uso |
|---|---|---|
| `&&` | AND | Ambas condiciones deben cumplirse |
| `\|\|` | OR | Al menos una condición debe cumplirse |
| `!` | NOT | Niega una condición |
| `==` | Igualdad | Comparar valores primitivos, por ejemplo longitudes |
| `!=` | Distinto | Comparar valores primitivos |
| `%` | Resto | Obtener el resto de una división |

### Ejemplos de condiciones

```java
// Contiene la letra a
if (palabra.contains("a")) { /* ... */ }

// Contiene la letra a sin distinguir mayúsculas
if (palabra.toLowerCase().contains("a")) { /* ... */ }

// Contiene a y e
if (palabra.contains("a") && palabra.contains("e")) { /* ... */ }

// Contiene a o e
if (palabra.contains("a") || palabra.contains("e")) { /* ... */ }

// No contiene a
if (!palabra.contains("a")) { /* ... */ }

// Longitud par (incluye cero)
if (palabra.length() % 2 == 0) { /* ... */ }

// Longitud impar
if (palabra.length() % 2 != 0) { /* ... */ }

// No está vacía
if (!palabra.isEmpty()) { /* ... */ }
```

## 6. Diferencias que debés recordar

| Estructura | Obtener tamaño | Acceder a un elemento |
|---|---|---|
| Array `String[]` | `palabras.length` | `palabras[i]` |
| Lista `List<String>` | `palabras.size()` | `palabras.get(i)` |
| Cadena `String` | `palabra.length()` | `palabra.charAt(i)` |

## 7. Errores frecuentes en CodeRunner

### Olvidar convertir a minúsculas

```java
// Distingue mayúsculas y minúsculas
palabra.contains("a");

// Busca a sin distinguir mayúsculas y minúsculas
palabra.toLowerCase().contains("a");
```

### Confundir una cadena con un carácter

```java
palabra.contains("a"); // Correcto: String
// palabra.contains('a'); // Incorrecto: char
```

### Colocar el return dentro del for

```java
// Incorrecto: retorna en la primera iteración si hay elementos
for (String palabra : palabras) {
    if (palabra.contains("a")) {
        resultado.add(palabra);
    }
    return resultado;
}
```

El `return resultado;` debe estar después de la llave de cierre del `for`.

### Modificar la lista original

```java
// Incorrecto para este ejercicio: modifica la lista original
// palabras.add(palabra);

// Correcto: agrega a la nueva lista
resultado.add(palabra);
```

### Comparar cadenas con ==

```java
// equals compara el contenido de dos cadenas
if (palabra.equals("Java")) { /* ... */ }
```

`==` entre referencias de tipo `String` compara identidad de objeto, no el contenido.

## 8. Plantilla mental para los 50 ejercicios

```java
public List<String> filtrar(List<String> palabras) {

    // 1. Crear
    List<String> resultado = new ArrayList<>();

    // 2. Recorrer
    for (String palabra : palabras) {

        // 3. Evaluar (reemplazar por la condición del ejercicio)
        if (palabra.length() > 5) {

            // 4. Agregar
            resultado.add(palabra);
        }
    }

    // 5. Devolver
    return resultado;
}
```

**Complejidad:** un filtro simple por longitud requiere O(n) tiempo, siendo n la cantidad de cadenas. Cuando se inspeccionan o transforman sus caracteres, también hay que considerar sus longitudes. La nueva lista requiere O(k) espacio para sus k elementos seleccionados, sin contar nuevas cadenas que pudieran crearse durante una transformación.

**Idea fundamental:** crear, recorrer, evaluar, agregar y devolver. En la mayoría de los filtros básicos, lo único que cambia es la condición del `if`.
