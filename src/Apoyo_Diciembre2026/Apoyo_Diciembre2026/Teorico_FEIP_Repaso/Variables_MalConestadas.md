# FEIP – Repaso de errores
## 01 - Variables y tipos de datos

---

## Registro de evaluación

- Fecha: 04/12/2026
- Preguntas totales: 30
- Correctas: 20
- Incorrectas: 10
- Puntuación: 17,50/30
- Calificación: 58,33%

---

## Pregunta 3 – Conversión de double a int

¿Qué ocurre si intentas asignar el valor 3.14
a una variable int sin conversión?

- A. Se redondea
- B. Se almacena como 3.14
- C. Error de compilación
- D. Se trunca a 3

**Respuesta incorrecta:** A. Se redondea.

**Respuesta correcta:** C. Error de compilación.

### Explicación

Java no permite asignar directamente un double
a un int. Se necesita un cast explícito.

```java
int numero = 3.14;       // Incorrecto
int numero = (int) 3.14; // Correcto: 3
```

El cast elimina la parte decimal, no redondea.

---

## Pregunta 4 – Rango de short

¿Cuál de los siguientes enunciados es verdadero
respecto a la asignación de un literal entero
a una variable short?

- A. short no puede almacenar enteros.
- B. Siempre se permite sin cast.
- C. Se convierte automáticamente.
- D. Se necesita un cast explícito si el literal
  está fuera del rango de short.

**Respuesta incorrecta:** C. Se convierte automáticamente.

**Respuesta correcta:** D.

### Explicación

El rango de short es:

- Mínimo: -32768
- Máximo: 32767

```java
short numero = 100;          // Correcto
short numero = 50000;        // Error
short numero = (short) 50000; // Compila
```

Importante: realizar un cast no garantiza conservar
el valor original cuando está fuera del rango.

---

## Pregunta 5 – Conversión de String a int

¿Qué ocurre al intentar asignar la cadena "123"
a una variable int sin conversión?

- A. Error de compilación.
- B. Se almacena como long.
- C. Se almacena como 0.
- D. Conversión automática.

**Respuesta incorrecta:** D. Conversión automática.

**Respuesta correcta:** A. Error de compilación.

### Explicación

String no se convierte automáticamente a int.

```java
int numero = "123";                  // Incorrecto
int numero = Integer.parseInt("123"); // Correcto
```

Si el texto no representa un entero válido,
parseInt produce NumberFormatException.

---

## Pregunta 6 – Valor por defecto de double

¿Qué valor se asigna por defecto a una variable double?

- A. false
- B. 0.0
- C. ""
- D. null

**Respuesta incorrecta:** A. false.

**Respuesta correcta:** B. 0.0.

### Explicación

Los atributos double y los elementos de arrays
double se inicializan automáticamente en 0.0.

```java
class Ejemplo {
    double numero; // Valor por defecto: 0.0
}
```

Las variables locales no reciben automáticamente
un valor por defecto.

---

## Pregunta 9 – Tamaño de float y double

¿Cuál es la diferencia entre float y double
en cuanto al tamaño?

- A. float ocupa 32 bits y double 64 bits.
- B. float ocupa 64 bits y double 32 bits.
- C. No hay diferencia.
- D. Ambos ocupan 32 bits.

**Respuesta incorrecta:** B.

**Respuesta correcta:** A.

### Explicación

| Tipo   | Bits | Bytes | Precisión aproximada |
|--------|------|-------|----------------------|
| float  | 32   | 4     | 7 dígitos            |
| double | 64   | 8     | 15-16 dígitos        |

```java
float numero = 3.14f;
double numero2 = 3.14;
```

Recordar: double significa doble precisión.

---

## Pregunta 12 – Unicode

¿Qué tipo de dato puede almacenar directamente
cualquier punto de código Unicode?

- A. char
- B. int
- C. float
- D. byte

**Respuesta incorrecta:** A. char.

**Respuesta correcta:** B. int.

### Explicación

char ocupa 16 bits y representa una unidad UTF-16.

No puede representar individualmente todos los
puntos de código Unicode.

int tiene 32 bits y puede representar cualquier
punto de código Unicode.

```java
char letra = 'A';
int codigoUnicode = 0x1F600;
```

---

## Pregunta 20 – null y tipos primitivos

¿Qué ocurre al asignar null a una variable
de tipo primitivo?

- A. Se asigna 0.
- B. La variable pasa a ser null.
- C. Error de compilación.
- D. Se asigna false.

**Respuesta incorrecta:** D. Se asigna false.

**Respuesta correcta:** C. Error de compilación.

