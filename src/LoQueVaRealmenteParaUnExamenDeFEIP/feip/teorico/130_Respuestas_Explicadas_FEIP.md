# Solucionario — 130 preguntas teóricas FEIP

Consulta este archivo después de resolver los ejercicios. Las letras corresponden al banco incluido en este ZIP.

## Bloque 01 — Try-catch-finally

### Pregunta 001 — D

**Respuesta:** 1, 2, 4, 5, 6

**Explicación:** La división entera por cero interrumpe el try; se ejecutan catch y finally y luego continúa el método.

### Pregunta 002 — A

**Respuesta:** 1, 2, 4, 5

**Explicación:** La conversión es válida. Se omite el catch; finally se ejecuta igualmente.

### Pregunta 003 — B

**Respuesta:** 1, 4, 5

**Explicación:** El índice 2 no existe; solo el segundo catch coincide con la excepción.

### Pregunta 004 — C

**Respuesta:** A, B, C

**Explicación:** Invocar length() sobre null produce NullPointerException.

### Pregunta 005 — C

**Respuesta:** 1, 3, 4

**Explicación:** NumberFormatException es una subclase de IllegalArgumentException y queda capturada.

### Pregunta 006 — C

**Respuesta:** No compila.

**Explicación:** El catch general precede al específico y lo vuelve inalcanzable: error de compilación.

### Pregunta 007 — C

**Respuesta:** 2, 3

**Explicación:** throw lanza la excepción y salta al catch; luego se ejecuta finally.

### Pregunta 008 — D

**Respuesta:** 18

**Explicación:** x pasa de 0 a 7, luego a 9 y finally lo duplica.

### Pregunta 009 — B

**Respuesta:** A, B

**Explicación:** El último índice válido es 3; el catch captura la excepción de índice.

### Pregunta 010 — A

**Respuesta:** B, C

**Explicación:** La primera instrucción que falla es parseInt; nunca se accede al array.

## Bloque 02 — Condicionales if, else if, else

### Pregunta 011 — C

**Respuesta:** A

**Explicación:** La primera condición verdadera gana; no se evalúan las demás ramas.

### Pregunta 012 — D

**Respuesta:** A, B

**Explicación:** Son dos if independientes; el else pertenece al segundo.

### Pregunta 013 — C

**Respuesta:** 14

**Explicación:** Primero x vale 7; el segundo if comprueba el nuevo valor impar y lo duplica.

### Pregunta 014 — D

**Respuesta:** 2

**Explicación:** 5 no es menor que 5, pero sí menor o igual.

### Pregunta 015 — B

**Respuesta:** B

**Explicación:** En Java, -3 % 2 vale -1. Para detectar impares conviene usar != 0.

### Pregunta 016 — C

**Respuesta:** B

**Explicación:** Se entra al if externo y a la rama else interna.

### Pregunta 017 — A

**Respuesta:** A, B

**Explicación:** El punto y coma es el cuerpo vacío del if. El bloque posterior se ejecuta siempre.

### Pregunta 018 — A

**Respuesta:** 8

**Explicación:** Se ejecuta x-- una sola vez.

### Pregunta 019 — C

**Respuesta:** No compila.

**Explicación:** La asignación x = 4 devuelve int y Java exige boolean en el if.

### Pregunta 020 — D

**Respuesta:** A, C

**Explicación:** La primera rama incluye el cero, de modo que la segunda no se ejecuta.

## Bloque 03 — Boolean, int y tipos de datos

### Pregunta 021 — B

**Respuesta:** true, false

**Explicación:** 5 > 3 es true; ! invierte ese valor.

### Pregunta 022 — A

**Respuesta:** 3.0

**Explicación:** La división se realiza con enteros antes de convertirse a double.

### Pregunta 023 — D

**Respuesta:** 3.5

**Explicación:** El casting previo convierte la división en una operación de punto flotante.

### Pregunta 024 — A

**Respuesta:** -3

**Explicación:** El casting de double a int trunca hacia cero.

### Pregunta 025 — C

**Respuesta:** No compila.

**Explicación:** byte solo admite de -128 a 127; la asignación del literal 128 no compila.

### Pregunta 026 — C

**Respuesta:** B, false

