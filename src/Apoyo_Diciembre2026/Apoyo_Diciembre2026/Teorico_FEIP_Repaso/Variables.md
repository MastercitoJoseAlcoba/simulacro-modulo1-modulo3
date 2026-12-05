# FEIP – Cuestionario teórico 01
## Variables y tipos de datos en Java

---

## Pregunta 1

¿Qué tipo de dato es adecuado para representar
una bandera de estado (encendido/apagado)?

- A. int
- B. byte
- C. boolean
- D. char

**Respuesta correcta: C. boolean**

Explicación: representa los valores true y false.

---

## Pregunta 2

¿Cuál es el rango de valores que puede almacenar un byte?

- A. -2147483648 a 2147483647
- B. 0 a 255
- C. -128 a 127
- D. -32768 a 32767

**Respuesta correcta: C. -128 a 127**

Explicación: byte ocupa 8 bits y tiene signo.

---

## Pregunta 3

¿Qué ocurre si intentas asignar el valor 3.14
a una variable int sin conversión?

- A. Se redondea
- B. Se almacena como 3.14
- C. Error de compilación
- D. Se trunca a 3

**Respuesta correcta: C. Error de compilación**

Explicación: no se puede asignar un double a un int
sin una conversión explícita.

```java
int numero = (int) 3.14; // Resultado: 3
```

---

## Pregunta 4

¿Cuál de los siguientes enunciados es verdadero
respecto a la asignación de un literal entero
a una variable short?

- A. short no puede almacenar enteros
- B. Siempre se permite sin cast
- C. Se convierte automáticamente
- D. Se necesita un cast explícito si el literal
  está fuera del rango de short.

**Respuesta correcta: D**

Explicación: short tiene un rango de -32768 a 32767.

Un cast permite realizar la asignación, pero puede
provocar una pérdida del valor original.

```java
short numero = 100;         // Correcto
short otro = (short) 50000; // Compila, pero cambia el valor
```

---

## Pregunta 5

¿Qué ocurre al intentar asignar la cadena "123"
a una variable int sin conversión?

- A. Error de compilación
- B. Se almacena como long
- C. Se almacena como 0
- D. Conversión automática

**Respuesta correcta: A. Error de compilación**

Explicación: se debe realizar la conversión
mediante Integer.parseInt().

```java
int numero = Integer.parseInt("123");
```

---

## Pregunta 6

¿Qué valor se asigna por defecto a una variable double?

- A. false
- B. 0.0
- C. ""
- D. null

**Respuesta correcta: B. 0.0**

Explicación: los atributos double y los elementos
de arrays double se inicializan en 0.0.

Las variables locales requieren inicialización.

---

## Pregunta 7

¿Cuál es la diferencia principal entre int y long?

- A. int tiene mayor rango que long
- B. long ocupa 64 bits mientras que int ocupa 32 bits
- C. long solo almacena valores negativos
- D. Ambos ocupan 32 bits

**Respuesta correcta: B**

Explicación: long permite almacenar números enteros
de mayor magnitud que int.

---

## Pregunta 8

¿Qué tipo de dato ocupa menos memoria?

- A. byte
- B. short
- C. int
- D. long

**Respuesta correcta: A. byte**

Explicación: byte ocupa 8 bits, equivalentes a 1 byte.

---

## Pregunta 9

¿Cuál es la diferencia entre float y double
en cuanto al tamaño?

- A. float ocupa 32 bits y double 64 bits
- B. float ocupa 64 bits y double 32 bits
- C. No hay diferencia
- D. Ambos ocupan 32 bits

**Respuesta correcta: A**

Explicación:

- float: 32 bits, precisión simple.
- double: 64 bits, precisión doble.

---

## Pregunta 10

¿Qué valores puede tomar una variable boolean en Java?

- A. yes y no
- B. null
- C. 1 y 0
- D. true y false

**Respuesta correcta: D. true y false**

Explicación: boolean solamente admite
estos dos valores lógicos.

---

## Pregunta 11

¿Cuál es el valor mínimo que puede almacenar un byte?

- A. -32768
- B. -255
- C. -128
- D. 0

**Respuesta correcta: C. -128**

Explicación: su rango es de -128 a 127.

---

## Pregunta 12

¿Qué tipo de dato puede almacenar directamente
cualquier punto de código Unicode?

- A. char
- B. int
- C. float
- D. byte

**Respuesta correcta: B. int**

