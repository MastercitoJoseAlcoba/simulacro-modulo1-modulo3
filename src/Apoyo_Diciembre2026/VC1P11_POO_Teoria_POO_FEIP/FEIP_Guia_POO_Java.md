# ☕ Guía de POO en Java — FEIP 2026

> **Herencia · Polimorfismo · Interfaces · Clases abstractas**
>
> Material de repaso teórico y práctico para el examen.

## Índice

1. [Herencia](#1-herencia)
2. [Polimorfismo](#2-polimorfismo)
3. [Interfaces](#3-interfaces)
4. [Clases abstractas y cuadro comparativo](#4-clases-abstractas-y-cuadro-comparativo)
5. [Palabras clave](#5-palabras-clave)
6. [Simulacro teórico](#6-simulacro-teórico)

---

## 1. Herencia

La **herencia** permite reutilizar y especializar el comportamiento de una clase existente. Una subclase puede agregar sus propios miembros o sobrescribir métodos heredados.

```mermaid
classDiagram
    Animal <|-- Perro
    Animal <|-- Gato
    class Animal {
        +hacerSonido() void
    }
    class Perro {
        +hacerSonido() void
    }
    class Gato {
        +hacerSonido() void
    }
```

### Ejemplo en Java

```java
class Animal {
    public void hacerSonido() {
        System.out.println("Sonido animal");
    }
}

class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Guau");
    }
}

class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Miau");
    }
}
```

| Elemento | Función |
|---|---|
| `extends` | Establece la relación de herencia. |
| `super(...)` | Llama al constructor de la clase padre. |
| `super.metodo()` | Invoca un método accesible de la clase padre. |
| `@Override` | Verifica que un método sobrescribe o implementa otro. |

> [!IMPORTANT]
> Java permite extender directamente una sola clase. Los constructores no se heredan y los miembros `private` no son accesibles directamente desde la subclase.

---

## 2. Polimorfismo

El **polimorfismo** permite utilizar una referencia de una superclase o interfaz para representar objetos de distintos tipos concretos. Cuando se invoca un método de instancia sobrescrito, Java ejecuta la implementación correspondiente al objeto real.

```java
Animal a1 = new Perro();
Animal a2 = new Gato();

a1.hacerSonido();
a2.hacerSonido();
```

**Salida:**

```text
Guau
Miau
```

```mermaid
flowchart TD
    A[Animal a1 = new Perro] --> B[hacerSonido]
    C[Animal a2 = new Gato] --> D[hacerSonido]
    B --> E[Guau]
    D --> F[Miau]
```

### Sobrecarga — Overloading

Mismo nombre de método, diferente lista de parámetros. La selección de la firma se realiza en tiempo de compilación.

```java
public int sumar(int a, int b) {
    return a + b;
}

public double sumar(double a, double b) {
    return a + b;
}
```

### Sobrescritura — Overriding

Una subclase redefine un método de instancia heredado con la misma firma y un tipo de retorno compatible. La implementación se selecciona en tiempo de ejecución.

```java
@Override
public void hacerSonido() {
    System.out.println("Guau");
}
```

| Característica | Sobrecarga | Sobrescritura |
|---|---|---|
| Nombre | Igual | Igual |
| Parámetros | Diferentes | Iguales |
| Resolución | Compilación | Ejecución (despacho dinámico) |
| Requiere herencia | No | Sí, o implementación de interfaz |

> [!WARNING]
> Cambiar únicamente el tipo de retorno no permite sobrecargar un método. Los métodos `static` no participan del despacho polimórfico de instancia.

---

## 3. Interfaces

Una **interfaz** establece un contrato común. Una clase concreta que la implementa debe proporcionar las implementaciones de sus métodos abstractos, salvo que ya las herede.

```mermaid
classDiagram
    class Dibujable {
        <<interface>>
        +dibujar() void
    }
    Dibujable <|.. Circulo
    Dibujable <|.. Cuadrado
```

### Ejemplo en Java

```java
interface Dibujable {
    void dibujar();
}

class Circulo implements Dibujable {
    @Override
    public void dibujar() {
        System.out.println("Dibujando circulo");
    }
}

class Cuadrado implements Dibujable {
    @Override
    public void dibujar() {
        System.out.println("Dibujando cuadrado");
    }
}
```

### Polimorfismo con interfaces

```java
Dibujable d1 = new Circulo();
Dibujable d2 = new Cuadrado();

d1.dibujar();
d2.dibujar();
```

**Salida:**

```text
Dibujando circulo
Dibujando cuadrado
```

> [!IMPORTANT]
> Los métodos abstractos de una interfaz son implícitamente `public abstract`. Sus campos son `public static final`. Una clase puede implementar varias interfaces, pero no se puede instanciar directamente una interfaz.

---

## 4. Clases abstractas y cuadro comparativo

Una clase abstracta puede contener atributos de instancia, constructores, métodos abstractos y métodos concretos. No se puede instanciar directamente.

| Característica | Clase abstracta | Interfaz |
|---|---|---|
| Declaración | `abstract class` | `interface` |
| Uso desde una clase | `extends` | `implements` |
| Constructor | Sí | No |
| Instanciación directa | No | No |
| Atributos de instancia | Sí | No |
| Métodos abstractos | Sí | Sí |
| Métodos con cuerpo | Sí | `default`, `static`, `private` |
| Cantidad por clase | Una superclase directa | Varias interfaces |

---

## 5. Palabras clave

| Elemento | Función |
|---|---|
| `extends` | Heredar una clase o extender interfaces. |
| `implements` | Implementar una o varias interfaces. |
| `super` | Acceder a miembros accesibles o constructores de la superclase. |
| `this` | Referenciar el objeto actual. |
| `abstract` | Declarar una clase o método abstracto. |
| `@Override` | Comprobar una sobrescritura o implementación. |
| `final` | Restringir reasignación, sobrescritura o herencia según su uso. |

> [!TIP]
> **Herencia:** reutilizar y especializar.  
> **Polimorfismo:** un mismo tipo de referencia, distintos comportamientos.  
> **Interfaz:** establecer un contrato.  
> **Abstracción:** definir lo esencial.

---

## 6. Simulacro teórico

Marcá una respuesta por pregunta y comprobá tus resultados al final.

### Pregunta 1

¿Qué palabra reservada permite heredar de una clase?

- [ ] A) `implements`
- [ ] B) `extends`
- [ ] C) `abstract`

### Pregunta 2

¿Una clase puede implementar varias interfaces?

- [ ] A) Sí
- [ ] B) No

### Pregunta 3

¿Qué representa `@Override` en una subclase que redefine un método heredado?

- [ ] A) Sobrecarga
- [ ] B) Encapsulamiento
- [ ] C) Sobrescritura

