# 30 ejercicios de POO en Java — enunciados

15 fáciles y 15 de dificultad superior, inspirados en el estilo CodeRunner de FEIP (no son preguntas oficiales). Resolvé cada letra sin consultar las soluciones. No es necesario implementar `main`: se probarán las clases desde otro código.

**Convenciones:** salvo cuando el ejercicio indique otra cosa, cadenas, arrays, listas y objetos recibidos no son null; valores numéricos finitos, dimensiones/edades/cantidades/precios iniciales válidos según el contexto y operaciones dentro del rango del tipo. Los ejemplos con decimales son aproximados cuando corresponde. No agregues validaciones que contradigan la letra. Cada clase pública va en un archivo del mismo nombre. No se usan Streams.


## Parte 1 — 15 ejercicios fáciles

### 01 — Persona y presentación

Implementá la clase pública `Persona` con atributos privados `String nombre`, `int edad`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setNombre`, `setEdad`. Agregá `String presentarse()` con el formato del ejemplo.

**Ejemplo esperado:** new Persona("Ana", 20).presentarse() → "Hola, soy Ana y tengo 20 años."

**Archivos:** `Persona.java`

### 02 — Producto y precio final

Implementá la clase pública `Producto` con atributos privados `String nombre`, `double precio`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setNombre`, `setPrecio`. Agregá `double precioConIva()` que calcule el precio más IVA fijo del 22 %, sin modificar el precio.

**Ejemplo esperado:** new Producto("Libro", 100).precioConIva() → 122.0

**Archivos:** `Producto.java`

### 03 — Área y perímetro

Implementá la clase pública `Rectangulo` con atributos privados `double base`, `double altura`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setBase`, `setAltura`. Implementá `double calcularArea()` y `double calcularPerimetro()`.

**Ejemplo esperado:** new Rectangulo(5, 3) → área 15.0, perímetro 16.0

**Archivos:** `Rectangulo.java`

### 04 — Cuenta bancaria

Implementá la clase pública `CuentaBancaria` con atributos privados `String titular`, `double saldo`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setTitular`. Implementá `void depositar(double monto)` (ignora montos no positivos) y `boolean retirar(double monto)` (solo positivo y no superior al saldo; informa éxito).

**Ejemplo esperado:** Saldo 100, depositar(40), retirar(50) → true; saldo 90.0; retirar(100) → false.

**Archivos:** `CuentaBancaria.java`

### 05 — Nota y aprobación

Implementá la clase pública `Estudiante` con atributos privados `String nombre`, `double nota`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setNombre`, `setNota`. Implementá `boolean estaAprobado()`. En este ejercicio, la aprobación es con 60 o más sobre 100.

**Ejemplo esperado:** new Estudiante("Luis", 60).estaAprobado() → true

**Archivos:** `Estudiante.java`

### 06 — Préstamo de libro

Implementá la clase pública `Libro` con atributos privados `String titulo`, `boolean prestado`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setTitulo`. Implementá `boolean prestar()` y `void devolver()`. Prestar falla si ya está prestado. Devolver lo deja disponible.

**Ejemplo esperado:** new Libro("Java", false): prestar() → true; prestar() → false; devolver(); getPrestado() → false.

**Archivos:** `Libro.java`

### 07 — Control de velocidad

Implementá la clase pública `Automovil` con atributos privados `String marca`, `int velocidad`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setMarca`. Implementá `void acelerar(int cantidad)` y `void frenar(int cantidad)`; ignorá cantidades no positivas y no permitas velocidad negativa.

**Ejemplo esperado:** Velocidad 20; acelerar(10); frenar(50) → velocidad 0.

**Archivos:** `Automovil.java`

### 08 — Conversión de temperaturas

Implementá la clase pública `Temperatura` con atributos privados `double celsius`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setCelsius`. Implementá `double aFahrenheit()` sin cambiar Celsius.

**Ejemplo esperado:** new Temperatura(25).aFahrenheit() → 77.0

**Archivos:** `Temperatura.java`

### 09 — Área del círculo