**Explicación:** La asignación booleana es válida y devuelve false; se ejecuta else.

### Pregunta 027 — C

**Respuesta:** 4, 6

**Explicación:** Postincremento entrega 4 y deja 5; preincremento deja y entrega 6.

### Pregunta 028 — C

**Respuesta:** -2147483648

**Explicación:** El desbordamiento normal de int da la vuelta al mínimo representable.

### Pregunta 029 — C

**Respuesta:** 65

**Explicación:** El carácter A tiene valor UTF-16 65; la conversión a int es implícita.

### Pregunta 030 — D

**Respuesta:** No compila.

**Explicación:** Las variables locales deben inicializarse antes de leerse.

## Bloque 04 — Operadores lógicos y cortocircuito

### Pregunta 031 — D

**Respuesta:** false, true

**Explicación:** AND exige ambas condiciones; OR exige al menos una.

### Pregunta 032 — B

**Respuesta:** true, true

**Explicación:** Las dos comparaciones del AND son verdaderas; el segundo operando del OR es verdadero.

### Pregunta 033 — A

**Respuesta:** B

**Explicación:** && no evalúa la derecha si la izquierda es falsa.

### Pregunta 034 — D

**Respuesta:** A

**Explicación:** || no evalúa la derecha cuando la izquierda ya es verdadera.

### Pregunta 035 — B

**Respuesta:** Excepción sin capturar: NullPointerException

**Explicación:** & con booleanos evalúa ambos operandos, incluso si el primero es falso.

### Pregunta 036 — B

**Respuesta:** 0, false

**Explicación:** El cortocircuito evita ++x.

### Pregunta 037 — C

**Respuesta:** 1, true

**Explicación:** | evalúa ambos operandos booleanos; x se incrementa.

### Pregunta 038 — D

**Respuesta:** true, false

**Explicación:** !false es true; negar false OR true da false.

### Pregunta 039 — B

**Respuesta:** true, false

**Explicación:** && tiene precedencia sobre ||; los paréntesis cambian el orden.

### Pregunta 040 — D

**Respuesta:** true

**Explicación:** x != y es true y x > y es false, cuya negación es true.

## Bloque 05 — Pilas (Stack)

### Pregunta 041 — D

**Respuesta:** 3, 8, 3, 9

**Explicación:** LIFO: sale 3, peek consulta 8 sin eliminar, push agrega 9 y quedan tres elementos.

### Pregunta 042 — A

**Respuesta:** 7, 7, 2

**Explicación:** peek() no elimina elementos.

### Pregunta 043 — C

**Respuesta:** 10, 1

**Explicación:** Los pop eliminan 6 y 4; se agrega la suma 10.

### Pregunta 044 — B

**Respuesta:** B, A, true

**Explicación:** Se eliminan en orden inverso a la inserción; queda vacía.

### Pregunta 045 — C

**Respuesta:** Excepción sin capturar: EmptyStackException

**Explicación:** pop sobre Stack vacío lanza EmptyStackException.

### Pregunta 046 — A

**Respuesta:** 3, 0

**Explicación:** pop vacía la pila; peek lanza la excepción y se imprime 3.

### Pregunta 047 — B

**Respuesta:** 2, 1, -1

**Explicación:** search cuenta desde el tope empezando en 1; si no existe devuelve -1.

### Pregunta 048 — A

**Respuesta:** 6, 1

**Explicación:** Se sustituye 2 por 6; sale 6 antes de 1.

### Pregunta 049 — A

**Respuesta:** 2, 5, 1

**Explicación:** Stack admite duplicados y pop elimina solo el tope.

### Pregunta 050 — C

**Respuesta:** 4, 9, true

**Explicación:** El while elimina elementos hasta vaciar la pila, en orden LIFO.

## Bloque 06 — Colas (Queue)

### Pregunta 051 — D

**Respuesta:** 7, 4, 3, 4

**Explicación:** FIFO: poll elimina el primero, peek consulta el siguiente y offer agrega al final.

### Pregunta 052 — A

**Respuesta:** A, A, 2

**Explicación:** peek no elimina el primer elemento.

### Pregunta 053 — B

**Respuesta:** null, null

**Explicación:** poll y peek devuelven null cuando la cola está vacía.

