# Interfaces en Java — Resumen FEIP

## 1. ¿Qué es una interfaz?

Una interfaz es un contrato que establece qué métodos debe
implementar una clase, sin necesariamente definir cómo funcionan.

Se declara utilizando la palabra reservada `interface`.

```java
public interface Animal {

    void hacerSonido();
}
```

## 2. Implementación de una interfaz

Se utiliza la palabra reservada `implements`.

```java
public class Perro implements Animal {

    @Override
    public void hacerSonido() {
        System.out.println("Guau");
    }
}
```

- `implements`: implementa una interfaz.
- `@Override`: indica que se implementa o sobrescribe un método.
- `public`: obligatorio al implementar un método público.

## 3. Polimorfismo

Una interfaz permite que diferentes clases tengan distintos
comportamientos para un mismo método.

```java
public class Gato implements Animal {

    @Override
    public void hacerSonido() {
        System.out.println("Miau");
    }
}
```

```java
Animal a1 = new Perro();
Animal a2 = new Gato();

a1.hacerSonido();
a2.hacerSonido();
```

Salida:

```text
Guau
Miau
```

El método ejecutado depende del objeto real y no del tipo
de la variable de referencia.

## 4. Características fundamentales

| Pregunta | Respuesta |
|---|---|
| ¿Se puede instanciar una interfaz? | No |
| ¿Tiene constructores? | No |
| ¿Tiene métodos abstractos? | Sí |
| ¿Puede tener constantes? | Sí |
| ¿Puede tener métodos con cuerpo? | Sí |
| ¿Una clase puede implementar varias interfaces? | Sí |
| ¿Una interfaz puede extender otra interfaz? | Sí |
| ¿Permite polimorfismo? | Sí |
| ¿Tiene atributos de instancia? | No |
| ¿Una clase concreta debe implementar los métodos abstractos? | Sí, salvo que ya herede una implementación válida |

## 5. Modificadores implícitos

Los métodos abstractos son automáticamente:

```java
public abstract
```

Estas declaraciones son equivalentes:

```java
void dibujar();

public abstract void dibujar();
```

Las variables de una interfaz son automáticamente:

```java
public static final
```

Por lo tanto, son constantes.

```java
public interface Figura {

    double PI = 3.1416;

    double calcularArea();
}
```

## 6. Tipos de métodos

| Método | Tiene cuerpo | Implementación obligatoria |
|---|---|---|
| abstract | No | Sí, en clases concretas |
| default | Sí | No |
| static | Sí | No |
| private | Sí | No |

### Método default

Proporciona una implementación predeterminada.

```java
public interface Animal {

    void hacerSonido();

    default void dormir() {
        System.out.println("Durmiendo");
    }
}
```

La clase puede utilizar dormir() sin sobrescribirlo.

### Método static

Pertenece a la interfaz.

```java
public interface Calculadora {

    static int sumar(int a, int b) {
        return a + b;
    }
}
```

Se invoca utilizando el nombre de la interfaz.

```java
Calculadora.sumar(5, 3);
```

## 7. Implementar varias interfaces

Java permite implementar múltiples interfaces.

```java
public class Pato implements Volador, Nadador {

    @Override
    public void volar() {
        System.out.println("Volando");
    }

    @Override
    public void nadar() {
        System.out.println("Nadando");
    }
}
```

Una clase también puede extender una clase e implementar
varias interfaces.

```java
public class Pato extends Ave implements Volador, Nadador {
    // Implementaciones correspondientes
}
```

## 8. Herencia entre interfaces

Una interfaz utiliza extends para heredar de otra interfaz.

```java
public interface Animal {

    void comer();
}
```

```java
public interface Mascota extends Animal {

    void jugar();
}
```

Una clase concreta que implemente Mascota deberá disponer
de las implementaciones de comer() y jugar().

## 9. Interfaz vs. clase abstracta

| Característica | Interfaz | Clase abstracta |
|---|---|---|
| Declaración | interface | abstract class |
| Relación con una clase | implements | extends |
| Constructores | No | Sí |
| Atributos de instancia | No | Sí |
| Métodos abstractos | Sí | Sí |
| Métodos concretos | Sí | Sí |
| Instanciación directa | No | No |
| Múltiples por clase | Sí | No |
| Polimorfismo | Sí | Sí |

## 10. Errores frecuentes de examen

### Error 1: Instanciar una interfaz

```java
Animal a = new Animal(); // Error
```

Correcto:

```java
Animal a = new Perro();
```

### Error 2: Utilizar extends en lugar de implements

```java
class Perro extends Animal {
    // Error si Animal es una interfaz
}
```

Correcto:

```java
class Perro implements Animal {

    @Override
    public void hacerSonido() {
        System.out.println("Guau");
    }
}
```

### Error 3: No colocar public

```java
class Perro implements Animal {

    void hacerSonido() { } // Error
}
```

Correcto:

```java
class Perro implements Animal {

    public void hacerSonido() { }
}
```

### Error 4: No implementar un método abstracto

```java
class Perro implements Animal {
    // Error: falta implementar hacerSonido()
}
```

Una clase abstracta puede dejar métodos pendientes.

```java
abstract class Perro implements Animal {
    // Válido
}
```

### Error 5: Modificar una constante

```java
Figura.PI = 5; // Error
```

### Error 6: Confundir @Override con una obligación

La anotación @Override es recomendable, pero no obligatoria.

El método debe respetar la firma y las reglas de
sobrescritura del método original.

## 11. Preguntas típicas de examen

1. ¿Una interfaz puede instanciarse?
   - No.

2. ¿Una interfaz tiene constructores?
   - No.

3. ¿Una clase puede implementar varias interfaces?
   - Sí.

4. ¿Una clase puede extender varias clases?
   - No.

5. ¿Qué palabra utiliza una clase para implementar una interfaz?
   - implements.

6. ¿Qué palabra utiliza una interfaz para heredar de otra?
   - extends.

7. ¿Qué modificadores tienen los métodos abstractos?
   - public abstract.

8. ¿Qué modificadores tienen las constantes?
   - public static final.

9. ¿Qué método tiene una implementación predeterminada?
   - default.

10. ¿Una clase está obligada a sobrescribir un método default?
    - No.

11. ¿Las interfaces permiten polimorfismo?
    - Sí.

12. ¿Una clase abstracta puede implementar una interfaz
    sin implementar todos sus métodos?
    - Sí.

13. ¿Una interfaz puede tener métodos con cuerpo?
    - Sí: default, static y private.

14. ¿Es obligatorio utilizar @Override?
    - No.

15. ¿Se puede modificar una constante de una interfaz?
    - No.

## 12. Reglas de oro para el examen

| Relación | Palabra reservada |
|---|---|
| Clase → Clase | extends |
| Clase → Interfaz | implements |
| Interfaz → Interfaz | extends |

- INTERFAZ = CONTRATO.
- No tiene constructores.
- No se instancia directamente.
- No tiene atributos de instancia.
- Permite polimorfismo.
- Permite implementar múltiples interfaces.
- Métodos abstractos: public abstract.
- Constantes: public static final.
- Métodos default: tienen cuerpo y no es obligatorio
  sobrescribirlos.

## 13. Conceptos de POO

| Concepto | Significado |
|---|---|
| Abstracción | Define qué debe hacerse |
| Encapsulamiento | Protege el estado interno |
| Herencia | Reutiliza y especializa características |
| Polimorfismo | Un mismo contrato, diferentes comportamientos |

Recordar:

La interfaz define QUÉ hacer.
La clase determina CÓMO hacerlo.