### Explicación

Los tipos primitivos no admiten null.

```java
int numero = null;       // Incorrecto
boolean estado = null;   // Incorrecto
double valor = null;     // Incorrecto

Integer numero2 = null;  // Correcto
Boolean estado2 = null;  // Correcto
String texto = null;     // Correcto
```

Las clases envolventes (wrappers) y otros tipos
de referencia sí admiten null.

---

## Pregunta 22 – Literal fuera de rango

¿Qué ocurre si asignas el literal 100000
a una variable short sin cast?

- A. Se trunca.
- B. Se almacena correctamente.
- C. Se convierte a int.
- D. Error de compilación.

**Respuesta incorrecta:** C. Se convierte a int.

**Respuesta correcta:** D. Error de compilación.

### Explicación

100000 supera el máximo permitido por short,
que es 32767.

```java
short numero = 100000; // Incorrecto
int numero = 100000;   // Correcto
```

Java no cambia automáticamente el tipo
de la variable declarada.

---

## Pregunta 25 – Valor por defecto de String

¿Cuál es el valor de una variable de tipo String
cuando no se le asigna ningún valor explícitamente?

- A. null
- B. "null"
- C. ""
- D. 0

**Respuesta incorrecta:** B. "null".

**Respuesta correcta:** A. null.

### Explicación

Los atributos de tipo String tienen como
valor por defecto null.

```java
class Ejemplo {
    String texto; // Valor por defecto: null
}
```

No confundir:

```java
String a = null;   // Referencia nula
String b = "null"; // Texto de cuatro caracteres
String c = "";     // Cadena vacía
```

Las variables locales deben inicializarse
antes de utilizarse.

---

## Pregunta 30 – Almacenamiento de milisegundos

¿Qué tipo de dato usarías para contar
los milisegundos desde el inicio del programa?

- A. float
- B. short
- C. long
- D. int

**Respuesta incorrecta:** B. short.

**Respuesta correcta:** C. long.

### Explicación

long ocupa 64 bits y permite almacenar
grandes cantidades de milisegundos.

```java
long inicio = System.currentTimeMillis();

// Ejecución del programa

long transcurrido = System.currentTimeMillis() - inicio;
```

short solamente permite almacenar hasta 32767,
equivalente a poco más de 32 segundos en milisegundos.

---

# Resumen rápido de errores

| Pregunta | Mi respuesta | Correcta | Tema |
|----------|--------------|----------|------|
| 3        | A            | C        | Casting |
| 4        | C            | D        | Rango short |
| 5        | D            | A        | String a int |
| 6        | A            | B        | Valor por defecto |
| 9        | B            | A        | Bits y bytes |
| 12       | A            | B        | Unicode |
| 20       | D            | C        | null |
| 22       | C            | D        | Rango short |
| 25       | B            | A        | String y null |
| 30       | B            | C        | long |

---

# Reglas fundamentales

## Tamaño de tipos primitivos

| Tipo   | Bits | Bytes |
|--------|------|-------|
| byte   | 8    | 1     |
| short  | 16   | 2     |
| int    | 32   | 4     |
| long   | 64   | 8     |
| float  | 32   | 4     |
| double | 64   | 8     |
| char   | 16   | 2     |

## Valores por defecto de atributos

| Tipo    | Valor por defecto |
|---------|-------------------|
| byte    | 0                 |
| short   | 0                 |
| int     | 0                 |
| long    | 0L                |
| float   | 0.0f              |
| double  | 0.0d              |
| char    | '\u0000'          |
| boolean | false             |
| String  | null              |

## Conversiones automáticas (Widening)

byte -> short -> int -> long -> float -> double

No requieren cast, aunque algunas conversiones
pueden perder precisión.

## Conversiones explícitas (Narrowing)

double -> float -> long -> int -> short -> byte

Requieren cast y pueden perder información.

---

# Control de aprendizaje

- [ ] Comprendo las conversiones explícitas.
- [ ] Comprendo las conversiones automáticas.
- [ ] Conozco el rango de byte y short.
- [ ] Sé convertir String a int.
- [ ] Distingo float de double.
- [ ] Comprendo la diferencia entre char e int en Unicode.
- [ ] Distingo tipos primitivos y tipos de referencia.
- [ ] Comprendo los valores por defecto.
- [ ] Distingo null, "null" y "".
- [ ] Comprendo cuándo utilizar long.

---

# Objetivo

- Recuperar las 10 respuestas incorrectas.
- Comprender los conceptos, no memorizar las opciones.
- Alcanzar un mínimo de 25/30 respuestas correctas.