### Pregunta 054 — B

**Respuesta:** Excepción sin capturar: NoSuchElementException

**Explicación:** remove() sin argumentos lanza NoSuchElementException si no hay elementos.

### Pregunta 055 — B

**Respuesta:** 2, 1

**Explicación:** El 1 pasa del frente al final; después sale 2 y luego 1.

### Pregunta 056 — C

**Respuesta:** 5, 2

**Explicación:** element consulta el frente sin eliminarlo.

### Pregunta 057 — B

**Respuesta:** 2, 3, false

**Explicación:** Las colas admiten duplicados; queda otro 3.

### Pregunta 058 — A

**Respuesta:** 2, 0

**Explicación:** remove vacía la cola; element sobre una cola vacía genera la excepción.

### Pregunta 059 — B

**Respuesta:** 6, 2, 8

**Explicación:** LinkedList usada como cola conserva el orden FIFO.

### Pregunta 060 — D

**Respuesta:** No compila.

**Explicación:** La referencia es Queue; esa interfaz no declara get(int), aunque LinkedList sí lo tenga.

## Bloque 07 — instanceof

### Pregunta 061 — B

**Respuesta:** true, true, false

**Explicación:** El objeto es Perro y también Animal, pero no Gato.

### Pregunta 062 — B

**Respuesta:** false

**Explicación:** instanceof aplicado a null siempre da false en una comparación válida.

### Pregunta 063 — D

**Respuesta:** true, true, false

**Explicación:** Los arrays son objetos; este es int[] y no String.

### Pregunta 064 — C

**Respuesta:** 4

**Explicación:** El objeto es String, por lo que el cast es seguro y length devuelve 4.

### Pregunta 065 — D

**Respuesta:** true, true, false

**Explicación:** Autoboxing produce Integer, subclase de Number.

### Pregunta 066 — B

**Respuesta:** No compila.

**Explicación:** String e Integer son tipos finales incompatibles; la comparación se rechaza al compilar.

### Pregunta 067 — D

**Respuesta:** true, false

**Explicación:** ArrayList implementa List, no Set; el comodín es válido en instanceof.

### Pregunta 068 — A

**Respuesta:** H

**Explicación:** El patrón de instanceof (Java 16+) declara s con tipo String en la rama verdadera.

### Pregunta 069 — C

**Respuesta:** true, true

**Explicación:** C hereda de B y de A; ambas comprobaciones son verdaderas.

### Pregunta 070 — C

**Respuesta:** Error, true

**Explicación:** Integer no se puede convertir a String por casting; se captura el error y el objeto sigue siendo Integer.

## Bloque 08 — POO: herencia, polimorfismo e interfaces

### Pregunta 071 — A

**Respuesta:** B

**Explicación:** El método de instancia sobrescrito se resuelve según el tipo real del objeto.

### Pregunta 072 — A

**Respuesta:** 2

**Explicación:** Los campos se seleccionan por el tipo declarado de la referencia, no por polimorfismo dinámico.

### Pregunta 073 — B

**Respuesta:** Ana

**Explicación:** El constructor inicializa el atributo y el getter lo devuelve.

### Pregunta 074 — D

**Respuesta:** A, B

**Explicación:** El constructor padre se ejecuta antes del constructor hijo.

### Pregunta 075 — C

**Respuesta:** 16

**Explicación:** La subclase concreta implementa area y se invoca por polimorfismo.

### Pregunta 076 — C

**Respuesta:** No compila.

**Explicación:** Una clase abstracta no puede instanciarse directamente.

### Pregunta 077 — D

**Respuesta:** Robot

**Explicación:** Robot implementa el contrato de la interfaz y ejecuta su método.

### Pregunta 078 — C

**Respuesta:** AB

**Explicación:** super.f() llama al método padre; luego se concatena B.

### Pregunta 079 — B

**Respuesta:** 2

**Explicación:** static comparte el atributo entre todas las instancias; cada constructor lo incrementa.

### Pregunta 080 — A

**Respuesta:** 6, 7

**Explicación:** Sobrecarga: Java elige el método según la cantidad y tipos de argumentos.

## Bloque 09 — Arrays e índices

### Pregunta 081 — A

**Respuesta:** 5, 3, 9

