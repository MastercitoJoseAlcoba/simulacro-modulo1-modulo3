# Simulacro teórico FEIP – Java

- Total: 20 preguntas.
- Puntaje máximo: 40 puntos.
- Valor por pregunta: 2 puntos.
- Incluye respuestas correctas y explicaciones.

---

## Pregunta 1 – Variables y tipos de datos

¿Cuál de las siguientes declaraciones es válida?

- A) `int numero = 3.5;`
- B) `byte numero = 128;`
- C) `double numero = 5;` ✅
- D) `boolean estado = 1;`

### Explicación

Java permite convertir automáticamente un int en un double.

- byte: rango de -128 a 127.
- int: números enteros.
- double: números decimales.
- boolean: true o false.

---

## Pregunta 2 – Casting

¿Cuál es el valor de x?

```java
double numero = 8.9;
int x = (int) numero;
```

- A) 9
- B) 8 ✅
- C) 8.9
- D) Error de compilación.

### Explicación

El casting de double a int elimina la parte decimal.
No redondea el número.

---

## Pregunta 3 – Tipos primitivos

¿Cuál de estos tipos NO es primitivo?

- A) char
- B) boolean
- C) long
- D) String ✅

### Explicación

String es una clase, no un tipo primitivo.

Los ocho tipos primitivos de Java son:

- byte
- short
- int
- long
- float
- double
- char
- boolean

---

## Pregunta 4 – Operadores aritméticos

¿Qué imprime el siguiente código?

```java
int a = 7;
int b = 2;

System.out.println(a / b);
```

- A) 3 ✅
- B) 3.5
- C) 4
- D) 2

### Explicación

La división entre dos enteros produce un entero.

```java
7 / 2           // 3
7.0 / 2         // 3.5
(double) 7 / 2  // 3.5
```

---

## Pregunta 5 – Operadores lógicos

¿Qué imprime el siguiente código?

```java
int x = 8;

System.out.println(x > 5 && x < 8);
```

- A) true
- B) false ✅
- C) 8
- D) Error de compilación.

### Explicación

- 8 > 5 es true.
- 8 < 8 es false.
- true && false es false.

El operador && requiere que ambas condiciones sean verdaderas.

---

## Pregunta 6 – Estructura switch

¿Cuál es la salida?

```java
int x = 2;

switch (x) {
    case 1:
        System.out.print("A");
    case 2:
        System.out.print("B");
    case 3:
        System.out.print("C");
        break;
    default:
        System.out.print("D");
}
```

- A) B
- B) BCD
- C) BC ✅
- D) ABC

### Explicación

La ejecución comienza en case 2.
Como no existe un break, continúa hacia case 3.

Al encontrar el break, termina el switch.

Resultado: BC.

---

## Pregunta 7 – Bucles y acumuladores

¿Qué imprime el siguiente código?

```java
int suma = 0;

for (int i = 1; i <= 4; i++) {
    if (i % 2 == 0) {
        suma += i;
    }
}

System.out.println(suma);
```

- A) 10
- B) 4
- C) 2
- D) 6 ✅

### Explicación

El acumulador suma únicamente los números pares.

| i | Es par | suma |
|---|--------|------|
| 1 | No     | 0    |
| 2 | Sí     | 2    |
| 3 | No     | 2    |
| 4 | Sí     | 6    |

Resultado: 2 + 4 = 6.

---

## Pregunta 8 – Arrays

¿Qué ocurre al ejecutar este código?

```java
int[] numeros = {4, 7, 9};

System.out.println(numeros[3]);
```

- A) ArrayIndexOutOfBoundsException. ✅
- B) Imprime 9.
- C) Imprime 0.
- D) Error de compilación.

### Explicación

Los índices comienzan en cero.

| Índice | Valor |
|--------|-------|
| 0      | 4     |
| 1      | 7     |
| 2      | 9     |

El índice 3 no existe.

El código compila, pero genera una excepción
durante la ejecución.

---

## Pregunta 9 – Arrays invertidos

¿Qué valor se guarda en x?

```java
int[] arr = {2, 4, 6, 8};

int i = 1;

int x = arr[arr.length - 1 - i];
```

- A) 8
- B) 4
- C) 6 ✅
- D) 2

### Explicación

Sustituimos los valores:

```java
arr[4 - 1 - 1]
arr[2]
```

El elemento ubicado en el índice 2 es 6.

---

## Pregunta 10 – Matrices

¿Qué imprime el siguiente código?

```java
int[][] m = {
    {1, 2, 3},
    {4, 5, 6}
};

System.out.println(m[1][2]);
```

