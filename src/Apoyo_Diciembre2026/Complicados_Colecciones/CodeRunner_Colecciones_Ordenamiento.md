# CodeRunner – Colecciones y ordenamiento

## Ejercicio 01 – OrdenarBurbuja

### Enunciado

Crear una clase llamada OrdenarBurbuja que implemente
un método estático llamado ordenarBurbuja.

El método recibe un array de números enteros y devuelve
un nuevo array ordenado de menor a mayor utilizando
el algoritmo de ordenamiento burbuja (Bubble Sort).

### Firma del método

public static int[] ordenarBurbuja(int[] numeros)

### Requisitos

- No modificar el array original.
- Crear una copia utilizando clone().
- Utilizar dos bucles for anidados.
- Comparar elementos consecutivos.
- Intercambiar los elementos cuando corresponda.
- No utilizar Arrays.sort().
- Retornar el array ordenado.

### Ejemplo 1

Entrada: [5, 3, 8, 1, 2]
Salida: [1, 2, 3, 5, 8]

### Ejemplo 2

Entrada: [9, 4, 7, 2]
Salida: [2, 4, 7, 9]

### Ejemplo 3

Entrada: []
Salida: []

---

## Ejercicio 02 – ObtenerParesDuplicados

### Enunciado

Crear una clase llamada ObtenerParesDuplicados que
implemente un método estático llamado obtenerParesDuplicados.

El método recibe una lista de números enteros y devuelve
una nueva lista que contiene únicamente los números
pares multiplicados por dos.

### Firma del método

public static List<Integer> obtenerParesDuplicados(List<Integer> numeros)

### Requisitos

- Utilizar ArrayList.
- Recorrer la lista original.
- Identificar los números pares.
- Multiplicar cada número par por dos.
- Conservar el orden original.
- No modificar la lista recibida.
- Retornar la nueva lista.

### Ejemplo 1

Entrada: [1, 2, 3, 4, 5, 6]
Salida: [4, 8, 12]

### Ejemplo 2

Entrada: [10, 7, 8, 3, 2]
Salida: [20, 16, 4]

### Ejemplo 3

Entrada: [1, 3, 5, 7]
Salida: []

---

## Ejercicio 03 – ContarFrecuencias

### Enunciado

Crear una clase llamada ContarFrecuencias que implemente
un método estático llamado contarFrecuencias.

El método recibe una lista de palabras y devuelve un mapa
que indica cuántas veces aparece cada palabra.

Cada clave representa una palabra y cada valor representa
la cantidad de veces que aparece en la lista.

### Firma del método

public static Map<String, Integer> contarFrecuencias(List<String> palabras)

### Requisitos

- Utilizar Map<String, Integer>.
- Implementar el mapa mediante LinkedHashMap.
- Conservar el orden de primera aparición.
- Si una palabra no existe, agregarla con valor 1.
- Si una palabra ya existe, incrementar su frecuencia.
- Retornar el mapa resultante.

### Ejemplo 1

Entrada: [Java, SQL, Java, Python, Java]
Salida: {Java=3, SQL=1, Python=1}

### Ejemplo 2

Entrada: [Ana, Pedro, Ana, Pedro, Juan]
Salida: {Ana=2, Pedro=2, Juan=1}

### Ejemplo 3

Entrada: []
Salida: {}

---

## Ejercicio 04 – AtenderClientes

### Enunciado

Crear una clase llamada AtenderClientes que implemente
un método estático llamado atenderClientes.

Una empresa dispone de una cola de clientes que esperan
ser atendidos.

El método recibe una cola de nombres de clientes y un
número entero que indica la cantidad de clientes que
deben ser atendidos.

Debe retirar los clientes respetando el orden de llegada
y devolver una lista con los nombres de los clientes
atendidos.

### Firma del método

public static List<String> atenderClientes(Queue<String> cola, int cantidad)

### Requisitos

- Utilizar Queue<String>.
- Crear una nueva lista mediante ArrayList.
- Respetar el principio FIFO.
- Retirar los clientes atendidos de la cola original.
- No superar la cantidad solicitada.
- Finalizar si la cola queda vacía.
- Retornar la lista de clientes atendidos.

### Ejemplo 1

Cola original: [Ana, Pedro, Maria, Juan, Luis]
Cantidad: 3

Resultado: [Ana, Pedro, Maria]
Cola restante: [Juan, Luis]

### Ejemplo 2

Cola original: [Ana, Pedro]
Cantidad: 5

Resultado: [Ana, Pedro]
Cola restante: []

### Ejemplo 3

Cola original: [Ana, Pedro, Juan]
Cantidad: 0

Resultado: []
Cola restante: [Ana, Pedro, Juan]

---

## Importante

No implementar el método main.
Las pruebas serán realizadas automáticamente.