Implementá la clase pública `Circulo` con atributos privados `double radio`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setRadio`. Implementá `double calcularArea()` usando `Math.PI`.

**Ejemplo esperado:** new Circulo(2).calcularArea() → aproximadamente 12.56637

**Archivos:** `Circulo.java`

### 10 — Sueldo con bono

Implementá la clase pública `Empleado` con atributos privados `String nombre`, `double sueldo`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setNombre`, `setSueldo`. Implementá `double sueldoConBono()` que retorne el sueldo más 10 %.

**Ejemplo esperado:** new Empleado("Ana", 1000).sueldoConBono() → 1100.0

**Archivos:** `Empleado.java`

### 11 — Contador de objetos

Implementá la clase pública `Contador` con atributos privados `int valor`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: ninguno. Implementá `void incrementar()`, `void decrementar()` y `void reiniciar()`. Se permiten negativos.

**Ejemplo esperado:** Valor 3; incrementar(); decrementar(); reiniciar() → 0.

**Archivos:** `Contador.java`

### 12 — Control de stock

Implementá la clase pública `Inventario` con atributos privados `String producto`, `int stock`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setProducto`. Implementá `void agregar(int cantidad)` (solo positivos) y `boolean vender(int cantidad)` (solo positivos que no superen stock).

**Ejemplo esperado:** Stock 5; agregar(3); vender(6) → true; stock 2.

**Archivos:** `Inventario.java`

### 13 — Cumpleaños de mascota

Implementá la clase pública `Mascota` con atributos privados `String nombre`, `int edad`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setNombre`. Implementá `void cumplirAnios()` y `String describir()` con el formato `nombre: edad`.

**Ejemplo esperado:** new Mascota("Luna", 2); cumplirAnios(); describir() → "Luna: 3"

**Archivos:** `Mascota.java`

### 14 — Duración de película