**Explicación:** Los índices comienzan en 0 y el último es length - 1.

### Pregunta 082 — A

**Respuesta:** 9, 11, 9

**Explicación:** La segunda asignación usa el valor actualizado de a[0].

### Pregunta 083 — A

**Respuesta:** 0, 7, 0

**Explicación:** Los elementos int de un array nuevo se inicializan en cero.

### Pregunta 084 — A

**Respuesta:** 9, 9

**Explicación:** a y b son referencias al mismo array.

### Pregunta 085 — D

**Respuesta:** 1, 9

**Explicación:** clone crea otro array de enteros; modificar b no modifica a.

### Pregunta 086 — C

**Respuesta:** 2, 6

**Explicación:** n es una variable local que recibe una copia de cada int; no modifica el array.

### Pregunta 087 — C

**Respuesta:** 4, 12

**Explicación:** Se modifica directamente cada posición del array.

### Pregunta 088 — A

**Respuesta:** Excepción sin capturar: ArrayIndexOutOfBoundsException

**Explicación:** El índice length es uno después del último índice válido.

### Pregunta 089 — D

**Respuesta:** null, 2

**Explicación:** Los elementos de tipo referencia se inicializan en null; imprimir null no invoca un método sobre él.

### Pregunta 090 — C

**Respuesta:** 7, 5, 2

**Explicación:** El recorrido comienza en el último índice y termina en cero.

## Bloque 10 — Matrices e índices dobles

### Pregunta 091 — B

**Respuesta:** 5, 9, 1

**Explicación:** El primer índice elige la fila y el segundo la columna.

### Pregunta 092 — B

**Respuesta:** 2, 3

**Explicación:** Hay dos filas y la primera contiene tres elementos.

### Pregunta 093 — A

**Respuesta:** 1, 3

**Explicación:** Cada fila puede tener longitud diferente.

### Pregunta 094 — A

**Respuesta:** 7

**Explicación:** Se suman m[0][0] = 2 y m[1][1] = 5 (diagonal principal).

### Pregunta 095 — A

**Respuesta:** 10

**Explicación:** Diagonal secundaria: 7 + 3.

### Pregunta 096 — A

**Respuesta:** -3

**Explicación:** El máximo de los negativos es -3. MIN_VALUE permite comparar desde el límite inferior.

### Pregunta 097 — B

**Respuesta:** 3, 7

**Explicación:** El acumulador se reinicia al comenzar cada fila.

### Pregunta 098 — D

**Respuesta:** 3, 10

**Explicación:** El acumulador se declara fuera del for de filas y conserva el total anterior.

### Pregunta 099 — D

**Respuesta:** Excepción sin capturar: NullPointerException

**Explicación:** La segunda fila no se ha creado y contiene una referencia null.

### Pregunta 100 — D

**Respuesta:** Error, 8

**Explicación:** La fila 1 solo tiene índice 0; se captura la excepción y luego se imprime 8.

## Bloque 11 — ArrayList y List

### Pregunta 101 — C

**Respuesta:** 9, 3

**Explicación:** set reemplaza el elemento y no cambia el tamaño.

### Pregunta 102 — A

**Respuesta:** [A, B, C]

**Explicación:** add con índice inserta y desplaza los elementos posteriores.

### Pregunta 103 — D

**Respuesta:** 20, [10, 30]

**Explicación:** remove(int) elimina por índice y devuelve el elemento eliminado.

### Pregunta 104 — D

**Respuesta:** true, [10, 30]

**Explicación:** remove(Object) elimina por valor y devuelve boolean.

### Pregunta 105 — A

**Respuesta:** 2, false

**Explicación:** List admite duplicados y String.equals distingue mayúsculas.

### Pregunta 106 — D

**Respuesta:** Excepción sin capturar: IndexOutOfBoundsException

**Explicación:** El único índice válido es cero.

### Pregunta 107 — B

**Respuesta:** true, 0

**Explicación:** clear elimina todos los elementos.

### Pregunta 108 — C

**Respuesta:** No compila.

**Explicación:** List usa get(0), no el operador de índices de arrays.

### Pregunta 109 — B

**Respuesta:** 0, true

