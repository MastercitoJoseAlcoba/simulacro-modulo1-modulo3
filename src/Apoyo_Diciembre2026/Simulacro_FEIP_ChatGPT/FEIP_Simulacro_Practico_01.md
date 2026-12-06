# Simulacro práctico FEIP – Java

## Información general

- Cantidad de ejercicios: 5.
- Puntaje máximo: 60 puntos.
- Valor por ejercicio: 12 puntos.
- Tiempo recomendado: 90 minutos.
- No desarrollar el método main.

---

## CodeRunner 1 – Arrays: invertir y transformar

### Enunciado

Implementar un método que reciba un array de números
enteros y retorne un nuevo array en orden inverso,
aplicando las siguientes transformaciones.

### Condiciones

- Los números negativos se convierten en positivos.
- Los números positivos pares se multiplican por 2.
- Los números positivos impares se multiplican por 3.
- El cero permanece igual.
- No modificar el array original.
- Si recibe null, retornar null.
- Si recibe un array vacío, retornar un array vacío.

### Ejemplo

Entrada:

```java
int[] numeros = {4, -3, 7, 0, 2};
```

Salida esperada:

```text
[4, 0, 21, 3, 8]
```

### Código a completar

```java
public int[] transformarInvertido(int[] numeros) {

    // Completar código

}
```

---

## CodeRunner 2 – Matrices: columna con mayor suma

### Enunciado

Implementar un método que reciba una matriz rectangular
de números enteros y retorne el índice de la columna
cuyos elementos tengan la mayor suma.

### Condiciones

- Sumar todos los elementos de cada columna.
- Retornar el índice de la columna con mayor suma.
- En caso de empate, retornar el índice de la primera
  columna que tenga la mayor suma.
- Si la matriz es nula, está vacía o no tiene columnas,
  retornar -1.
- No modificar la matriz original.
- Considerar que la matriz puede contener valores
  negativos.

### Ejemplo

Entrada:

```java
int[][] matriz = {
    {3, 8, 2},
    {4, 5, 1},
    {2, 6, 7}
};
```

Representación:

| Fila   | Columna 0 | Columna 1 | Columna 2 |
|--------|-----------|-----------|-----------|
| Fila 0 | 3         | 8         | 2         |
| Fila 1 | 4         | 5         | 1         |
| Fila 2 | 2         | 6         | 7         |
| Suma   | 9         | 19        | 10        |

Salida esperada:

```text
1
```

### Código a completar

```java
public int columnaMayorSuma(int[][] matriz) {

    // Completar código

}
```

---

## CodeRunner 3 – Listas: filtrar y duplicar

### Enunciado

Implementar un método que reciba una lista de números
enteros y retorne una nueva lista aplicando las
transformaciones indicadas.

### Condiciones

- Ignorar los números negativos.
- Ignorar el cero.
- Agregar dos veces cada número par positivo.
- Agregar una sola vez cada número impar positivo.
- Mantener el orden original de los elementos.
- No modificar la lista recibida.
- Si la lista está vacía, retornar una lista vacía.

### Ejemplo

Entrada:

```java
List<Integer> numeros = Arrays.asList(3, -2, 4, 0, 7, 6);
```

Salida esperada:

```text
[3, 4, 4, 7, 6, 6]
```

### Código a completar

```java
import java.util.List;
import java.util.ArrayList;

public class Solucion {

    public List<Integer> procesarLista(List<Integer> numeros) {

        // Completar código

    }
}
```

---

## CodeRunner 4 – Pilas: extraer números pares

### Enunciado

Implementar un método que reciba una pila de números
enteros y retorne una lista con los números pares
extraídos de la pila.

### Condiciones

- Extraer todos los elementos de la pila.
- Respetar el orden LIFO (Last In, First Out).
- Agregar únicamente los números pares a la lista.
- Descartar los números impares.
- Al finalizar, la pila original debe quedar vacía.
- Retornar la lista resultante.
- Resolver utilizando un for tradicional, sin while.