- A) 5
- B) 6 ✅
- C) 3
- D) Error de ejecución.

### Explicación

El primer índice representa la fila.
El segundo índice representa la columna.

|      | Columna 0 | Columna 1 | Columna 2 |
|------|-----------|-----------|-----------|
| Fila 0 | 1 | 2 | 3 |
| Fila 1 | 4 | 5 | 6 |

```java
m[1][2] // 6
```

---

## Pregunta 11 – Recorrido de matrices

Para recorrer una matriz rectangular columna por
columna, ¿qué bucle debe ser el exterior?

- A) El que recorre las filas.
- B) Un for-each de enteros.
- C) Es obligatorio utilizar while.
- D) El que recorre las columnas. ✅

### Explicación

Recorrido por columnas:

```java
for (int j = 0; j < matriz[0].length; j++) {
    for (int i = 0; i < matriz.length; i++) {
        System.out.println(matriz[i][j]);
    }
}
```

Recorrido por filas:

```java
for (int i = 0; i < matriz.length; i++) {
    for (int j = 0; j < matriz[i].length; j++) {
        System.out.println(matriz[i][j]);
    }
}
```

- Por filas: i afuera, j adentro.
- Por columnas: j afuera, i adentro.

---

## Pregunta 12 – Strings

¿Qué imprime el siguiente código?

```java
String texto = "Java";

texto.toUpperCase();

System.out.println(texto);
```

- A) Java ✅
- B) JAVA
- C) java
- D) Error de compilación.

### Explicación

Los String son inmutables.

Para conservar el resultado de la transformación,
debemos realizar una asignación.

```java
texto = texto.toUpperCase();
```

Ahora sí imprime JAVA.

Lo mismo ocurre con:

- toLowerCase()
- replace()
- trim()
- substring()

---

## Pregunta 13 – Listas

¿Cuál es el estado final de la lista?

```java
List<Integer> lista = new ArrayList<>();

lista.add(4);
lista.add(7);
lista.add(9);

lista.remove(1);
```

- A) [7, 9]
- B) [4, 7]
- C) [4, 9] ✅
- D) [4, 7, 9]

### Explicación

remove(1) elimina el elemento ubicado en el índice 1.

| Índice | Valor |
|--------|-------|
| 0      | 4     |
| 1      | 7     |
| 2      | 9     |

Se elimina el número 7.

Resultado: [4, 9].

---

## Pregunta 14 – Pilas

¿Qué imprime el siguiente código?

```java
Stack<Integer> pila = new Stack<>();

pila.push(10);
pila.push(20);
pila.push(30);

pila.pop();

System.out.println(pila.peek());
```

- A) 30
- B) 20 ✅
- C) 10
- D) null

### Explicación

Las pilas utilizan LIFO:

Last In, First Out.

El último en entrar es el primero en salir.

Pila inicial:

    TOPE
    [30]
    [20]
    [10]

Después de pop():

    TOPE
    [20]
    [10]

peek() consulta el tope sin eliminarlo.

Resultado: 20.

---

## Pregunta 15 – Colas

¿Cuál es la salida?

```java
Queue<String> cola = new LinkedList<>();

cola.offer("A");
cola.offer("B");
cola.offer("C");

cola.poll();

System.out.println(cola.peek());
```

- A) C
- B) A
- C) null
- D) B ✅

### Explicación

Las colas como LinkedList utilizan FIFO:

First In, First Out.

El primero en entrar es el primero en salir.

Cola inicial:

    [A, B, C]

Después de poll():

    [B, C]

peek() consulta el primer elemento sin eliminarlo.

Resultado: B.

---

## Pregunta 16 – Mapas

¿Qué imprime el siguiente código?

```java
Map<String, Integer> mapa = new HashMap<>();

mapa.put("Java", 2);
mapa.put("Java", 5);

System.out.println(mapa.get("Java"));
```

- A) 5 ✅
- B) 2
- C) 7
- D) Error por clave duplicada.

### Explicación

Los mapas no permiten claves duplicadas.

Si agregamos nuevamente una clave existente,
se reemplaza el valor anterior.

```java
mapa.put("Java", 2); // Java = 2
mapa.put("Java", 5); // Java = 5
```

Resultado: 5.

---

## Pregunta 17 – Encapsulamiento

¿Qué modificador permite que un atributo sea accesible
únicamente dentro de su clase, considerando clases
independientes?

- A) public
- B) protected
- C) private ✅
- D) static

### Explicación

private restringe el acceso al atributo.