**Explicación:** La capacidad inicial de ArrayList no equivale a cantidad de elementos.

### Pregunta 110 — B

**Respuesta:** 2, B

**Explicación:** Las dos referencias apuntan a la misma lista mutable.

## Bloque 12 — HashSet y Set

### Pregunta 111 — B

**Respuesta:** 3

**Explicación:** HashSet no admite duplicados; quedan 5, 8 y 3.

### Pregunta 112 — B

**Respuesta:** true, true, false, true

**Explicación:** add devuelve false si el elemento ya existe; contains(4) da true.

### Pregunta 113 — A

**Respuesta:** true, false, 2

**Explicación:** remove devuelve boolean y elimina 20.

### Pregunta 114 — A

**Respuesta:** No compila.

**Explicación:** HashSet no declara get(int) porque no ofrece acceso por índice.

### Pregunta 115 — B

**Respuesta:** 2

**Explicación:** Las cadenas con distinta capitalización son diferentes para equals.

### Pregunta 116 — A

**Respuesta:** true, false, 1

**Explicación:** HashSet admite un elemento null, pero no un duplicado.

### Pregunta 117 — D

**Respuesta:** false, true

**Explicación:** remove devuelve false si el valor no existe y 4 permanece.

### Pregunta 118 — B

**Respuesta:** 5, 3

**Explicación:** Construir el conjunto elimina duplicados en la nueva estructura sin modificar la lista.

### Pregunta 119 — C

**Respuesta:** 6

**Explicación:** Solo se recorren los valores únicos 2 y 4; el orden no afecta la suma.

### Pregunta 120 — C

**Respuesta:** true, false

**Explicación:** clear vacía el conjunto; ya no contiene 1.

## Bloque 13 — HashMap y Map

### Pregunta 121 — B

**Respuesta:** 10, 2

**Explicación:** put reemplaza el valor de una clave existente sin crear otra entrada.

### Pregunta 122 — A

**Respuesta:** null, 3, 7

**Explicación:** put devuelve el valor anterior (null cuando no existía la clave).

### Pregunta 123 — D

**Respuesta:** null, 0

**Explicación:** get devuelve null si falta la clave; getOrDefault devuelve el valor alternativo.

### Pregunta 124 — B

**Respuesta:** 2, true

**Explicación:** Las claves son únicas, pero los valores pueden repetirse.

### Pregunta 125 — C

**Respuesta:** 4, false

**Explicación:** remove(clave) devuelve el valor previo y elimina la entrada.

### Pregunta 126 — D

**Respuesta:** 2, 1

**Explicación:** Se incrementa el contador correspondiente a cada clave.

### Pregunta 127 — D

**Respuesta:** true, null

**Explicación:** La clave existe con valor null; getOrDefault devuelve null, no 9.

### Pregunta 128 — A

**Respuesta:** 4, 6

**Explicación:** putIfAbsent conserva el valor no nulo existente e inserta la clave faltante.

### Pregunta 129 — D

**Respuesta:** Excepción sin capturar: NullPointerException

**Explicación:** get devuelve null y el autounboxing de Integer a int lanza NullPointerException.

### Pregunta 130 — B

**Respuesta:** B, 2

**Explicación:** get(0) consulta la clave entera 0, no una posición del mapa.

## Clave rápida

| Bloque | Respuestas en orden |
|---|---|
| 001–010 | D, A, B, C, C, C, C, D, B, A |
| 011–020 | C, D, C, D, B, C, A, A, C, D |
| 021–030 | B, A, D, A, C, C, C, C, C, D |
| 031–040 | D, B, A, D, B, B, C, D, B, D |
| 041–050 | D, A, C, B, C, A, B, A, A, C |
| 051–060 | D, A, B, B, B, C, B, A, B, D |
| 061–070 | B, B, D, C, D, B, D, A, C, C |
| 071–080 | A, A, B, D, C, C, D, C, B, A |
| 081–090 | A, A, A, A, D, C, C, A, D, C |
| 091–100 | B, B, A, A, A, A, B, D, D, D |
| 101–110 | C, A, D, D, A, D, B, C, B, B |
| 111–120 | B, B, A, A, B, A, D, B, C, C |
| 121–130 | B, A, D, B, C, D, D, A, D, B |