### Ejemplo

Pila inicial:

```text
       TOPE
      +-----+
      |  8  |
      +-----+
      |  3  |
      +-----+
      |  6  |
      +-----+
      |  5  |
      +-----+
      |  2  |
      +-----+
       BASE
```

Carga de la pila:

```java
Stack<Integer> pila = new Stack<>();

pila.push(2);
pila.push(5);
pila.push(6);
pila.push(3);
pila.push(8);
```

Salida esperada:

```text
[8, 6, 2]
```

Estado final de la pila:

```text
[]
```

### Código a completar

```java
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

public class Solucion {

    public List<Integer> extraerPares(Stack<Integer> pila) {

        // Completar código

    }
}
```

---

## CodeRunner 5 – POO: herencia y polimorfismo

### Enunciado

Crear una clase abstracta llamada Trabajador y dos
clases hijas llamadas Supervisor y Tecnico.

Cada trabajador tendrá un salario base y una forma
diferente de calcular su salario final.

### Clase abstracta Trabajador

Debe contener:

- Un atributo privado double salarioBase.
- Un constructor que reciba el salario base.
- Un método público getSalarioBase().
- Un método abstracto público calcularSalario(),
  que retorne un double.

### Clase Supervisor

Debe cumplir las siguientes condiciones:

- Heredar de la clase Trabajador.
- Tener un constructor que reciba el salario base.
- Sobrescribir el método calcularSalario().
- Retornar el salario base más una bonificación del 15 %.

### Clase Tecnico

Debe cumplir las siguientes condiciones:

- Heredar de la clase Trabajador.
- Tener un constructor que reciba el salario base.
- Sobrescribir el método calcularSalario().
- Retornar el salario base más una bonificación del 10 %.

### Diagrama de clases

```text
           Trabajador
           (abstract)
    +-----------------------+
    | - salarioBase: double |
    +-----------------------+
    | + getSalarioBase()    |
    | + calcularSalario()   |
    +-----------------------+
                |
        +-------+-------+
        |               |
    Supervisor       Tecnico
        |               |
    Bono 15 %       Bono 10 %
```

### Código a completar

```java
abstract class Trabajador {

    // Atributos

    // Constructor

    // Getter

    // Método abstracto

}


class Supervisor extends Trabajador {

    // Constructor

    // Sobrescribir calcularSalario()

}


class Tecnico extends Trabajador {

    // Constructor

    // Sobrescribir calcularSalario()

}
```

### Prueba

```java
Trabajador t1 = new Supervisor(10000);
Trabajador t2 = new Tecnico(10000);

System.out.println(t1.calcularSalario());
System.out.println(t2.calcularSalario());
```

### Salida esperada

```text
11500.0
11000.0
```

### Importante

No desarrollar el método main.

---

# Control del simulacro

- [ ] CodeRunner 1 – Arrays invertidos.
- [ ] CodeRunner 2 – Matrices y columnas.
- [ ] CodeRunner 3 – Listas.
- [ ] CodeRunner 4 – Pilas.
- [ ] CodeRunner 5 – POO.

## Evaluación

| Ejercicio | Puntaje máximo | Obtenido |
|-----------|----------------|----------|
| Arrays    | 12             |          |
| Matrices  | 12             |          |
| Listas    | 12             |          |
| Pilas     | 12             |          |
| POO       | 12             |          |
| Total     | 60             |          |

## Verificación antes de entregar

- [ ] Verificar las llaves.
- [ ] Verificar los índices.
- [ ] Verificar las condiciones.
- [ ] Verificar los tipos de datos.
- [ ] Verificar los constructores.
- [ ] Verificar los imports.
- [ ] Verificar los return.
- [ ] Probar mentalmente los casos de ejemplo.
- [ ] Revisar los casos especiales.