```java
class Persona {

    private String nombre;

    public String getNombre() {
        return nombre;
    }
}
```

| Modificador | Función |
|-------------|---------|
| public      | Acceso público |
| private     | Acceso privado |
| protected   | Acceso desde el paquete y subclases, según las reglas de Java |
| static      | Pertenece a la clase |

---

## Pregunta 18 – Herencia y polimorfismo

Si Perro extiende Animal y sobrescribe hacerSonido(),
¿qué implementación se ejecuta?

```java
Animal animal = new Perro();

animal.hacerSonido();
```

- A) La de Animal.
- B) La de Perro. ✅
- C) Ambas implementaciones.
- D) Error de compilación.

### Explicación

Java ejecuta el método sobrescrito correspondiente
al tipo real del objeto.

Tipo de referencia: Animal.
Tipo real del objeto: Perro.

Esto se denomina polimorfismo.

---

## Pregunta 19 – Interfaces

¿Qué palabra reservada utiliza una clase para
implementar una interfaz?

- A) extends
- B) abstract
- C) interface
- D) implements ✅

### Explicación

```java
interface Dibujable {

    void dibujar();
}

class Circulo implements Dibujable {

    @Override
    public void dibujar() {
        System.out.println("Circulo");
    }
}
```

- extends: herencia entre clases.
- implements: implementación de interfaces.
- interface: declaración de una interfaz.
- abstract: declaración de clases o métodos abstractos.

---

## Pregunta 20 – Manejo de excepciones

¿Qué imprime el siguiente código?

```java
try {

    int n = Integer.parseInt("abc");
    System.out.print("A");

} catch (NumberFormatException e) {

    System.out.print("B");

} finally {

    System.out.print("C");
}
```

- A) BC ✅
- B) AC
- C) B
- D) ABC

### Explicación

1. Se ejecuta el bloque try.
2. Integer.parseInt("abc") genera una excepción.
3. No se imprime A.
4. Se ejecuta catch y se imprime B.
5. Se ejecuta finally y se imprime C.

Resultado: BC.

---

# Tabla de respuestas correctas

| Pregunta | Respuesta | Tema |
|----------|-----------|------|
| 1  | C | Variables |
| 2  | B | Casting |
| 3  | D | Tipos primitivos |
| 4  | A | División entera |
| 5  | B | Operadores lógicos |
| 6  | C | Switch |
| 7  | D | Acumuladores |
| 8  | A | Arrays |
| 9  | C | Arrays invertidos |
| 10 | B | Matrices |
| 11 | D | Recorrido de matrices |
| 12 | A | Strings |
| 13 | C | Listas |
| 14 | B | Pilas |
| 15 | D | Colas |
| 16 | A | Mapas |
| 17 | C | Encapsulamiento |
| 18 | B | Polimorfismo |
| 19 | D | Interfaces |
| 20 | A | Excepciones |

---

# Mi resultado del simulacro

- Respuestas correctas: 10/20.
- Respuestas incorrectas: 10/20.
- Puntaje obtenido: 20/40.
- Porcentaje: 50%.

## Preguntas que debo reforzar

- [ ] Pregunta 1: Variables y tipos de datos.
- [ ] Pregunta 4: División entre enteros.
- [ ] Pregunta 7: Bucles y acumuladores.
- [ ] Pregunta 8: Índices y excepciones.
- [ ] Pregunta 9: Arrays invertidos.
- [ ] Pregunta 10: Índices de matrices.
- [ ] Pregunta 12: Inmutabilidad de String.
- [ ] Pregunta 16: Mapas y claves.
- [ ] Pregunta 17: Encapsulamiento.
- [ ] Pregunta 20: Try, catch y finally.

---

# Recordatorio rápido para FEIP

| Concepto | Recordatorio |
|----------|-------------|
| Array | length |
| Matriz | matriz[i][j] |
| String | length() |
| List | size() |
| List | add(), get(), set(), remove() |
| Stack | push(), pop(), peek() |
| Queue | offer(), poll(), peek() |
| Map | put(), get(), containsKey() |
| Herencia | extends |
| Interfaces | implements |
| Constructor padre | super() |
| Atributo del objeto | this |
| Sobrescritura | @Override |
| Encapsulamiento | private |
| Abstracción | abstract |
| División entera | 7 / 2 = 3 |
| Casting | (int) 8.9 = 8 |
| Array invertido | array.length - 1 - i |
| Excepciones | try, catch, finally |
| Pila | LIFO |
| Cola FIFO | FIFO |

# Objetivo próximo simulacro

Alcanzar como mínimo 15 respuestas correctas de 20.