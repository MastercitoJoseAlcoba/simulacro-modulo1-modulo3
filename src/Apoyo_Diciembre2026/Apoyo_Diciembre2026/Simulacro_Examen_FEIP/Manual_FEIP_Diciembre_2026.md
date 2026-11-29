# Manual de preparación FEIP — Diciembre 2026

**Java · POO · Colecciones · Matrices · Excepciones**

Material de repaso basado en las preguntas compartidas. Las preguntas no recibidas no se inventan. Las soluciones propuestas no equivalen a una calificación oficial.

## Índice

- [Preguntas teóricas e interpretación de código](#preguntas-teóricas-e-interpretación-de-código)
- [CodeRunner resueltos](#coderunner-resueltos)
- [Preguntas ambiguas](#preguntas-ambiguas)
- [Resumen de métodos y errores frecuentes](#resumen-de-métodos-y-errores-frecuentes)

## Preguntas teóricas e interpretación de código

### Pregunta 1 — Modificador de acceso de una interfaz
¿Qué modificador de acceso es predeterminado para los miembros de una interfaz?

**Respuesta: b. `public`.** Los métodos abstractos son implícitamente `public abstract`; los campos, `public static final`. Desde Java 9 se admiten métodos explícitamente privados.

### Ejercicio entre las preguntas 1 y 5 — Array de objetos
Número exacto no visible en la captura.

```java
Auto[] autos = new Auto[3];
autos[0] = new Auto("Fiat", "Rojo");
autos[1] = new Auto("VW", "Verde");
autos[2] = new Auto("Gold", "Azul");
autos[0] = new Auto("Ford", "Negro");
autos[2] = new Auto("Suzuki", "Gris");
for (Auto a : autos)
    System.out.print(a.getMarca() + " ");
```

**Respuesta: c. `Ford VW Suzuki`.** Las asignaciones a índices ocupados reemplazan referencias.

### Ejercicio entre las preguntas 1 y 5 — Sobrecarga
Número exacto no visible.

```java
class Sumar {
    public void sumar(int a, int b) {
        System.out.println("Entre a int " + (a+b));
    }
    public void sumar(short a, short b) {
        System.out.println("Entre a short " + (a+b));
    }
    public void sumar(byte a, byte b) {
        System.out.println("Entre a byte " + (a+b));
    }
}
```
Llamada: `new Sumar().sumar(10, 10);`

**Respuesta: d. `Entre a int 20`.** Los literales enteros son `int`; los paréntesis fuerzan la suma antes de concatenar.

### Pregunta 5 — Interfaces y clases abstractas
- a. Una clase abstracta puede instanciarse directamente: falso.
- b. Una clase abstracta puede implementar múltiples interfaces: verdadero.
- c. Una interfaz puede contener métodos con implementación predeterminada: verdadero.
- d. Una interfaz puede tener variables miembro con modificadores de acceso: formulación ambigua; puede tener campos `public static final`, no campos de instancia.

**Respuesta sugerida: c.** También b es válida; la clave oficial no se conoce.

### Ejercicio entre las preguntas 5 y 8 — Excepciones
Número exacto no visible.

```java
private static int calcular() {
    int valor = 10;
    try {
        valor++;
        valor += 10;
        valor += Integer.parseInt("el 5");
        valor++;
    } catch (NumberFormatException e) {
        valor += Integer.parseInt("20");
    } finally {
        valor -= 5;
    }
    valor--;
    return valor;
}
```

El `main` imprime `calcular()` dentro de un `try` con `catch(Exception e)`.

| Instrucción | Valor |
|---|---:|
| Inicialización | 10 |
| `valor++` | 11 |
| `valor += 10` | 21 |
| `parseInt("el 5")` | Excepción; permanece 21 |
| Segundo `valor++` | No se ejecuta |
| catch: suma 20 | 41 |
| finally: resta 5 | 36 |
| `valor--` | 35 |

**Salida: `35`.** El catch externo no se ejecuta.

### Pregunta 8 — Operadores y ciclos
```java
int a=10, b=-20, c=50;
a--;
a--;
b++;
for (int i=1; i<5; i++) {
    b++;
}
boolean oper = a+b > 10 || c+b < 10;
int suma = a+b+c;
System.out.println(oper);
System.out.println(suma);
```
`a=8`, `b=-15`, `c=50`. Las dos comparaciones son falsas: `-7 > 10` y `35 < 10`.

**Respuesta: afirmaciones 2 y 4** (suma 43 y se imprime false).

```text
false
43
```

### Pregunta 9 — Interfaz Vehiculo
```java
public interface Vehiculo {
    void acelerar();
    void frenar();
    default void describir() {
        System.out.println("Yo soy un vehículo.");
    }
}
```
**Respuesta: a. 1, 4, 6.** Está bien definida; una clase usa `implements`; una clase concreta debe implementar los métodos abstractos pendientes. No se instancia directamente una interfaz. `default` no requiere redefinición.

### Pregunta 10 — Métodos sin implementación
Opciones: herencia, clase abstracta, sobrecarga, interfaz.

**Sugerida: d. Interfaz.** También b es técnicamente válida: una clase abstracta admite métodos abstractos.

### Pregunta 11 — Clase abstracta frente a interfaz
**Sugerida: a, según una definición anterior a Java 8.** Ninguna opción es completamente correcta en Java moderno: ambas admiten métodos implementados y ninguna se instancia directamente. Una clase abstracta sí puede tener constructores y atributos de instancia; una interfaz no.

### Pregunta 12 — Tipo común para diferentes objetos
**Respuesta: a. Polimorfismo.** Ejemplo: `Animal a = new Perro();` y `Animal b = new Gato();`. El método sobrescrito se selecciona según el objeto real.

### Pregunta 14 — Excepciones personalizadas
**Respuesta: c.** Permiten crear tipos específicos de errores y manejarlos de manera personalizada. No requieren siempre `try-catch` ni declaración `throws`; pueden extender `Exception` o `RuntimeException`.

### Pregunta 15 — Métodos de interfaces
**Respuesta sugerida: c.** La obligación de implementar métodos corresponde a los métodos abstractos pendientes de una clase concreta. Los métodos `default`, `static` y `private` no requieren implementación en ella. La palabra «siempre» hace imprecisa la opción.

### Ejercicio entre las preguntas 15 y 18 — LinkedList
Número exacto no visible.

```java
List<String> nombres = new LinkedList<>();
nombres.add("Gonzalo");
nombres.add("Ariel");
nombres.set(0,"Blanca");
nombres.add("Hector");
nombres.add("Pablo");
nombres.add("Daniel");
nombres.remove(2);
nombres.set(2,"Juan");
Collections.sort(nombres);
Collections.reverse(nombres);
nombres.add("Ernesto");
nombres.add(3,"Nair");
System.out.println(nombres);
```

| Operación | Lista |
|---|---|
| Primeras dos inserciones | Gonzalo, Ariel |
| set(0) | Blanca, Ariel |
| Tres inserciones | Blanca, Ariel, Hector, Pablo, Daniel |
| remove(2) | Blanca, Ariel, Pablo, Daniel |
| set(2) | Blanca, Ariel, Juan, Daniel |
| sort | Ariel, Blanca, Daniel, Juan |
| reverse | Juan, Daniel, Blanca, Ariel |
| add Ernesto | Juan, Daniel, Blanca, Ariel, Ernesto |
| add(3, Nair) | Juan, Daniel, Blanca, Nair, Ariel, Ernesto |

**Respuesta: c. `[Juan, Daniel, Blanca, Nair, Ariel, Ernesto]`.** `set` reemplaza; `add(indice, elemento)` inserta y desplaza.

### Pregunta 20 (numeración inferida) — Switch sin break
```java
for (int i=4; i>0; i--) {
    switch(i-1) {
        case 0: System.out.print("A-"); break;
        case 1: System.out.print("B-");
        case 2: System.out.print("C-"); break;
        default: System.out.print("D-");
    }
}
```
| i | i-1 | Salida parcial |
|---:|---:|---|
| 4 | 3 | D- |
| 3 | 2 | C- |
| 2 | 1 | B-C- |
| 1 | 0 | A- |

**Respuesta: a. `D-C-B-C-A-`.** Sin `break`, se continúa al caso siguiente (fall-through).

### Pregunta 21 — throw
**Respuesta: a.** Lanza explícitamente una excepción: `throw new IllegalArgumentException("Edad inválida");`. También se puede lanzar un objeto de excepción ya creado.

### Pregunta 23 — Método sin retorno
**Respuesta: d. `void`.** Puede utilizar `return;` sin valor, pero no `return valor;`.

### Pregunta 25 (numeración inferida) — Ordenamiento defectuoso
```java
int[] numeros = {2,35,10,8};
int n = numeros.length;
for (int i=0; i<n-1; i++) {
    for (int j=0; j<n-i-1; j++) {
        if (numeros[j] > numeros[j+1]) {
            numeros[j] = numeros[j+1];
            numeros[j+1] = numeros[j];
        }
    }
}
System.out.println(java.util.Arrays.toString(numeros));
```
**Respuesta: c. `[2, 8, 8, 8]`.** Se pierde el primer valor al sobrescribirlo. Evolución: `[2,35,10,8]` → `[2,10,10,8]` → `[2,10,8,8]` → `[2,8,8,8]`.

Intercambio correcto:
```java
int temp = numeros[j];
numeros[j] = numeros[j+1];
numeros[j+1] = temp;
```

### Pregunta 26 — Desventaja de la herencia
**Respuesta: d. Posible violación del encapsulamiento.** Puede aumentar el acoplamiento; no implica acceso directo a miembros privados.

### Pregunta 27 — Mismo nombre, distintos parámetros
**Respuesta: a. Sobrecarga.** El tipo de retorno por sí solo no permite sobrecargar.

### Pregunta 28 — Filtrado de personas
```java
public static void buscoPersonas(LinkedList<Persona> cli, int edad) {
    for (Persona p : cli)
        if (p.edad < edad)
            System.out.println(p);
}
```
**Respuesta sugerida: a.** Imprime personas menores que la edad recibida por parámetro. La opción c usa «argumento» y describe esencialmente la misma operación. Se presupone acceso válido a `p.edad`.

### Pregunta 29 — Map
**Respuesta: d.** Estructura de asociaciones clave-valor. Las claves son únicas; los valores pueden repetirse.

### Pregunta 30 — Objeto
**Respuesta: b. Una instancia de una clase.**

### Pregunta 31 — Clase abstracta
**Respuesta: d. No se puede instanciar directamente.** Puede tener atributos, constructores y métodos concretos o abstractos.

### Pregunta 32 — List
**Respuesta: c. Puede cambiar de tamaño dinámicamente.** Esto aplica a implementaciones modificables como `ArrayList` y `LinkedList`. Admite acceso por índice y duplicados.

### Pregunta 34 — Array
**Respuesta: c. Los elementos deben ser compatibles con el tipo declarado.** Tiene tamaño fijo e índices desde cero. Un array de referencias puede contener objetos de subclases compatibles.

### Pregunta 35 — Excepciones: identificar la afirmación incorrecta
**Sugerida: a.** Las RuntimeException no necesitan declararse. También d es falsa: no todas las excepciones necesitan capturarse o declararse. b es correcta; c describe la familia de RuntimeException (incluyendo la propia clase).

### Pregunta 36 (numeración inferida) — instanceof
```java
Vehiculo vehiculo = new Vehiculo();
Vehiculo auto = new Auto();
Vehiculo moto = new Moto();
```
| Expresión | Resultado |
|---|---|
| vehiculo instanceof Vehiculo | true |
| vehiculo instanceof Auto | false |
| vehiculo instanceof Moto | false |
| auto instanceof Vehiculo | true |
| auto instanceof Moto | false |
| moto instanceof Vehiculo | true |

**Respuesta: b. `true - false - false - true - false - true -`**. Comprueba el tipo real del objeto.

### Pregunta 37 — Heredar atributos y métodos
**Respuesta: d. Herencia (`extends`).**

### Pregunta 38 (numeración inferida) — Stack
```java
Stack<String> nombres = new Stack<>();
nombres.push("Antonio");
nombres.push("Carmen");
nombres.push("Mariana");
nombres.push("Dante");
nombres.pop();
nombres.pop();
nombres.push("Oscar");
System.out.println(nombres);
```
**Respuesta: b. `[Antonio, Carmen, Oscar]`.** Se eliminan Dante y Mariana, en ese orden. Stack utiliza LIFO y su representación imprime de base a tope.

### Pregunta 40 — Sobrecarga
**Respuesta: d. Sobrecarga.** Mismo nombre y diferentes tipos o número de parámetros. Es el mismo concepto de la pregunta 27.

## CodeRunner resueltos

### Pregunta 18 — Operaciones con matrices (6 puntos)
El enunciado pide `OperacionesConArray`, pero las pruebas instancian `OperacionesConMatrices`. Debe sumar elementos, sumar dos matrices e imprimirlas. Las pruebas esperan tabulaciones incluso después del último elemento de cada fila.

```java
public class OperacionesConMatrices {
    public int sumaElementosMatriz(int[][] matriz) {
        int suma = 0;
        for (int i=0; i<matriz.length; i++) {
            for (int j=0; j<matriz[i].length; j++) {
                suma += matriz[i][j];
            }
        }
        return suma;
    }

    public int[][] sumarMatrices(int[][] m1, int[][] m2) {
        int[][] resultado = new int[m1.length][];
        for (int i=0; i<m1.length; i++) {
            resultado[i] = new int[m1[i].length];
            for (int j=0; j<m1[i].length; j++) {
                resultado[i][j] = m1[i][j] + m2[i][j];
            }
        }
        return resultado;
    }

    public void imprimirMatriz(int[][] matriz) {
        for (int i=0; i<matriz.length; i++) {
            for (int j=0; j<matriz[i].length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
```

Se presupone que las matrices a sumar tienen dimensiones compatibles. La solución usa filas asignadas individualmente para admitir también matrices vacías y filas irregulares compatibles.

**Pruebas compartidas:** suma de 1 a 9 = 45; negativos = -45; vacía = 0; `{{5}}` = 5; mixta = -5; suma de matrices `{{1,2},{3,4}}` y `{{5,6},{7,8}}` = `{{6,8},{10,12}}`; negativos = `{{-6,-8},{-10,-12}}`; `{{5}} + {{10}} = {{15}}`. Los ocho resultados matemáticos observados eran correctos; la corrección de tabulaciones no fue confirmada con otra ejecución.

### Pregunta 19 — Empleado, Gerente y Desarrollador (6 puntos)
Empleado tiene nombre, apellido y salario; Gerente añade departamento y bono 10%; Desarrollador añade bono 20%. Se proponen constructores parametrizados y salario `double`.

```java
class Empleado {
    private String nombre;
    private String apellido;
    private double salario;

    public Empleado(String nombre, String apellido, double salario) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.salario = salario;
    }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public double getSalario() { return salario; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setSalario(double salario) { this.salario = salario; }
    public double calcularSalario() { return salario; }
}

class Gerente extends Empleado {
    private String departamento;
    public Gerente(String nombre, String apellido, double salario, String departamento) {
        super(nombre, apellido, salario);
        this.departamento = departamento;
    }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    @Override
    public double calcularSalario() {
        return super.calcularSalario() + super.calcularSalario() * 0.10;
    }
}

class Desarrollador extends Empleado {
    public Desarrollador(String nombre, String apellido, double salario) {
        super(nombre, apellido, salario);
    }
    @Override
    public double calcularSalario() {
        return super.calcularSalario() + super.calcularSalario() * 0.20;
    }
}
```

Ejemplo: salario base 50000, gerente 55000, desarrollador 60000. Verificar firmas con las pruebas.

### Pregunta 22 — Figura y polimorfismo (6 puntos)
Se conserva el código base compartido y se completa únicamente `mostrarDatos`. El atributo `tipo` ya permite identificar la figura.

```java
abstract class Figura {
    String tipo;
    public Figura(String tipo) { this.tipo = tipo; }
    public abstract double calcularArea();
}

class Rectangulo extends Figura {
    private double lado1;
    private double lado2;
    public Rectangulo(double lado1, double lado2) {
        super("Rectangulo");
        this.lado1 = lado1;
        this.lado2 = lado2;
    }
    @Override
    public double calcularArea() { return lado1 * lado2; }
}

class Circulo extends Figura {
    private double radio;
    public Circulo(double radio) {
        super("Circulo");
        this.radio = radio;
    }
    @Override
    public double calcularArea() { return Math.PI * Math.pow(radio, 2); }
}

class Triangulo extends Figura {
    private double base;
    private double altura;
    public Triangulo(double base, double altura) {
        super("Triangulo");
        this.base = base;
        this.altura = altura;
    }
    @Override
    public double calcularArea() { return base * altura / 2; }
}

class Mostrar {
    public static void mostrarDatos(java.util.List<Figura> figuras) {
        double suma = 0;
        for (Figura figura : figuras) {
            System.out.println(figura.tipo);
            suma += figura.calcularArea();
        }
        System.out.println(suma);
    }
}
```
El formato exacto de la línea final no se conoce. `figura.calcularArea()` realiza despacho polimórfico.

### Pregunta 24 — Libro (6 puntos)
Atributos: titulo, autor, anioPublicacion, isbn, estaDisponible. Constructor completo y métodos de impresión.

```java
public class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private String isbn;
    private boolean estaDisponible;

    public Libro(String titulo, String autor, int anioPublicacion,
                 String isbn, boolean estaDisponible) {
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.isbn = isbn;
        this.estaDisponible = estaDisponible;
    }

    public void mostrarInformacion() {
        System.out.println(titulo);
        System.out.println(autor);
        System.out.println(anioPublicacion);
        System.out.println(isbn);
        System.out.println(estaDisponible);
    }

    public void estaDisponible() {
        if (estaDisponible) {
            System.out.println("Esta disponible.");
        } else {
            System.out.println("No está disponible.");
        }
    }
}
```
Los mensajes y etiquetas exactos no están especificados en la captura. La captura indica «Correcta», pero no contiene el código entregado ni las pruebas.

### Pregunta 33 — CRUD de productos mediante HashMap (6 puntos)
El enunciado indica que existe una interfaz y una clase que la implementa. No se recibió el código base; por lo tanto, este ejemplo es orientativo y no reproduce las firmas oficiales.

```java
import java.util.HashMap;
import java.util.Map;

class Producto {
    private String nombre;
    public Producto(String nombre) { this.nombre = nombre; }
    public String getNombre() { return nombre; }
    @Override
    public String toString() { return nombre; }
}

interface CRUDProductos {
    void agregar(int clave, Producto producto);
    Producto consultar(int clave);
    void actualizar(int clave, Producto producto);
    void eliminar(int clave);
    void listar();
}

class GestionProductos implements CRUDProductos {
    private Map<Integer, Producto> productos = new HashMap<>();
    @Override
    public void agregar(int clave, Producto producto) {
        productos.put(clave, producto);
    }
    @Override
    public Producto consultar(int clave) {
        return productos.get(clave);
    }
    @Override
    public void actualizar(int clave, Producto producto) {
        if (productos.containsKey(clave)) {
            productos.put(clave, producto);
        }
    }
    @Override
    public void eliminar(int clave) {
        productos.remove(clave);
    }
    @Override
    public void listar() {
        for (Integer clave : productos.keySet()) {
            System.out.println(clave + ": " + productos.get(clave));
        }
    }
}
```
`HashMap` no garantiza orden de iteración. Los requisitos sobre claves duplicadas, ausentes y mensajes deben obtenerse del código base original.

### Pregunta 39 — Rectangulo (6 puntos)
```java
public class Rectangulo {
    private double base;
    private double altura;
    public Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }
    public double calcularArea() {
        return base * altura;
    }
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }
}
```
Ejemplo: base 8, altura 4: área 32, perímetro 24. No confundir el producto con la suma. No requiere main.

## Preguntas ambiguas

| Pregunta | Respuesta sugerida | Observación |
|---|---|---|
| 5 | c | b también es verdadera. |
| 10 | d | b también admite métodos abstractos. |
| 11 | a | Definición anterior a Java 8; ninguna opción es plenamente correcta. |
| 15 | c | Solo aplica a métodos abstractos pendientes en clases concretas. |
| 28 | a | c describe la misma operación con otra terminología. |
| 35 | a | d también es falsa. |

Las respuestas sugeridas no son claves oficiales verificadas.

## Resumen de métodos y errores frecuentes

| Concepto | Regla |
|---|---|
| Herencia | `extends` |
| Interfaz | `implements` desde una clase |
| Sobrecarga | Mismo nombre, parámetros diferentes |
| Sobreescritura | `@Override`, redefinir método heredado |
| Polimorfismo | Referencia común, comportamiento del objeto real |
| Abstracción | Clase abstracta no instanciable directamente |
| Array | `length`, índice desde 0, tamaño fijo |
| List | `size()`, `get(i)`, `set(i,v)`, `add(v)`, `remove(i)` |
| Stack | `push`, `pop`, `peek`, LIFO |
| Queue | `offer`, `poll`, `peek`, FIFO en una cola ordinaria |
| Map | `put`, `get`, `remove`, `containsKey`, `keySet`, `values` |
| Set | No admite duplicados |
| Checked | Capturar o declarar si se propaga |
| Unchecked | No requiere captura ni declaración |
| throw | Lanza una excepción |
| throws | Declara posibles excepciones |
| finally | Finalización en flujo normal, con o sin excepción |

### Lista de comprobación antes de entregar

- [ ] Nombre de clase y firma idénticos a las pruebas.
- [ ] Tipo de retorno correcto, incluido `void`.
- [ ] `return` fuera del ciclo cuando se requiere procesar todos los elementos.
- [ ] Diferenciar `length`, `length()` y `size()`.
- [ ] Revisar límites de índices y matrices.
- [ ] Diferenciar `set` (reemplazo) de `add` (inserción).
- [ ] Guardar el valor temporal al intercambiar elementos.
- [ ] Leer las negaciones: «incorrecta», «falsa», «no puede».
- [ ] Revisar `break`, `i-1`, `i++`, `i--`, operadores `&&` y `||`.
- [ ] Copiar exactamente mensajes, tabulaciones y saltos de línea esperados.
- [ ] No agregar `main` cuando el CodeRunner lo proporciona.
- [ ] Ejecutar todas las pruebas antes de dar por correcta la solución.

### Cobertura

Se incluyen 33 ejercicios visibles compartidos en el chat, con numeración confirmada cuando aparece en la captura y señalada como inferida o desconocida en caso contrario. No se puede reconstruir íntegramente el cuestionario de 40 preguntas. Los fragmentos Java de distintos ejercicios deben compilarse por separado; algunos presuponen clases o importaciones suministradas por el enunciado. No se han ejecutado los CodeRunner oficiales.