Explicación: char representa una unidad UTF-16
de 16 bits.

int puede almacenar cualquier punto de código Unicode.

---

## Pregunta 13

¿Qué tipo de dato usarías para almacenar la respuesta
a la pregunta "¿El número es primo?"?

- A. int
- B. boolean
- C. String
- D. char

**Respuesta correcta: B. boolean**

Explicación: el resultado puede ser true o false.

```java
boolean esPrimo = true;
```

---

## Pregunta 14

¿Qué tipo de dato se usa para almacenar un solo carácter?

- A. byte
- B. double
- C. boolean
- D. char

**Respuesta correcta: D. char**

Explicación: char almacena una unidad UTF-16 de 16 bits.

```java
char letra = 'A';
```

---

## Pregunta 15

¿Cuál es un ejemplo válido de conversión automática
(widening) en Java?

- A. Un double a float sin cast
- B. Un long a int sin cast
- C. Un int puede asignarse a un long sin cast
- D. Un boolean a int

**Respuesta correcta: C**

Explicación: int puede convertirse automáticamente
a long.

```java
int numero = 100;
long resultado = numero;
```

---

## Pregunta 16

¿Cuál es la diferencia entre declarar int a;
e Integer a;?

- A. int puede ser null
- B. Ambos son primitivos
- C. int es primitivo; Integer es una clase
  que puede ser null
- D. Integer ocupa menos memoria

**Respuesta correcta: C**

Explicación: Integer es la clase envolvente
(wrapper) de int.

```java
int numero = 10;
Integer otro = null;
```

---

## Pregunta 17

¿Cuál es el tipo de dato primitivo que se usa
para almacenar números enteros en Java?

- A. int
- B. char
- C. boolean
- D. float

**Respuesta correcta: A. int**

Explicación: int almacena números enteros
y ocupa 32 bits.

---

## Pregunta 18

¿Qué tipo de dato se usa para representar
una cadena de texto?

- A. char
- B. String
- C. int
- D. boolean

**Respuesta correcta: B. String**

Explicación: String representa cadenas de caracteres
y no es un tipo primitivo.

```java
String texto = "Hola Java";
```

---

## Pregunta 19

¿Cuál de los siguientes tipos almacena un número
con decimales de precisión simple?

- A. long
- B. char
- C. int
- D. float

**Respuesta correcta: D. float**

Explicación: float ocupa 32 bits y tiene
aproximadamente 7 dígitos de precisión.

```java
float numero = 3.14f;
```

---

## Pregunta 20

¿Qué ocurre al asignar null a una variable
de tipo primitivo?

- A. Se asigna 0
- B. La variable pasa a ser null
- C. Error de compilación
- D. Se asigna false

**Respuesta correcta: C. Error de compilación**

Explicación: los tipos primitivos no admiten null.

```java
int numero = null;      // Incorrecto
Integer numero2 = null; // Correcto
```

---

## Pregunta 21

¿Qué tipo de dato es más apropiado para almacenar
la calificación promedio de un estudiante con decimales?

- A. boolean
- B. int
- C. double
- D. float

**Respuesta correcta: C. double**

Explicación: double ofrece mayor precisión que float.

```java
double promedio = 8.75;
```

---

## Pregunta 22

¿Qué ocurre si asignas el literal 100000
a una variable short sin cast?

- A. Se trunca
- B. Se almacena correctamente
- C. Se convierte a int
- D. Error de compilación

**Respuesta correcta: D. Error de compilación**

Explicación: 100000 supera el valor máximo
que puede almacenar short (32767).

```java
short numero = 100000; // Error
```

---

## Pregunta 23

¿Cuál de los siguientes tipos NO es primitivo?

- A. char
- B. String
- C. float
- D. int

**Respuesta correcta: B. String**

Explicación: String es una clase y, por lo tanto,
un tipo de referencia.

---

## Pregunta 24

¿Qué tipo de dato usarías para contar
la cantidad de estudiantes en una clase?

- A. float
- B. double
- C. int
- D. String

**Respuesta correcta: C. int**

Explicación: la cantidad de estudiantes
es un número entero.

```java
int cantidadEstudiantes = 30;
```

---

## Pregunta 25

¿Cuál es el valor de una variable String cuando
no se le asigna ningún valor explícitamente?

- A. null
- B. "null"
- C. ""
- D. 0

**Respuesta correcta: A. null**

Explicación: el valor por defecto de un atributo
de tipo String es null.

