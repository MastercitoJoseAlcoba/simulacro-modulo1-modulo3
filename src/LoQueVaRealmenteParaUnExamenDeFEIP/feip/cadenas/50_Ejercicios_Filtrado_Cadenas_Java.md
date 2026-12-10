# 50 ejercicios resueltos de filtrado de cadenas en Java

**Guía de práctica FEIP / CodeRunner**  
Enunciados, métodos resueltos, comentarios línea por línea y ejemplos de entrada y salida.

## Reglas generales

- Los métodos reciben una `List<String>` y devuelven una nueva `List<String>`; no modifican la lista original y conservan el orden.
- Se supone que ni la lista ni sus elementos son `null`. Si la lista está vacía, se devuelve una nueva lista vacía.
- Las comparaciones distinguen mayúsculas y minúsculas salvo que el ejercicio indique lo contrario. Las vocales son `a`, `e`, `i`, `o`, `u` sin tildes; en los ejercicios 41–43, 47 y 50 se cuentan también las mayúsculas.
- `length()` cuenta unidades UTF-16; los ejemplos usan caracteres simples. Los espacios de los ejercicios 18, 19, 26 y 36 son espacios literales. El ejercicio 38 usa `trim()` (recorta caracteres de control y espacios ASCII en los extremos).
- Los ejercicios 44 y 45 usan dígitos ASCII (`0` a `9`). En el 46 no se ignoran espacios ni signos, solamente mayúsculas. Los ejercicios 28, 44, 46 y 49 excluyen cadenas vacías; en los restantes se aplica la condición indicada.
- Se emplean métodos tradicionales, `for-each`, `for`, `if`, contadores y banderas, sin Streams. Cada método puede practicarse por separado.

## Importaciones comunes

Colocar estas importaciones al principio de la clase Java. En CodeRunner, respetar la firma que indique la plataforma y no repetir importaciones si ya están incluidas.

```java
import java.util.List;      // Interfaz para representar listas.
import java.util.ArrayList; // Implementación de lista dinámica.
import java.util.Locale;    // Conversión de mayúsculas/minúsculas estable.
```

## Índice