Implementá la clase pública `Pelicula` con atributos privados `String titulo`, `int minutos`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setTitulo`, `setMinutos`. Implementá `boolean esLarga()`; es larga si dura 120 minutos o más.

**Ejemplo esperado:** new Pelicula("Java", 120).esLarga() → true

**Archivos:** `Pelicula.java`

### 15 — Operaciones de dos operandos

Implementá la clase pública `Calculadora` con atributos privados `double a`, `double b`. El constructor recibe esos atributos en ese orden. Incluí getters para todos y setters solamente para: `setA`, `setB`. Implementá `double sumar()`, `restar()`, `multiplicar()` y `dividir()`. Dividir por cero lanza `IllegalArgumentException("Divisor cero")`.

**Ejemplo esperado:** new Calculadora(8, 2) → suma 10.0, resta 6.0, producto 16.0, división 4.0.

**Archivos:** `Calculadora.java`

## Parte 2 — 15 ejercicios nivel examen

### 16 — Herencia y sobrescritura: salarios

Creá `Empleado(String nombre, double sueldo)` con atributos privados, getters `getNombre()` y `getSueldo()`, y `double calcularSueldo()` que devuelve sueldo base. `Gerente` y `Desarrollador` heredan de Empleado, usan el mismo constructor y sobrescriben el método aplicando bonos de 10 % y 20 % respectivamente. Usá `super` y `@Override`.

**Ejemplo esperado:** Empleado e = new Gerente("Ana", 1000); e.calcularSueldo() → 1100.0; Desarrollador → 1200.0.

**Archivos:** `Empleado.java`, `Gerente.java`, `Desarrollador.java`

### 17 — Clase abstracta y polimorfismo: figuras

Definí `abstract class Figura` con `abstract double area()`. Creá `Rectangulo(double base, double altura)` y `Circulo(double radio)` que extiendan Figura e implementen el área. `CalculadoraFiguras` tiene `double sumarAreas(Figura[] figuras)` que recorre y suma las áreas sin preguntar por el tipo concreto.

**Ejemplo esperado:** Rectangulo(4, 3) y Circulo(1) → 12 + π ≈ 15.14159.

**Archivos:** `Figura.java`, `Rectangulo.java`, `Circulo.java`, `CalculadoraFiguras.java`

### 18 — Interfaz: notificaciones

Definí `Notificable` con `String enviar(String mensaje)`. `Email(String destinatario)` y `Sms(String destinatario)` implementan la interfaz y retornan respectivamente `Email a destinatario: mensaje` y `SMS a destinatario: mensaje`. `ServicioNotificacion` define `String notificar(Notificable canal, String mensaje)` delegando al canal.

**Ejemplo esperado:** notificar(new Sms("099123456"), "Hola") → "SMS a 099123456: Hola".

**Archivos:** `Notificable.java`, `Email.java`, `Sms.java`, `ServicioNotificacion.java`

### 19 — Encapsulamiento y validación: cuenta

Creá `Cuenta(String titular, double saldo)` con titular y saldo privados, getters `getTitular()` y `getSaldo()`. El constructor rechaza saldo negativo; `depositar(double)` y `retirar(double)` son void y lanzan `IllegalArgumentException` si el monto es no positivo o, en un retiro, supera el saldo. El saldo no puede modificarse por setter.

**Ejemplo esperado:** Cuenta("Ana",100); retirar(30) → saldo 70; retirar(80) → excepción y saldo 70.

**Archivos:** `Cuenta.java`

### 20 — Composición: motor y vehículo

Creá `Motor(boolean encendido)` con `boolean isEncendido()`, `void encender()`, `void apagar()`. `Vehiculo(String marca, boolean motorEncendido)` crea internamente su Motor (no lo expone); `void arrancar()`, `void detener()` delegan al motor; `String estado()` retorna `marca: encendido` o `marca: apagado`.

**Ejemplo esperado:** Vehiculo("Ford",false); arrancar(); estado() → "Ford: encendido".

**Archivos:** `Motor.java`, `Vehiculo.java`

### 21 — Colecciones de objetos: biblioteca

Creá `Libro(String titulo, String autor)` inmutable, con getters. `Biblioteca()` contiene una lista privada de libros; `void agregar(Libro libro)` agrega; `List<Libro> buscarPorAutor(String autor)` retorna una lista nueva con coincidencias ignorando mayúsculas, conservando orden; `int cantidad()` devuelve cantidad de libros.

**Ejemplo esperado:** Agregar Libro("A","Ana") y Libro("B","Luis"); buscarPorAutor("ANA") → lista con A; cantidad() → 2.

**Archivos:** `Libro.java`, `Biblioteca.java`

### 22 — Polimorfismo con array: pagos

Definí la interfaz `Pagable` con `double calcularPago()`. `EmpleadoFijo(double sueldo)` devuelve sueldo; `EmpleadoPorHora(int horas, double tarifa)` devuelve horas por tarifa. `Nomina` implementa `double total(Pagable[] personas)` sumando pagos.

**Ejemplo esperado:** EmpleadoFijo(1000), EmpleadoPorHora(20, 50) → total 2000.0.

**Archivos:** `Pagable.java`, `EmpleadoFijo.java`, `EmpleadoPorHora.java`, `Nomina.java`

### 23 — Clase abstracta: descuentos

Definí `abstract class Producto(String nombre, double precio)` con getters y `abstract double precioFinal()`. `ProductoNormal` devuelve precio sin cambios; `ProductoPromocion` aplica descuento de 15 %. Ambas subclases reciben nombre y precio. `Carrito` implementa `double total(Producto[] productos)`.

**Ejemplo esperado:** ProductoNormal("A",100) y ProductoPromocion("B",100) → total 185.0.

**Archivos:** `Producto.java`, `ProductoNormal.java`, `ProductoPromocion.java`, `Carrito.java`

### 24 — Sobrecarga y validación: rectángulo

Creá `Rectangulo` con base y altura privadas, constructor `Rectangulo(double lado)` para cuadrado y `Rectangulo(double base, double altura)` para rectángulo. Ambos rechazan dimensiones no positivas con IllegalArgumentException. Getters, `double area()` y `void redimensionar(double factor)`; factor no positivo lanza excepción sin cambiar dimensiones. Usá `this(...)`.

**Ejemplo esperado:** new Rectangulo(3) → área 9; redimensionar(2) → área 36.

**Archivos:** `Rectangulo.java`

### 25 — Atributos static: identificadores

Creá `Usuario(String nombre)` con id privado final y nombre privado final. Una variable `static` compartida comienza en 1 y se incrementa por cada nuevo objeto. Implementá `getId()`, `getNombre()` y `static int cantidadCreados()`. No agregar setters.

**Ejemplo esperado:** En un proceso nuevo, Usuario("A") → id 1, Usuario("B") → id 2; cantidadCreados() → 2.

**Archivos:** `Usuario.java`

### 26 — Composición y listas: pedido

Creá `LineaPedido(String producto, int cantidad, double precioUnitario)` inmutable, con `double subtotal()`. `Pedido` tiene lista privada de líneas, `void agregar(LineaPedido linea)`, `double total()` y `int cantidadLineas()`. No exponer lista interna.

**Ejemplo esperado:** Agregar dos líneas: 2 unidades a 30 y 3 a 10 → total 90.0; cantidadLineas() → 2.

**Archivos:** `LineaPedido.java`, `Pedido.java`

### 27 — Interfaces múltiples: impresora

Definí `Imprimible` con `String imprimir(String texto)` y `Escaneable` con `String escanear()`. `Multifuncion(String documento)` implementa ambas interfaces; imprimir devuelve `Imprimiendo: texto`, escanear devuelve `Escaneado: documento`. `void cargar(String documento)` cambia el documento.

**Ejemplo esperado:** Multifuncion("Contrato"); escanear() → "Escaneado: Contrato"; imprimir("Hola") → "Imprimiendo: Hola".

**Archivos:** `Imprimible.java`, `Escaneable.java`, `Multifuncion.java`

### 28 — Encapsulamiento: array defensivo

Creá `RegistroNotas(int[] notas)` que copie el array recibido y no permita modificarlo desde afuera. `int[] getNotas()` devuelve otra copia. `int mayorNota()` busca máximo con Integer.MIN_VALUE; array vacío → Integer.MIN_VALUE. `double promedio()` devuelve 0.0 si está vacío.

**Ejemplo esperado:** RegistroNotas([40,80]); cambiar el array original a [100,80] no altera mayorNota() → 80 ni promedio() → 60.0.

**Archivos:** `RegistroNotas.java`

### 29 — Herencia, super y estado: transporte

Creá `Vehiculo(String marca, int velocidad)` con atributos privados, getters, `void acelerar(int incremento)` que ignora incrementos no positivos y `String descripcion()` que devuelve `marca: velocidad`. `Camion(String marca, int velocidad, int carga)` extiende Vehiculo y sobrescribe descripcion agregando ` - carga: carga`; getter getCarga(). Usá super para reutilizar la descripción.

**Ejemplo esperado:** Camion("Ford",20,500); acelerar(10); descripcion() → "Ford: 30 - carga: 500".

**Archivos:** `Vehiculo.java`, `Camion.java`

### 30 — Integrador: biblioteca de recursos y préstamos

Definí `Prestable` con `boolean prestar()` y `void devolver()`. `abstract class Recurso(String titulo)` implementa Prestable, encapsula titulo y prestado (inicial false), getters `getTitulo()`, `isPrestado()`, métodos de préstamo: si ya está prestado retorna false, si no marca true y retorna true; devolver marca false. Declara `abstract int diasPrestamo()`. `Libro(String titulo)` devuelve 14 días; `Revista(String titulo)` devuelve 7. `Biblioteca` tiene lista privada de recursos, `void agregar(Recurso recurso)`, `List<Recurso> disponibles()` (nueva lista, orden original), `boolean prestarPorTitulo(String titulo)` (busca primera coincidencia disponible sin distinguir mayúsculas; si no existe, false).

**Ejemplo esperado:** Agregar Libro("Java") y Revista("Tech"); prestarPorTitulo("JAVA") → true; disponibles() → solo Tech; prestarPorTitulo("Java") → false.

**Archivos:** `Prestable.java`, `Recurso.java`, `Libro.java`, `Revista.java`, `Biblioteca.java`