### Pregunta 4

¿Se puede instanciar directamente una clase abstracta?

- [ ] A) Sí
- [ ] B) No

### Pregunta 5

¿Qué concepto ilustra `Animal a = new Perro();`?

- [ ] A) Encapsulamiento
- [ ] B) Polimorfismo
- [ ] C) Sobrecarga

### Pregunta 6

¿Qué modificadores tiene implícitamente un método abstracto de interfaz?

- [ ] A) `private static`
- [ ] B) `protected final`
- [ ] C) `public abstract`

### Pregunta 7

¿Cuándo se resuelve la sobrecarga de métodos?

- [ ] A) En compilación
- [ ] B) En ejecución

### Pregunta 8

¿Una interfaz puede tener constructor?

- [ ] A) Sí
- [ ] B) No

<details>
<summary><strong>Ver respuestas correctas</strong></summary>

| Pregunta | Respuesta | Explicación |
|---|---|---|
| 1 | B | `extends` establece la herencia. |
| 2 | A | Una clase puede implementar múltiples interfaces. |
| 3 | C | `@Override` verifica la sobrescritura. |
| 4 | B | Se necesita una subclase concreta para instanciar. |
| 5 | B | Una referencia Animal representa un objeto Perro. |
| 6 | C | Los métodos abstractos de interfaz son `public abstract`. |
| 7 | A | La firma sobrecargada se selecciona en compilación. |
| 8 | B | Las interfaces no poseen constructores. |

**Puntaje:** ____ / 8

</details>

---

### Práctica de lápiz y papel

Explicá por qué `Animal a = new Perro();` es válido y qué método se ejecuta al llamar a `a.hacerSonido()`. Después escribí el ejemplo de `Dibujable` sin copiar, razonando cada línea.

**FEIP 2026 — Java, paso a paso.**