Una variable local debe inicializarse antes de utilizarse.

```java
String texto = null;
```

---

## Pregunta 26

¿Qué tipo de dato se usa para representar números
muy grandes, como la población mundial?

- A. int
- B. long
- C. char
- D. float

**Respuesta correcta: B. long**

Explicación: long ocupa 64 bits y permite
representar números enteros de mayor magnitud.

```java
long poblacion = 8000000000L;
```

---

## Pregunta 27

¿Cuál de los siguientes tipos de dato
es de precisión doble?

- A. int
- B. char
- C. float
- D. double

**Respuesta correcta: D. double**

Explicación: double ocupa 64 bits y tiene
aproximadamente 15 o 16 dígitos de precisión.

---

## Pregunta 28

¿Cuál es el valor por defecto de una variable boolean?

- A. false
- B. 0
- C. null
- D. true

**Respuesta correcta: A. false**

Explicación: los atributos boolean y los elementos
de arrays boolean se inicializan en false.

Las variables locales requieren inicialización.

---

## Pregunta 29

¿Qué tipo de dato se utiliza para representar
valores lógicos (verdadero/falso)?

- A. String
- B. boolean
- C. double
- D. int

**Respuesta correcta: B. boolean**

Explicación: boolean representa condiciones lógicas.

```java
boolean esMayor = true;
boolean esMenor = false;
```

---

## Pregunta 30

¿Qué tipo de dato usarías para contar los milisegundos
desde el inicio del programa?

- A. float
- B. short
- C. long
- D. int

**Respuesta correcta: C. long**

Explicación: long permite almacenar grandes
cantidades de milisegundos.

```java
long inicio = System.currentTimeMillis();

// Ejecución del programa

long transcurrido = System.currentTimeMillis() - inicio;
```

---

# Resumen de tipos de datos

| Tipo    | Bits | Bytes | Valor por defecto |
|---------|------|-------|-------------------|
| byte    | 8    | 1     | 0                 |
| short   | 16   | 2     | 0                 |
| int     | 32   | 4     | 0                 |
| long    | 64   | 8     | 0L                |
| float   | 32   | 4     | 0.0f              |
| double  | 64   | 8     | 0.0d              |
| char    | 16   | 2     | '\u0000'          |
| boolean | N/E  | N/E   | false             |
| String  | N/A  | N/A   | null              |

Nota: los valores por defecto corresponden a atributos
y elementos de arrays. Las variables locales deben
inicializarse antes de utilizarse.

El tamaño de boolean no está especificado por Java.

## Rangos de números enteros

| Tipo  | Mínimo                   | Máximo                  |
|-------|--------------------------|-------------------------|
| byte  | -128                     | 127                     |
| short | -32768                   | 32767                   |
| int   | -2147483648              | 2147483647              |
| long  | -9223372036854775808     | 9223372036854775807     |

## Conversiones automáticas (Widening)

byte -> short -> int -> long -> float -> double

No requieren cast, aunque algunas conversiones
a tipos de punto flotante pueden perder precisión.

## Conversiones explícitas (Narrowing)

double -> float -> long -> int -> short -> byte

Requieren cast y pueden perder información.

```java
double decimal = 3.14;
int entero = (int) decimal;
```

## Conversiones de String

```java
int entero = Integer.parseInt("123");
double decimal = Double.parseDouble("3.14");
long numero = Long.parseLong("100000");
```

---

# Registro de evaluación

Fecha: 04/12/2026

- Total de preguntas: 30
- Respuestas correctas: 20
- Respuestas incorrectas: 10
- Penalización por error: 0.25
- Puntuación: 17.50/30
- Calificación: 58.33%
- Tiempo empleado: 8 minutos y 4 segundos

## Preguntas pendientes de reforzar

- [ ] Pregunta 3: Conversión double a int.
- [ ] Pregunta 4: Rango de short y cast.
- [ ] Pregunta 5: Conversión String a int.
- [ ] Pregunta 6: Valor por defecto de double.
- [ ] Pregunta 9: Tamaño de float y double.
- [ ] Pregunta 12: Unicode.
- [ ] Pregunta 20: null y tipos primitivos.
- [ ] Pregunta 22: Rango de short.
- [ ] Pregunta 25: Valor por defecto de String.
- [ ] Pregunta 30: Uso de long.

## Objetivo para el próximo intento

Alcanzar como mínimo 25 respuestas correctas.

Estudiar para comprender, no para memorizar.