- [Nivel 1 — Longitud (01–10)](#nivel-1--filtrado-por-longitud)
- [Nivel 2 — Contenido (11–20)](#nivel-2--filtrado-por-contenido)
- [Nivel 3 — Condiciones combinadas (21–30)](#nivel-3--condiciones-combinadas)
- [Nivel 4 — Filtrado y transformación (31–40)](#nivel-4--filtrado-y-transformación)
- [Nivel 5 — Filtrado avanzado (41–50)](#nivel-5--filtrado-avanzado)


## Nivel 1 — Filtrado por longitud

### 01 — `filtrarLongitudMayor`

**Letra:** Filtrar las cadenas que tengan más de 5 caracteres.

**Código comentado:**

```java
public List<String> filtrarLongitudMayor(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() > 5) { // Comprobar que la longitud sea estrictamente mayor que 5.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "Programacion", "Hola", "Sistema"]`  
**Salida esperada:** `["Programacion", "Sistema"]`

---

### 02 — `filtrarLongitudMenor`

**Letra:** Filtrar las cadenas que tengan menos de 4 caracteres.

**Código comentado:**

```java
public List<String> filtrarLongitudMenor(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() < 4) { // Comprobar que la longitud sea estrictamente menor que 4.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Sol", "Java", "Pan", "Casa", ""]`  
**Salida esperada:** `["Sol", "Pan", ""]`

---

### 03 — `filtrarLongitudExacta`

**Letra:** Filtrar las cadenas que tengan exactamente 5 caracteres.

**Código comentado:**

```java
public List<String> filtrarLongitudExacta(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() == 5) { // Comparar la longitud con 5 usando igualdad (==).
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Perro", "Gato", "Libro", "Sol"]`  
**Salida esperada:** `["Perro", "Libro"]`

---

### 04 — `filtrarPorRango`

**Letra:** Filtrar las cadenas que tengan entre 3 y 8 caracteres inclusive.

**Código comentado:**

```java
public List<String> filtrarPorRango(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() >= 3 && palabra.length() <= 8) { // Exigir ambos límites con &&; 3 y 8 están incluidos.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Sol", "A", "Java", "Programacion", "Sistema", "12345678"]`  
**Salida esperada:** `["Sol", "Java", "Sistema", "12345678"]`

---

### 05 — `filtrarLongitudPar`

**Letra:** Filtrar las cadenas cuya longitud sea par.

**Código comentado:**

```java
public List<String> filtrarLongitudPar(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() % 2 == 0) { // El resto de dividir entre 2 debe ser cero; 0 también es par.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "Sol", "Casa", "Perro", ""]`  
**Salida esperada:** `["Java", "Casa", ""]`

---

### 06 — `filtrarLongitudImpar`

**Letra:** Filtrar las cadenas cuya longitud sea impar.

**Código comentado:**

```java
public List<String> filtrarLongitudImpar(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() % 2 != 0) { // El resto de dividir entre 2 debe ser distinto de cero.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "Sol", "Casa", "Perro"]`  
**Salida esperada:** `["Sol", "Perro"]`

---

### 07 — `filtrarCadenasVacias`

**Letra:** Eliminar las cadenas vacías, conservando las que tengan al menos un carácter.

**Código comentado:**

```java
public List<String> filtrarCadenasVacias(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (!palabra.isEmpty()) { // Negar isEmpty() con !; una cadena con espacios no está vacía.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "", "Hola", "", "UTEC", " "]`  
**Salida esperada:** `["Java", "Hola", "UTEC", " "]`

---

### 08 — `filtrarLongitudMinima`

**Letra:** Filtrar las cadenas que tengan al menos 6 caracteres.

**Código comentado:**

```java
public List<String> filtrarLongitudMinima(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() >= 6) { // Aceptar longitudes de 6 o superiores.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "Codigo", "Sistema", "Sol"]`  
**Salida esperada:** `["Codigo", "Sistema"]`

---

### 09 — `filtrarLongitudMaxima`

**Letra:** Filtrar las cadenas que tengan como máximo 10 caracteres.

**Código comentado:**

```java
public List<String> filtrarLongitudMaxima(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() <= 10) { // Aceptar longitudes de 10 o inferiores.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "Programacion", "Sistema", "Computadora", "1234567890"]`  
**Salida esperada:** `["Java", "Sistema", "1234567890"]`

---

### 10 — `filtrarLongitudMultiplo`

**Letra:** Filtrar las cadenas cuya longitud sea múltiplo de 3.

**Código comentado:**

```java
public List<String> filtrarLongitudMultiplo(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() % 3 == 0) { // Verificar que el resto sea cero; 0 es múltiplo de 3.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Sol", "Java", "Codigo", "Pan", ""]`  
**Salida esperada:** `["Sol", "Codigo", "Pan", ""]`

---

## Nivel 2 — Filtrado por contenido

### 11 — `filtrarContieneA`

**Letra:** Filtrar las cadenas que contengan la letra "a" minúscula.

**Código comentado:**

```java
public List<String> filtrarContieneA(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.contains("a")) { // contains busca el texto indicado y distingue mayúsculas.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "Sol", "Ana", "ABC"]`  
**Salida esperada:** `["Java", "Ana"]`

---

### 12 — `filtrarContieneJava`

**Letra:** Filtrar las cadenas que contengan "java".

**Código comentado:**

```java
public List<String> filtrarContieneJava(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.contains("java")) { // Buscar la subcadena exacta java en cualquier posición.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["java", "Java", "javascript", "python"]`  
**Salida esperada:** `["java", "javascript"]`

---

### 13 — `filtrarSinError`

**Letra:** Filtrar las cadenas que no contengan "error".

**Código comentado:**

```java
public List<String> filtrarSinError(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (!palabra.contains("error")) { // Negar contains para conservar las cadenas sin ese texto exacto.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["sin fallos", "error fatal", "Error", "ok"]`  
**Salida esperada:** `["sin fallos", "Error", "ok"]`

---

### 14 — `filtrarComienzaA`

**Letra:** Filtrar las cadenas que comiencen con "A".

**Código comentado:**

```java
public List<String> filtrarComienzaA(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.startsWith("A")) { // Verificar que el prefijo sea A mayúscula.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Ana", "avion", "Arbol", "Sol", ""]`  
**Salida esperada:** `["Ana", "Arbol"]`

---

### 15 — `filtrarTerminaS`

**Letra:** Filtrar las cadenas que terminen con "s".

**Código comentado:**

```java
public List<String> filtrarTerminaS(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.endsWith("s")) { // Verificar que el sufijo sea s minúscula.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["casas", "Sol", "lunes", "SOS"]`  
**Salida esperada:** `["casas", "lunes"]`

---

### 16 — `filtrarComienzaVocal`

**Letra:** Filtrar las cadenas que comiencen con una vocal minúscula (a, e, i, o, u).

**Código comentado:**

```java
public List<String> filtrarComienzaVocal(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (!palabra.isEmpty() && "aeiou".indexOf(palabra.charAt(0)) >= 0) { // Evitar charAt en cadenas vacías y buscar el primer carácter en aeiou.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["auto", "Elefante", "isla", "sol", ""]`  
**Salida esperada:** `["auto", "isla"]`

---

### 17 — `filtrarTerminaVocal`

**Letra:** Filtrar las cadenas que terminen con una vocal minúscula.

**Código comentado:**

```java
public List<String> filtrarTerminaVocal(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (!palabra.isEmpty() && "aeiou".indexOf(palabra.charAt(palabra.length() - 1)) >= 0) { // Si no está vacía, obtener el último carácter y buscarlo entre las vocales.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["casa", "SOL", "perro", "red", ""]`  
**Salida esperada:** `["casa", "perro"]`

---

### 18 — `filtrarConEspacios`

**Letra:** Filtrar las cadenas que contengan algún espacio literal.

**Código comentado:**

```java
public List<String> filtrarConEspacios(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.contains(" ")) { // Buscar al menos un espacio literal; no cuenta tabulaciones.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["hola mundo", "Java", " ", "", "a\tb"]`  
**Salida esperada:** `["hola mundo", " "]`

---

### 19 — `filtrarSinEspacios`

**Letra:** Filtrar las cadenas que no contengan espacios literales.

**Código comentado:**

```java
public List<String> filtrarSinEspacios(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (!palabra.contains(" ")) { // Conservar las cadenas que no tengan el carácter espacio.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["hola mundo", "Java", "", "Sol"]`  
**Salida esperada:** `["Java", "", "Sol"]`

---

### 20 — `filtrarJavaSinMayusculas`

**Letra:** Filtrar las cadenas que contengan "java", sin distinguir mayúsculas y minúsculas.

**Código comentado:**

```java
public List<String> filtrarJavaSinMayusculas(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        String normalizada = palabra.toLowerCase(Locale.ROOT); // Convertir a minúsculas solo para comparar.

        if (normalizada.contains("java")) { // Buscar java en la versión normalizada, no en la original.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "JAVA", "python", "javascript"]`  
**Salida esperada:** `["Java", "JAVA", "javascript"]`

---

## Nivel 3 — Condiciones combinadas

### 21 — `filtrarLongitudYLetra`

**Letra:** Filtrar las cadenas que tengan más de 5 caracteres y contengan "a".

**Código comentado:**

```java
public List<String> filtrarLongitudYLetra(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() > 5 && palabra.contains("a")) { // Exigir longitud mayor que 5 y presencia de a simultáneamente.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Sistema", "Codigo", "casa", "manzana"]`  
**Salida esperada:** `["Sistema", "manzana"]`

---

### 22 — `filtrarComienzaAOE`

**Letra:** Filtrar las cadenas que comiencen con "a" o "e".

**Código comentado:**

```java
public List<String> filtrarComienzaAOE(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.startsWith("a") || palabra.startsWith("e")) { // Con || basta con que uno de los dos prefijos coincida.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["auto", "elefante", "isla", "Avion"]`  
**Salida esperada:** `["auto", "elefante"]`

---

### 23 — `filtrarTerminaOYPar`

**Letra:** Filtrar las cadenas que terminen con "o" y tengan longitud par.

**Código comentado:**

```java
public List<String> filtrarTerminaOYPar(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.endsWith("o") && palabra.length() % 2 == 0) { // Exigir que termine en o y que su longitud sea par.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["gato", "perro", "libro", "pato", "casa"]`  
**Salida esperada:** `["gato", "pato"]`

---

### 24 — `filtrarJavaOPython`

**Letra:** Filtrar las cadenas que contengan "java" o "python".

**Código comentado:**

```java
public List<String> filtrarJavaOPython(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.contains("java") || palabra.contains("python")) { // Aceptar cualquiera de las dos subcadenas exactas, o ambas.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["java web", "python3", "Java", "sql", "javapython"]`  
**Salida esperada:** `["java web", "python3", "javapython"]`

---

### 25 — `filtrarComienzaAYTerminaS`

**Letra:** Filtrar las cadenas que comiencen con "A" y terminen con "s".

**Código comentado:**

```java
public List<String> filtrarComienzaAYTerminaS(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.startsWith("A") && palabra.endsWith("s")) { // Comprobar simultáneamente el prefijo y el sufijo.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Arboles", "Autos", "aviones", "Ana"]`  
**Salida esperada:** `["Arboles", "Autos"]`

---

### 26 — `filtrarRangoSinEspacios`

**Letra:** Filtrar las cadenas que tengan entre 4 y 10 caracteres inclusive y no contengan espacios.

**Código comentado:**

```java
public List<String> filtrarRangoSinEspacios(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() >= 4 && palabra.length() <= 10 && !palabra.contains(" ")) { // Las tres condiciones deben cumplirse.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "a b c", "Sol", "Sistema", "12345678901"]`  
**Salida esperada:** `["Java", "Sistema"]`

---

### 27 — `filtrarContieneAYE`

**Letra:** Filtrar las cadenas que contengan simultáneamente "a" y "e".

**Código comentado:**

```java
public List<String> filtrarContieneAYE(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.contains("a") && palabra.contains("e")) { // Exigir que estén presentes ambas letras, en cualquier orden.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["mesa", "casa", "perro", "arena"]`  
**Salida esperada:** `["mesa", "arena"]`

---

### 28 — `filtrarNoComienzaVocal`

**Letra:** Filtrar las cadenas no vacías que no comiencen con una vocal, sin distinguir mayúsculas.

**Código comentado:**

```java
public List<String> filtrarNoComienzaVocal(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (!palabra.isEmpty() && "aeiou".indexOf(Character.toLowerCase(palabra.charAt(0))) == -1) { // Excluir vacías y aceptar si el primer carácter no aparece entre aeiou.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Sol", "Arbol", "barco", "elefante", "", "123"]`  
**Salida esperada:** `["Sol", "barco", "123"]`

---

### 29 — `filtrarImparConI`

**Letra:** Filtrar las cadenas de longitud impar que contengan "i".

**Código comentado:**

```java
public List<String> filtrarImparConI(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() % 2 != 0 && palabra.contains("i")) { // Exigir longitud impar y presencia de i minúscula.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["isla", "limon", "pino", "cielo", "sol"]`  
**Salida esperada:** `["limon", "cielo"]`

---

### 30 — `filtrarProgramacion`

**Letra:** Filtrar las cadenas que contengan "programacion" sin distinguir mayúsculas y minúsculas.

**Código comentado:**

```java
public List<String> filtrarProgramacion(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        String normalizada = palabra.toLowerCase(Locale.ROOT); // Normalizar la cadena para realizar la comparación.

        if (normalizada.contains("programacion")) { // Buscar el texto sin distinguir mayúsculas, pero sí tildes.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["PROGRAMACION", "Programacion Java", "programación", "SQL"]`  
**Salida esperada:** `["PROGRAMACION", "Programacion Java"]`

---

## Nivel 4 — Filtrado y transformación

### 31 — `filtrarYConvertirMayusculas`

**Letra:** Filtrar las cadenas de más de 5 caracteres y convertirlas a mayúsculas.

**Código comentado:**

```java
public List<String> filtrarYConvertirMayusculas(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() > 5) { // Seleccionar palabras de más de 5 caracteres.
            resultado.add(palabra.toUpperCase(Locale.ROOT)); // Convertir a mayúsculas y agregar la cadena transformada.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "Sistema", "codigo"]`  
**Salida esperada:** `["SISTEMA", "CODIGO"]`

---

### 32 — `filtrarAYConvertirMinusculas`

**Letra:** Filtrar las cadenas que contengan "a" minúscula y convertirlas a minúsculas.

**Código comentado:**

```java
public List<String> filtrarAYConvertirMinusculas(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.contains("a")) { // Buscar a minúscula antes de transformar la cadena.
            resultado.add(palabra.toLowerCase(Locale.ROOT)); // Convertir a minúsculas y agregar la cadena transformada.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "CASA", "Ana", "SOL"]`  
**Salida esperada:** `["java", "ana"]`

---

### 33 — `filtrarParEInvertir`

**Letra:** Filtrar las cadenas de longitud par e invertir sus caracteres.

**Código comentado:**

```java
public List<String> filtrarParEInvertir(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() % 2 == 0) { // Seleccionar cadenas cuya longitud sea par.
            resultado.add(new StringBuilder(palabra).reverse().toString()); // Invertir con StringBuilder, convertir a String y agregar.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "Sol", "Casa", ""]`  
**Salida esperada:** `["avaJ", "asaC", ""]`

---

### 34 — `filtrarAYAgregarExclamacion`

**Letra:** Filtrar las cadenas que comiencen con "a" y agregarles "!" al final.

**Código comentado:**

```java
public List<String> filtrarAYAgregarExclamacion(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.startsWith("a")) { // Verificar el prefijo a minúscula.
            resultado.add(palabra + "!"); // Concatenar el signo ! y agregar el nuevo texto.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["auto", "Avion", "arbol", "sol"]`  
**Salida esperada:** `["auto!", "arbol!"]`

---

### 35 — `filtrarYExtraerTres`

**Letra:** Filtrar las cadenas de más de 3 caracteres y devolver sus primeros 3 caracteres.

**Código comentado:**

```java
public List<String> filtrarYExtraerTres(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() > 3) { // Seleccionar solo palabras con más de tres caracteres.
            resultado.add(palabra.substring(0, 3)); // Extraer índices 0, 1 y 2 (el límite 3 no se incluye) y agregar.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "Sol", "Sistema", "ab"]`  
**Salida esperada:** `["Jav", "Sis"]`

---

### 36 — `filtrarYQuitarEspacios`

**Letra:** Filtrar las cadenas que contengan espacios literales y eliminar todos esos espacios.

**Código comentado:**

```java
public List<String> filtrarYQuitarEspacios(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.contains(" ")) { // Seleccionar cadenas con al menos un espacio literal.
            resultado.add(palabra.replace(" ", "")); // Reemplazar todos los espacios literales por texto vacío y agregar.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["hola mundo", "Java", " a b ", " "]`  
**Salida esperada:** `["holamundo", "ab", ""]`

---

### 37 — `filtrarYReemplazarJava`

**Letra:** Filtrar las cadenas que contengan "java" y reemplazar todas las apariciones por "Java".

**Código comentado:**

```java
public List<String> filtrarYReemplazarJava(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.contains("java")) { // Buscar la subcadena exacta java.
            resultado.add(palabra.replace("java", "Java")); // Reemplazar todas las coincidencias literales y agregar.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["java web", "Java", "java java", "python"]`  
**Salida esperada:** `["Java web", "Java Java"]`

---

### 38 — `filtrarYRecortar`

**Letra:** Filtrar las cadenas no vacías y devolverlas sin espacios al principio ni al final.

**Código comentado:**

```java
public List<String> filtrarYRecortar(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (!palabra.isEmpty()) { // Comprobar que la cadena original no esté vacía antes de recortarla.
            resultado.add(palabra.trim()); // Recortar los extremos con trim y agregar; puede quedar vacía.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `[" Java ", "", "  ", "hola mundo"]`  
**Salida esperada:** `["Java", "", "hola mundo"]`

---

### 39 — `filtrarImparYDuplicar`

**Letra:** Filtrar las cadenas de longitud impar y duplicar su contenido.

**Código comentado:**

```java
public List<String> filtrarImparYDuplicar(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.length() % 2 != 0) { // Seleccionar cadenas cuya longitud sea impar.
            resultado.add(palabra + palabra); // Concatenar la palabra consigo misma y agregar.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Sol", "Java", "Perro"]`  
**Salida esperada:** `["SolSol", "PerroPerro"]`

---

### 40 — `filtrarSYQuitarUltimo`

**Letra:** Filtrar las cadenas que terminen con "s" y eliminar su último carácter.

**Código comentado:**

```java
public List<String> filtrarSYQuitarUltimo(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (palabra.endsWith("s")) { // Verificar que termine en s; eso garantiza que no esté vacía.
            resultado.add(palabra.substring(0, palabra.length() - 1)); // Extraer todo menos el último carácter y agregar.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["casas", "sol", "s", "lunes"]`  
**Salida esperada:** `["casa", "", "lune"]`

---

## Nivel 5 — Filtrado avanzado

### 41 — `filtrarMinimoTresVocales`

**Letra:** Filtrar las cadenas que contengan al menos 3 vocales.

**Código comentado:**

```java
public List<String> filtrarMinimoTresVocales(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        int vocales = 0; // Crear un contador de vocales para la palabra actual.
        for (int i = 0; i < palabra.length(); i++) { // Recorrer los caracteres de la palabra por índice.
            char letra = Character.toLowerCase(palabra.charAt(i)); // Obtener el carácter y convertirlo a minúscula.
            if ("aeiou".indexOf(letra) >= 0) { // Comprobar si el carácter pertenece a las vocales aeiou.
                vocales++; // Incrementar el contador de vocales.
            } // Cerrar el bloque anterior.
        } // Cerrar el bloque anterior.

        if (vocales >= 3) { // Aceptar las cadenas con tres vocales o más.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["murcielago", "Java", "AEI", "sol"]`  
**Salida esperada:** `["murcielago", "AEI"]`

---

### 42 — `filtrarDosVocales`

**Letra:** Filtrar las cadenas que contengan exactamente 2 vocales.

**Código comentado:**

```java
public List<String> filtrarDosVocales(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        int vocales = 0; // Crear un contador de vocales para la palabra actual.
        for (int i = 0; i < palabra.length(); i++) { // Recorrer los caracteres de la palabra por índice.
            char letra = Character.toLowerCase(palabra.charAt(i)); // Obtener el carácter y convertirlo a minúscula.
            if ("aeiou".indexOf(letra) >= 0) { // Comprobar si el carácter pertenece a las vocales aeiou.
                vocales++; // Incrementar el contador de vocales.
            } // Cerrar el bloque anterior.
        } // Cerrar el bloque anterior.

        if (vocales == 2) { // Aceptar únicamente las palabras con dos vocales.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "sol", "cielo", "AE", "rhythm"]`  
**Salida esperada:** `["Java", "AE"]`

---

### 43 — `filtrarSinVocales`

**Letra:** Filtrar las cadenas que no contengan vocales.

**Código comentado:**

```java
public List<String> filtrarSinVocales(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        int vocales = 0; // Crear un contador de vocales para la palabra actual.
        for (int i = 0; i < palabra.length(); i++) { // Recorrer los caracteres de la palabra por índice.
            char letra = Character.toLowerCase(palabra.charAt(i)); // Obtener el carácter y convertirlo a minúscula.
            if ("aeiou".indexOf(letra) >= 0) { // Comprobar si el carácter pertenece a las vocales aeiou.
                vocales++; // Incrementar el contador de vocales.
            } // Cerrar el bloque anterior.
        } // Cerrar el bloque anterior.

        if (vocales == 0) { // Aceptar si no se encontró ninguna vocal.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["rhythm", "Java", "123", "", "BC"]`  
**Salida esperada:** `["rhythm", "123", "", "BC"]`

---

### 44 — `filtrarSoloDigitos`

**Letra:** Filtrar las cadenas no vacías que contengan únicamente dígitos del 0 al 9.

**Código comentado:**

```java
public List<String> filtrarSoloDigitos(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        boolean soloDigitos = !palabra.isEmpty(); // Una cadena vacía no cuenta como una cadena de dígitos.
        for (int i = 0; i < palabra.length(); i++) { // Recorrer cada carácter por índice.
            char c = palabra.charAt(i); // Obtener el carácter actual.
            if (c < '0' || c > '9') { // Detectar cualquier carácter fuera del rango 0-9.
                soloDigitos = false; // Marcar que no cumple la condición.
                break; // Dejar de recorrer esta palabra.
            } // Cerrar el bloque anterior.
        } // Cerrar el bloque anterior.

        if (soloDigitos) { // Aceptar si la bandera sigue siendo verdadera.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["123", "12a", "007", "", "-5"]`  
**Salida esperada:** `["123", "007"]`

---

### 45 — `filtrarConDigitos`

**Letra:** Filtrar las cadenas que contengan al menos un dígito del 0 al 9.

**Código comentado:**

```java
public List<String> filtrarConDigitos(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        boolean tieneDigito = false; // Comenzar suponiendo que no hay dígitos.
        for (int i = 0; i < palabra.length(); i++) { // Recorrer los caracteres de la palabra.
            char c = palabra.charAt(i); // Obtener el carácter actual.
            if (c >= '0' && c <= '9') { // Verificar que esté entre 0 y 9.
                tieneDigito = true; // Registrar que se encontró un dígito.
                break; // Ya no es necesario revisar más caracteres.
            } // Cerrar el bloque anterior.
        } // Cerrar el bloque anterior.

        if (tieneDigito) { // Agregar si se encontró al menos un dígito.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["abc", "Java24", "007", "", "-5"]`  
**Salida esperada:** `["Java24", "007", "-5"]`

---

### 46 — `filtrarPalindromos`

**Letra:** Filtrar las cadenas no vacías que sean palíndromos, ignorando mayúsculas y minúsculas.

**Código comentado:**

```java
public List<String> filtrarPalindromos(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        String normalizada = palabra.toLowerCase(Locale.ROOT); // Convertir la palabra a minúsculas para comparar.
        String invertida = new StringBuilder(normalizada).reverse().toString(); // Invertir la versión normalizada.

        if (!palabra.isEmpty() && normalizada.equals(invertida)) { // Comparar el texto normalizado con su versión invertida; excluir vacías.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Ana", "reconocer", "Java", "", "Oso", "a"]`  
**Salida esperada:** `["Ana", "reconocer", "Oso", "a"]`

---

### 47 — `filtrarMasVocalesQueConsonantes`

**Letra:** Filtrar las cadenas que tengan más vocales que consonantes (solo letras a-z, sin distinguir mayúsculas).

**Código comentado:**

```java
public List<String> filtrarMasVocalesQueConsonantes(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        int vocales = 0; // Inicializar el contador de vocales.
        int consonantes = 0; // Inicializar el contador de consonantes.
        for (int i = 0; i < palabra.length(); i++) { // Recorrer todos los caracteres.
            char c = Character.toLowerCase(palabra.charAt(i)); // Obtener el carácter actual en minúscula.
            if ("aeiou".indexOf(c) >= 0) { // Comprobar que sea una vocal.
                vocales++; // Contar la vocal.
            } else if (c >= 'a' && c <= 'z') { // Si no es vocal, comprobar que sea una letra a-z.
                consonantes++; // Contar la consonante; ignorar los demás caracteres.
            } // Cerrar el bloque anterior.
        } // Cerrar el bloque anterior.

        if (vocales > consonantes) { // Comparar los dos contadores; los empates no pasan el filtro.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["aei", "Java", "sol", "a1e", "BC", ""]`  
**Salida esperada:** `["aei", "a1e"]`

---

### 48 — `filtrarDuplicados`

**Letra:** Eliminar las cadenas repetidas, dejando solo la primera aparición de cada una.

**Código comentado:**

```java
public List<String> filtrarDuplicados(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (!resultado.contains(palabra)) { // Buscar en la lista de salida; solo agregar si todavía no aparece.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Java", "SQL", "Java", "java", "SQL", ""]`  
**Salida esperada:** `["Java", "SQL", "java", ""]`

---

### 49 — `filtrarPrimerUltimoIguales`

**Letra:** Filtrar las cadenas no vacías cuyo primer y último carácter sean iguales, distinguiendo mayúsculas.

**Código comentado:**

```java
public List<String> filtrarPrimerUltimoIguales(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        if (!palabra.isEmpty() && palabra.charAt(0) == palabra.charAt(palabra.length() - 1)) { // Evitar índices inválidos y comparar el primer y último carácter con ==.
            resultado.add(palabra); // Agregar la palabra que cumple el filtro, sin modificarla.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["ana", "Ana", "radar", "sol", "", "a"]`  
**Salida esperada:** `["ana", "radar", "a"]`

---

### 50 — `filtrarVocalesLongitudEInvertir`

**Letra:** Filtrar las cadenas que contengan al menos 2 vocales y tengan más de 5 caracteres. Devolverlas invertidas y en mayúsculas.

**Código comentado:**

```java
public List<String> filtrarVocalesLongitudEInvertir(List<String> palabras) { // Recibe una lista y devuelve otra lista de cadenas.

    List<String> resultado = new ArrayList<>(); // Crear una nueva lista vacía.

    for (String palabra : palabras) { // Recorrer cada cadena de la lista original.
        int vocales = 0; // Crear un contador de vocales para la palabra actual.
        for (int i = 0; i < palabra.length(); i++) { // Recorrer los caracteres de la palabra por índice.
            char letra = Character.toLowerCase(palabra.charAt(i)); // Obtener el carácter y convertirlo a minúscula.
            if ("aeiou".indexOf(letra) >= 0) { // Comprobar si el carácter pertenece a las vocales aeiou.
                vocales++; // Incrementar el contador de vocales.
            } // Cerrar el bloque anterior.
        } // Cerrar el bloque anterior.

        if (vocales >= 2 && palabra.length() > 5) { // Exigir ambas condiciones antes de transformar.
            resultado.add(new StringBuilder(palabra).reverse().toString().toUpperCase(Locale.ROOT)); // Invertir, convertir a String y a mayúsculas, y agregar.
        } // Cerrar el if.
    } // Cerrar el for-each.

    return resultado; // Devolver la lista completa después del recorrido.
} // Cerrar el método.
```

**Entrada:** `["Sistema", "Java", "bcdfgh", "Codigo", "murcielago"]`  
**Salida esperada:** `["AMETSIS", "OGIDOC", "OGALEICRUM"]`

---

## Repaso final

| Operación | Java |
|---|---|
| Longitud de una cadena | `palabra.length()` |
| Tamaño de una lista | `palabras.size()` |
| Contiene texto | `palabra.contains("a")` |
| Comienza / termina con | `startsWith()` / `endsWith()` |
| Comparar texto | `equals()` |
| Comparar caracteres | `==` |
| Cadena vacía | `isEmpty()` |
| Obtener carácter | `charAt(i)` |
| Extraer subcadena | `substring(inicio, fin)` (fin exclusivo) |
| Buscar carácter | `indexOf(c)` (devuelve -1 si no existe) |
| Cambiar mayúsculas / minúsculas | `toUpperCase(Locale.ROOT)` / `toLowerCase(Locale.ROOT)` |
| Invertir | `new StringBuilder(palabra).reverse().toString()` |
| Añadir a la lista | `resultado.add(palabra)` |
| Ambas condiciones / alguna condición | `&&` / `||` |
| Negar una condición | `!` |

**Patrón central:** crear lista → recorrer → evaluar → agregar → devolver fuera del bucle.
