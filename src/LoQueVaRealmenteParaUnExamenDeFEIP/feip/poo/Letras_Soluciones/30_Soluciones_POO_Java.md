# 30 ejercicios POO — soluciones comentadas

Los enunciados están separados en `30_Letras_POO_Java.md`. Cada bloque de código corresponde a un archivo independiente.

## Parte 1 — 15 ejercicios fáciles

### 01 — Persona y presentación

**Persona.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Persona { // Define el tipo de objeto Persona.
    private String nombre; // Atributo encapsulado: nombre.
    private int edad; // Atributo encapsulado: edad.

    public Persona(String nombre, int edad) { // Constructor: inicializa el objeto.
        this.nombre = nombre; // Asigna el parámetro al atributo de la instancia.
        this.edad = edad; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getNombre() { // Permite consultar nombre.
        return nombre; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNombre(String nombre) { // Permite modificar nombre.
        this.nombre = nombre; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public int getEdad() { // Permite consultar edad.
        return edad; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setEdad(int edad) { // Permite modificar edad.
        this.edad = edad; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public String presentarse() { // Método de comportamiento.
        return "Hola, soy " + nombre + " y tengo " + edad + " años."; // Construye la presentación.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Persona("Ana", 20).presentarse() → "Hola, soy Ana y tengo 20 años."

### 02 — Producto y precio final

**Producto.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Producto { // Define el tipo de objeto Producto.
    private String nombre; // Atributo encapsulado: nombre.
    private double precio; // Atributo encapsulado: precio.

    public Producto(String nombre, double precio) { // Constructor: inicializa el objeto.
        this.nombre = nombre; // Asigna el parámetro al atributo de la instancia.
        this.precio = precio; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getNombre() { // Permite consultar nombre.
        return nombre; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNombre(String nombre) { // Permite modificar nombre.
        this.nombre = nombre; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getPrecio() { // Permite consultar precio.
        return precio; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setPrecio(double precio) { // Permite modificar precio.
        this.precio = precio; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double precioConIva() { // Método de comportamiento.
        return precio * 1.22; // Aplica un IVA del 22 %.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Producto("Libro", 100).precioConIva() → 122.0

### 03 — Área y perímetro

**Rectangulo.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Rectangulo { // Define el tipo de objeto Rectangulo.
    private double base; // Atributo encapsulado: base.
    private double altura; // Atributo encapsulado: altura.

    public Rectangulo(double base, double altura) { // Constructor: inicializa el objeto.
        this.base = base; // Asigna el parámetro al atributo de la instancia.
        this.altura = altura; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public double getBase() { // Permite consultar base.
        return base; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setBase(double base) { // Permite modificar base.
        this.base = base; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getAltura() { // Permite consultar altura.
        return altura; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setAltura(double altura) { // Permite modificar altura.
        this.altura = altura; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double calcularArea() { // Método de comportamiento.
        return base * altura; // Multiplica base por altura.
    } // Fin del método.

    public double calcularPerimetro() { // Método de comportamiento.
        return 2 * (base + altura); // Suma los cuatro lados.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Rectangulo(5, 3) → área 15.0, perímetro 16.0

### 04 — Cuenta bancaria

**CuentaBancaria.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class CuentaBancaria { // Define el tipo de objeto CuentaBancaria.
    private String titular; // Atributo encapsulado: titular.
    private double saldo; // Atributo encapsulado: saldo.

    public CuentaBancaria(String titular, double saldo) { // Constructor: inicializa el objeto.
        this.titular = titular; // Asigna el parámetro al atributo de la instancia.
        this.saldo = saldo; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getTitular() { // Permite consultar titular.
        return titular; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setTitular(String titular) { // Permite modificar titular.
        this.titular = titular; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getSaldo() { // Permite consultar saldo.
        return saldo; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void depositar(double monto) { // Método de comportamiento.
        if (monto > 0) { // Solo se permiten depósitos positivos.
            saldo += monto; // Suma el depósito al saldo.
        } // Fin de la validación.
    } // Fin del método.

    public boolean retirar(double monto) { // Método de comportamiento.
        if (monto > 0 && monto <= saldo) { // Verifica monto positivo y fondos suficientes.
            saldo -= monto; // Descuenta el retiro.
            return true; // Informa que se realizó la operación.
        } // Fin de la validación.
        return false; // No modifica el saldo.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Saldo 100, depositar(40), retirar(50) → true; saldo 90.0; retirar(100) → false.

### 05 — Nota y aprobación

**Estudiante.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Estudiante { // Define el tipo de objeto Estudiante.
    private String nombre; // Atributo encapsulado: nombre.
    private double nota; // Atributo encapsulado: nota.

    public Estudiante(String nombre, double nota) { // Constructor: inicializa el objeto.
        this.nombre = nombre; // Asigna el parámetro al atributo de la instancia.
        this.nota = nota; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getNombre() { // Permite consultar nombre.
        return nombre; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNombre(String nombre) { // Permite modificar nombre.
        this.nombre = nombre; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getNota() { // Permite consultar nota.
        return nota; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNota(double nota) { // Permite modificar nota.
        this.nota = nota; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public boolean estaAprobado() { // Método de comportamiento.
        return nota >= 60; // Compara la nota con el mínimo de aprobación.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Estudiante("Luis", 60).estaAprobado() → true

### 06 — Préstamo de libro

**Libro.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Libro { // Define el tipo de objeto Libro.
    private String titulo; // Atributo encapsulado: titulo.
    private boolean prestado; // Atributo encapsulado: prestado.

    public Libro(String titulo, boolean prestado) { // Constructor: inicializa el objeto.
        this.titulo = titulo; // Asigna el parámetro al atributo de la instancia.
        this.prestado = prestado; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getTitulo() { // Permite consultar titulo.
        return titulo; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setTitulo(String titulo) { // Permite modificar titulo.
        this.titulo = titulo; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public boolean getPrestado() { // Permite consultar prestado.
        return prestado; // Devuelve el valor almacenado.
    } // Fin del getter.

    public boolean prestar() { // Método de comportamiento.
        if (prestado) { // Comprueba si ya está ocupado.
            return false; // No permite un segundo préstamo.
        } // Fin de la condición.
        prestado = true; // Marca el libro como prestado.
        return true; // Confirma el préstamo.
    } // Fin del método.

    public void devolver() { // Método de comportamiento.
        prestado = false; // Marca el libro como disponible.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Libro("Java", false): prestar() → true; prestar() → false; devolver(); getPrestado() → false.

### 07 — Control de velocidad

**Automovil.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Automovil { // Define el tipo de objeto Automovil.
    private String marca; // Atributo encapsulado: marca.
    private int velocidad; // Atributo encapsulado: velocidad.

    public Automovil(String marca, int velocidad) { // Constructor: inicializa el objeto.
        this.marca = marca; // Asigna el parámetro al atributo de la instancia.
        this.velocidad = velocidad; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getMarca() { // Permite consultar marca.
        return marca; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setMarca(String marca) { // Permite modificar marca.
        this.marca = marca; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public int getVelocidad() { // Permite consultar velocidad.
        return velocidad; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void acelerar(int cantidad) { // Método de comportamiento.
        if (cantidad > 0) { // Solo acepta incrementos positivos.
            velocidad += cantidad; // Aumenta la velocidad.
        } // Fin de la condición.
    } // Fin del método.

    public void frenar(int cantidad) { // Método de comportamiento.
        if (cantidad > 0) { // Solo acepta decrementos positivos.
            velocidad = Math.max(0, velocidad - cantidad); // Evita velocidades negativas.
        } // Fin de la condición.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Velocidad 20; acelerar(10); frenar(50) → velocidad 0.

### 08 — Conversión de temperaturas

**Temperatura.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Temperatura { // Define el tipo de objeto Temperatura.
    private double celsius; // Atributo encapsulado: celsius.

    public Temperatura(double celsius) { // Constructor: inicializa el objeto.
        this.celsius = celsius; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public double getCelsius() { // Permite consultar celsius.
        return celsius; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setCelsius(double celsius) { // Permite modificar celsius.
        this.celsius = celsius; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double aFahrenheit() { // Método de comportamiento.
        return celsius * 9.0 / 5.0 + 32; // Aplica la fórmula de conversión.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Temperatura(25).aFahrenheit() → 77.0

### 09 — Área del círculo

**Circulo.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Circulo { // Define el tipo de objeto Circulo.
    private double radio; // Atributo encapsulado: radio.

    public Circulo(double radio) { // Constructor: inicializa el objeto.
        this.radio = radio; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public double getRadio() { // Permite consultar radio.
        return radio; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setRadio(double radio) { // Permite modificar radio.
        this.radio = radio; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double calcularArea() { // Método de comportamiento.
        return Math.PI * radio * radio; // Aplica π por radio al cuadrado.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Circulo(2).calcularArea() → aproximadamente 12.56637

### 10 — Sueldo con bono

**Empleado.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Empleado { // Define el tipo de objeto Empleado.
    private String nombre; // Atributo encapsulado: nombre.
    private double sueldo; // Atributo encapsulado: sueldo.

    public Empleado(String nombre, double sueldo) { // Constructor: inicializa el objeto.
        this.nombre = nombre; // Asigna el parámetro al atributo de la instancia.
        this.sueldo = sueldo; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getNombre() { // Permite consultar nombre.
        return nombre; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNombre(String nombre) { // Permite modificar nombre.
        this.nombre = nombre; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getSueldo() { // Permite consultar sueldo.
        return sueldo; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setSueldo(double sueldo) { // Permite modificar sueldo.
        this.sueldo = sueldo; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double sueldoConBono() { // Método de comportamiento.
        return sueldo * 1.10; // Agrega un 10 % al sueldo base.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Empleado("Ana", 1000).sueldoConBono() → 1100.0

### 11 — Contador de objetos

**Contador.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Contador { // Define el tipo de objeto Contador.
    private int valor; // Atributo encapsulado: valor.

    public Contador(int valor) { // Constructor: inicializa el objeto.
        this.valor = valor; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public int getValor() { // Permite consultar valor.
        return valor; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void incrementar() { // Método de comportamiento.
        valor++; // Aumenta el valor en una unidad.
    } // Fin del método.

    public void decrementar() { // Método de comportamiento.
        valor--; // Disminuye el valor en una unidad.
    } // Fin del método.

    public void reiniciar() { // Método de comportamiento.
        valor = 0; // Restablece el contador.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Valor 3; incrementar(); decrementar(); reiniciar() → 0.

### 12 — Control de stock

**Inventario.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Inventario { // Define el tipo de objeto Inventario.
    private String producto; // Atributo encapsulado: producto.
    private int stock; // Atributo encapsulado: stock.

    public Inventario(String producto, int stock) { // Constructor: inicializa el objeto.
        this.producto = producto; // Asigna el parámetro al atributo de la instancia.
        this.stock = stock; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getProducto() { // Permite consultar producto.
        return producto; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setProducto(String producto) { // Permite modificar producto.
        this.producto = producto; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public int getStock() { // Permite consultar stock.
        return stock; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void agregar(int cantidad) { // Método de comportamiento.
        if (cantidad > 0) { // Valida la cantidad entrante.
            stock += cantidad; // Incrementa el stock.
        } // Fin de la validación.
    } // Fin del método.

    public boolean vender(int cantidad) { // Método de comportamiento.
        if (cantidad > 0 && cantidad <= stock) { // Valida cantidad y disponibilidad.
            stock -= cantidad; // Descuenta las unidades vendidas.
            return true; // Confirma la venta.
        } // Fin de la validación.
        return false; // Rechaza la venta.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Stock 5; agregar(3); vender(6) → true; stock 2.

### 13 — Cumpleaños de mascota

**Mascota.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Mascota { // Define el tipo de objeto Mascota.
    private String nombre; // Atributo encapsulado: nombre.
    private int edad; // Atributo encapsulado: edad.

    public Mascota(String nombre, int edad) { // Constructor: inicializa el objeto.
        this.nombre = nombre; // Asigna el parámetro al atributo de la instancia.
        this.edad = edad; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getNombre() { // Permite consultar nombre.
        return nombre; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setNombre(String nombre) { // Permite modificar nombre.
        this.nombre = nombre; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public int getEdad() { // Permite consultar edad.
        return edad; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void cumplirAnios() { // Método de comportamiento.
        edad++; // Aumenta la edad en un año.
    } // Fin del método.

    public String describir() { // Método de comportamiento.
        return nombre + ": " + edad; // Devuelve nombre y edad con el formato solicitado.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Mascota("Luna", 2); cumplirAnios(); describir() → "Luna: 3"

### 14 — Duración de película

**Pelicula.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Pelicula { // Define el tipo de objeto Pelicula.
    private String titulo; // Atributo encapsulado: titulo.
    private int minutos; // Atributo encapsulado: minutos.

    public Pelicula(String titulo, int minutos) { // Constructor: inicializa el objeto.
        this.titulo = titulo; // Asigna el parámetro al atributo de la instancia.
        this.minutos = minutos; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public String getTitulo() { // Permite consultar titulo.
        return titulo; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setTitulo(String titulo) { // Permite modificar titulo.
        this.titulo = titulo; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public int getMinutos() { // Permite consultar minutos.
        return minutos; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setMinutos(int minutos) { // Permite modificar minutos.
        this.minutos = minutos; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public boolean esLarga() { // Método de comportamiento.
        return minutos >= 120; // Considera larga una película de dos horas o más.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Pelicula("Java", 120).esLarga() → true

### 15 — Operaciones de dos operandos

**Calculadora.java**

```java
package feip.poo.faciles; // Identifica el paquete de esta clase.

public class Calculadora { // Define el tipo de objeto Calculadora.
    private double a; // Atributo encapsulado: a.
    private double b; // Atributo encapsulado: b.

    public Calculadora(double a, double b) { // Constructor: inicializa el objeto.
        this.a = a; // Asigna el parámetro al atributo de la instancia.
        this.b = b; // Asigna el parámetro al atributo de la instancia.
    } // Fin del constructor.

    public double getA() { // Permite consultar a.
        return a; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setA(double a) { // Permite modificar a.
        this.a = a; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double getB() { // Permite consultar b.
        return b; // Devuelve el valor almacenado.
    } // Fin del getter.

    public void setB(double b) { // Permite modificar b.
        this.b = b; // Actualiza el atributo de la instancia.
    } // Fin del setter.

    public double sumar() { // Método de comportamiento.
        return a + b; // Calcula la suma.
    } // Fin del método.

    public double restar() { // Método de comportamiento.
        return a - b; // Calcula la resta.
    } // Fin del método.

    public double multiplicar() { // Método de comportamiento.
        return a * b; // Calcula el producto.
    } // Fin del método.

    public double dividir() { // Método de comportamiento.
        if (b == 0) { // Comprueba que el divisor no sea cero.
            throw new IllegalArgumentException("Divisor cero"); // Interrumpe la operación inválida.
        } // Fin de la validación.
        return a / b; // Calcula el cociente.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Calculadora(8, 2) → suma 10.0, resta 6.0, producto 16.0, división 4.0.

## Parte 2 — 15 ejercicios nivel examen

### 16 — Herencia y sobrescritura: salarios

**Empleado.java**

```java
package feip.poo.examen.e16; // Identifica el paquete de esta clase.

public class Empleado { // Superclase común.
    private final String nombre; // Identifica al empleado.
    private final double sueldo; // Guarda el sueldo base.
    public Empleado(String nombre, double sueldo) { // Inicializa los datos comunes.
        this.nombre = nombre; // Guarda el nombre.
        this.sueldo = sueldo; // Guarda el sueldo.
    } // Fin del constructor.
    public String getNombre() { // Consulta el nombre.
        return nombre; // Devuelve el atributo.
    } // Fin del getter.
    public double getSueldo() { // Consulta el sueldo base.
        return sueldo; // Devuelve el atributo.
    } // Fin del getter.
    public double calcularSueldo() { // Comportamiento base.
        return sueldo; // No aplica bono.
    } // Fin del método.
} // Fin de la clase.
```

**Gerente.java**

```java
package feip.poo.examen.e16; // Identifica el paquete de esta clase.

public class Gerente extends Empleado { // Hereda atributos y métodos accesibles.
    public Gerente(String nombre, double sueldo) { // Constructor de la subclase.
        super(nombre, sueldo); // Inicializa la parte heredada.
    } // Fin del constructor.
    @Override // Verifica la sobrescritura del método.
    public double calcularSueldo() { // Implementación específica.
        return super.calcularSueldo() * 1.10; // Aplica el bono del 10 %.
    } // Fin del método.
} // Fin de la clase.
```

**Desarrollador.java**

```java
package feip.poo.examen.e16; // Identifica el paquete de esta clase.

public class Desarrollador extends Empleado { // Especialización de Empleado.
    public Desarrollador(String nombre, double sueldo) { // Recibe los datos base.
        super(nombre, sueldo); // Invoca el constructor padre.
    } // Fin del constructor.
    @Override // Sobrescribe el método heredado.
    public double calcularSueldo() { // Calcula el sueldo específico.
        return super.calcularSueldo() * 1.20; // Agrega un 20 %.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Empleado e = new Gerente("Ana", 1000); e.calcularSueldo() → 1100.0; Desarrollador → 1200.0.

### 17 — Clase abstracta y polimorfismo: figuras

**Figura.java**

```java
package feip.poo.examen.e17; // Identifica el paquete de esta clase.

public abstract class Figura { // Tipo común no instanciable.
    public abstract double area(); // Obliga a las subclases a calcular su área.
} // Fin de la clase abstracta.
```

**Rectangulo.java**

```java
package feip.poo.examen.e17; // Identifica el paquete de esta clase.

public class Rectangulo extends Figura { // Figura rectangular.
    private final double base; // Dimensión horizontal.
    private final double altura; // Dimensión vertical.
    public Rectangulo(double base, double altura) { // Inicializa dimensiones.
        this.base = base; // Guarda la base.
        this.altura = altura; // Guarda la altura.
    } // Fin del constructor.
    @Override // Implementa el contrato abstracto.
    public double area() { // Calcula el área rectangular.
        return base * altura; // Multiplica las dimensiones.
    } // Fin del método.
} // Fin de la clase.
```

**Circulo.java**

```java
package feip.poo.examen.e17; // Identifica el paquete de esta clase.

public class Circulo extends Figura { // Figura circular.
    private final double radio; // Radio de la figura.
    public Circulo(double radio) { // Inicializa el radio.
        this.radio = radio; // Guarda el dato.
    } // Fin del constructor.
    @Override // Implementa el método abstracto.
    public double area() { // Calcula el área circular.
        return Math.PI * radio * radio; // Aplica πr².
    } // Fin del método.
} // Fin de la clase.
```

**CalculadoraFiguras.java**

```java
package feip.poo.examen.e17; // Identifica el paquete de esta clase.

public class CalculadoraFiguras { // Servicio de cálculo.
    public double sumarAreas(Figura[] figuras) { // Recibe referencias del tipo base.
        double total = 0; // Inicializa el acumulador.
        for (Figura figura : figuras) { // Recorre todas las figuras.
            total += figura.area(); // Java ejecuta el método del tipo real.
        } // Fin del recorrido.
        return total; // Devuelve la suma.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Rectangulo(4, 3) y Circulo(1) → 12 + π ≈ 15.14159.

### 18 — Interfaz: notificaciones

**Notificable.java**

```java
package feip.poo.examen.e18; // Identifica el paquete de esta clase.

public interface Notificable { // Contrato común para los canales.
    String enviar(String mensaje); // Define el comportamiento requerido.
} // Fin de la interfaz.
```

**Email.java**

```java
package feip.poo.examen.e18; // Identifica el paquete de esta clase.

public class Email implements Notificable { // Implementación para correo.
    private final String destinatario; // Guarda la dirección.
    public Email(String destinatario) { // Inicializa el objeto.
        this.destinatario = destinatario; // Asigna la dirección.
    } // Fin del constructor.
    @Override // Implementa el contrato de la interfaz.
    public String enviar(String mensaje) { // Construye la notificación simulada.
        return "Email a " + destinatario + ": " + mensaje; // Devuelve el texto, no envía correo real.
    } // Fin del método.
} // Fin de la clase.
```

**Sms.java**

```java
package feip.poo.examen.e18; // Identifica el paquete de esta clase.

public class Sms implements Notificable { // Implementación para SMS.
    private final String destinatario; // Guarda el número.
    public Sms(String destinatario) { // Inicializa el objeto.
        this.destinatario = destinatario; // Asigna el número.
    } // Fin del constructor.
    @Override // Implementa el contrato.
    public String enviar(String mensaje) { // Construye el texto simulado.
        return "SMS a " + destinatario + ": " + mensaje; // Devuelve el mensaje formateado.
    } // Fin del método.
} // Fin de la clase.
```

**ServicioNotificacion.java**

```java
package feip.poo.examen.e18; // Identifica el paquete de esta clase.

public class ServicioNotificacion { // Trabaja con la interfaz, no con tipos concretos.
    public String notificar(Notificable canal, String mensaje) { // Recibe cualquier canal compatible.
        return canal.enviar(mensaje); // Delega al objeto real mediante polimorfismo.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** notificar(new Sms("099123456"), "Hola") → "SMS a 099123456: Hola".

### 19 — Encapsulamiento y validación: cuenta

**Cuenta.java**

```java
package feip.poo.examen.e19; // Identifica el paquete de esta clase.

public class Cuenta { // Cuenta con invariante de saldo no negativo.
    private final String titular; // Titular fijo.
    private double saldo; // Saldo modificable solo por operaciones válidas.
    public Cuenta(String titular, double saldo) { // Inicializa la cuenta.
        if (saldo < 0) { // Valida el saldo inicial.
            throw new IllegalArgumentException("Saldo negativo"); // Impide un estado inválido.
        } // Fin de la validación.
        this.titular = titular; // Guarda el titular.
        this.saldo = saldo; // Guarda el saldo validado.
    } // Fin del constructor.
    public String getTitular() { // Consulta el titular.
        return titular; // Devuelve el dato.
    } // Fin del getter.
    public double getSaldo() { // Consulta el saldo.
        return saldo; // Devuelve el dato.
    } // Fin del getter.
    public void depositar(double monto) { // Realiza un depósito.
        if (monto <= 0) { // Verifica el monto.
            throw new IllegalArgumentException("Monto invalido"); // Rechaza el depósito.
        } // Fin de la validación.
        saldo += monto; // Actualiza el saldo solo después de validar.
    } // Fin del método.
    public void retirar(double monto) { // Realiza un retiro.
        if (monto <= 0 || monto > saldo) { // Comprueba ambas causas de rechazo.
            throw new IllegalArgumentException("Retiro invalido"); // Mantiene el saldo intacto.
        } // Fin de la validación.
        saldo -= monto; // Descuenta el monto válido.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Cuenta("Ana",100); retirar(30) → saldo 70; retirar(80) → excepción y saldo 70.

### 20 — Composición: motor y vehículo

**Motor.java**

```java
package feip.poo.examen.e20; // Identifica el paquete de esta clase.

public class Motor { // Componente del vehículo.
    private boolean encendido; // Estado interno del motor.
    public Motor(boolean encendido) { // Recibe el estado inicial.
        this.encendido = encendido; // Guarda el estado.
    } // Fin del constructor.
    public boolean isEncendido() { // Consulta el estado.
        return encendido; // Devuelve true si está encendido.
    } // Fin del getter.
    public void encender() { // Cambia el estado.
        encendido = true; // Enciende el motor.
    } // Fin del método.
    public void apagar() { // Cambia el estado.
        encendido = false; // Apaga el motor.
    } // Fin del método.
} // Fin de la clase.
```

**Vehiculo.java**

```java
package feip.poo.examen.e20; // Identifica el paquete de esta clase.

public class Vehiculo { // Objeto compuesto por un motor.
    private final String marca; // Identifica el vehículo.
    private final Motor motor; // Referencia privada al componente propio.
    public Vehiculo(String marca, boolean motorEncendido) { // Inicializa el vehículo.
        this.marca = marca; // Guarda la marca.
        this.motor = new Motor(motorEncendido); // Crea su propio motor.
    } // Fin del constructor.
    public void arrancar() { // Ordena arrancar.
        motor.encender(); // Delega el trabajo al componente.
    } // Fin del método.
    public void detener() { // Ordena detener.
        motor.apagar(); // Delega al componente.
    } // Fin del método.
    public String estado() { // Consulta el estado actual.
        if (motor.isEncendido()) { // Comprueba el estado del motor.
            return marca + ": encendido"; // Devuelve el estado activo.
        } // Fin de la condición.
        return marca + ": apagado"; // Devuelve el estado inactivo.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Vehiculo("Ford",false); arrancar(); estado() → "Ford: encendido".

### 21 — Colecciones de objetos: biblioteca

**Libro.java**

```java
package feip.poo.examen.e21; // Identifica el paquete de esta clase.

public class Libro { // Modelo inmutable de un libro.
    private final String titulo; // Título almacenado.
    private final String autor; // Autor almacenado.
    public Libro(String titulo, String autor) { // Inicializa los datos.
        this.titulo = titulo; // Guarda el título.
        this.autor = autor; // Guarda el autor.
    } // Fin del constructor.
    public String getTitulo() { // Consulta el título.
        return titulo; // Devuelve el dato.
    } // Fin del getter.
    public String getAutor() { // Consulta el autor.
        return autor; // Devuelve el dato.
    } // Fin del getter.
} // Fin de la clase.
```

**Biblioteca.java**

```java
package feip.poo.examen.e21; // Identifica el paquete de esta clase.

import java.util.ArrayList; // Implementación de lista mutable.
import java.util.List; // Interfaz List.
public class Biblioteca { // Administra varios libros.
    private final List<Libro> libros = new ArrayList<>(); // Crea la colección interna.
    public void agregar(Libro libro) { // Recibe un objeto Libro.
        libros.add(libro); // Almacena la referencia.
    } // Fin del método.
    public List<Libro> buscarPorAutor(String autor) { // Filtra los libros por autor.
        List<Libro> resultado = new ArrayList<>(); // Crea una lista independiente.
        for (Libro libro : libros) { // Recorre los objetos almacenados.
            if (libro.getAutor().equalsIgnoreCase(autor)) { // Compara textos sin distinguir mayúsculas.
                resultado.add(libro); // Agrega el libro coincidente.
            } // Fin del if.
        } // Fin del recorrido.
        return resultado; // Entrega la nueva lista.
    } // Fin del método.
    public int cantidad() { // Consulta el tamaño de la biblioteca.
        return libros.size(); // Devuelve la cantidad de elementos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Agregar Libro("A","Ana") y Libro("B","Luis"); buscarPorAutor("ANA") → lista con A; cantidad() → 2.

### 22 — Polimorfismo con array: pagos

**Pagable.java**

```java
package feip.poo.examen.e22; // Identifica el paquete de esta clase.

public interface Pagable { // Contrato para objetos que reciben pagos.
    double calcularPago(); // Método que debe implementar cada tipo.
} // Fin de la interfaz.
```

**EmpleadoFijo.java**

```java
package feip.poo.examen.e22; // Identifica el paquete de esta clase.

public class EmpleadoFijo implements Pagable { // Pago fijo.
    private final double sueldo; // Importe mensual.
    public EmpleadoFijo(double sueldo) { // Inicializa el sueldo.
        this.sueldo = sueldo; // Guarda el importe.
    } // Fin del constructor.
    @Override // Implementa el contrato.
    public double calcularPago() { // Calcula el pago fijo.
        return sueldo; // Devuelve el sueldo.
    } // Fin del método.
} // Fin de la clase.
```

**EmpleadoPorHora.java**

```java
package feip.poo.examen.e22; // Identifica el paquete de esta clase.

public class EmpleadoPorHora implements Pagable { // Pago variable.
    private final int horas; // Horas trabajadas.
    private final double tarifa; // Importe por hora.
    public EmpleadoPorHora(int horas, double tarifa) { // Inicializa los datos.
        this.horas = horas; // Guarda las horas.
        this.tarifa = tarifa; // Guarda la tarifa.
    } // Fin del constructor.
    @Override // Implementa el contrato.
    public double calcularPago() { // Calcula el pago por hora.
        return horas * tarifa; // Multiplica cantidad por precio unitario.
    } // Fin del método.
} // Fin de la clase.
```

**Nomina.java**

```java
package feip.poo.examen.e22; // Identifica el paquete de esta clase.

public class Nomina { // Procesa objetos pagables.
    public double total(Pagable[] personas) { // Recibe un array polimórfico.
        double suma = 0; // Inicializa el acumulador.
        for (Pagable persona : personas) { // Recorre los empleados.
            suma += persona.calcularPago(); // Invoca la implementación real.
        } // Fin del for.
        return suma; // Devuelve el total de pagos.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** EmpleadoFijo(1000), EmpleadoPorHora(20, 50) → total 2000.0.

### 23 — Clase abstracta: descuentos

**Producto.java**

```java
package feip.poo.examen.e23; // Identifica el paquete de esta clase.

public abstract class Producto { // Modelo base abstracto.
    private final String nombre; // Identificación del producto.
    private final double precio; // Precio antes de descuentos.
    public Producto(String nombre, double precio) { // Inicializa atributos comunes.
        this.nombre = nombre; // Guarda el nombre.
        this.precio = precio; // Guarda el precio.
    } // Fin del constructor.
    public String getNombre() { // Consulta el nombre.
        return nombre; // Devuelve el dato.
    } // Fin del getter.
    public double getPrecio() { // Consulta el precio base.
        return precio; // Devuelve el dato.
    } // Fin del getter.
    public abstract double precioFinal(); // Cada subclase decide el precio final.
} // Fin de la clase abstracta.
```

**ProductoNormal.java**

```java
package feip.poo.examen.e23; // Identifica el paquete de esta clase.

public class ProductoNormal extends Producto { // Producto sin descuento.
    public ProductoNormal(String nombre, double precio) { // Recibe atributos comunes.
        super(nombre, precio); // Inicializa la superclase.
    } // Fin del constructor.
    @Override // Implementa el método abstracto.
    public double precioFinal() { // Calcula el precio sin promoción.
        return getPrecio(); // Usa el getter heredado.
    } // Fin del método.
} // Fin de la clase.
```

**ProductoPromocion.java**

```java
package feip.poo.examen.e23; // Identifica el paquete de esta clase.

public class ProductoPromocion extends Producto { // Producto con promoción.
    public ProductoPromocion(String nombre, double precio) { // Recibe atributos comunes.
        super(nombre, precio); // Inicializa la superclase.
    } // Fin del constructor.
    @Override // Implementa el método abstracto.
    public double precioFinal() { // Aplica el descuento.
        return getPrecio() * 0.85; // Cobra el 85 % del precio base.
    } // Fin del método.
} // Fin de la clase.
```

**Carrito.java**

```java
package feip.poo.examen.e23; // Identifica el paquete de esta clase.

public class Carrito { // Calcula el total de una compra.
    public double total(Producto[] productos) { // Recibe productos de distintos tipos.
        double total = 0; // Inicializa el acumulador.
        for (Producto producto : productos) { // Recorre todos los productos.
            total += producto.precioFinal(); // Aplica el comportamiento polimórfico.
        } // Fin del for.
        return total; // Devuelve el total.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** ProductoNormal("A",100) y ProductoPromocion("B",100) → total 185.0.

### 24 — Sobrecarga y validación: rectángulo

**Rectangulo.java**

```java
package feip.poo.examen.e24; // Identifica el paquete de esta clase.

public class Rectangulo { // Representa un rectángulo válido.
    private double base; // Base mutable mediante redimensionar.
    private double altura; // Altura mutable mediante redimensionar.
    public Rectangulo(double lado) { // Constructor sobrecargado para cuadrados.
        this(lado, lado); // Reutiliza el constructor de dos argumentos.
    } // Fin del constructor.
    public Rectangulo(double base, double altura) { // Constructor principal.
        if (base <= 0 || altura <= 0) { // Valida dimensiones positivas.
            throw new IllegalArgumentException("Dimension invalida"); // Rechaza datos incorrectos.
        } // Fin de la validación.
        this.base = base; // Guarda la base.
        this.altura = altura; // Guarda la altura.
    } // Fin del constructor.
    public double getBase() { // Consulta la base.
        return base; // Devuelve el atributo.
    } // Fin del getter.
    public double getAltura() { // Consulta la altura.
        return altura; // Devuelve el atributo.
    } // Fin del getter.
    public double area() { // Calcula el área actual.
        return base * altura; // Multiplica las dimensiones.
    } // Fin del método.
    public void redimensionar(double factor) { // Escala ambas dimensiones.
        if (factor <= 0) { // Comprueba que el factor sea válido.
            throw new IllegalArgumentException("Factor invalido"); // No cambia el objeto.
        } // Fin de la validación.
        base *= factor; // Escala la base.
        altura *= factor; // Escala la altura.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** new Rectangulo(3) → área 9; redimensionar(2) → área 36.

### 25 — Atributos static: identificadores

**Usuario.java**

```java
package feip.poo.examen.e25; // Identifica el paquete de esta clase.

public class Usuario { // Modelo de usuario con identidad propia.
    private static int siguienteId = 1; // Contador compartido por todas las instancias.
    private final int id; // Identificador único de esta instancia.
    private final String nombre; // Nombre de esta instancia.
    public Usuario(String nombre) { // Construye un nuevo usuario.
        this.nombre = nombre; // Guarda el nombre.
        this.id = siguienteId; // Asigna el identificador disponible.
        siguienteId++; // Reserva el siguiente identificador para otro objeto.
    } // Fin del constructor.
    public int getId() { // Consulta el identificador.
        return id; // Devuelve el id de esta instancia.
    } // Fin del getter.
    public String getNombre() { // Consulta el nombre.
        return nombre; // Devuelve el nombre.
    } // Fin del getter.
    public static int cantidadCreados() { // Consulta el contador de toda la clase.
        return siguienteId - 1; // Resta el id aún no asignado.
    } // Fin del método estático.
} // Fin de la clase.
```

**Ejemplo esperado:** En un proceso nuevo, Usuario("A") → id 1, Usuario("B") → id 2; cantidadCreados() → 2.

### 26 — Composición y listas: pedido

**LineaPedido.java**

```java
package feip.poo.examen.e26; // Identifica el paquete de esta clase.

public class LineaPedido { // Representa un detalle de compra.
    private final String producto; // Nombre del artículo.
    private final int cantidad; // Unidades solicitadas.
    private final double precioUnitario; // Precio por unidad.
    public LineaPedido(String producto, int cantidad, double precioUnitario) { // Inicializa la línea.
        this.producto = producto; // Guarda el nombre.
        this.cantidad = cantidad; // Guarda las unidades.
        this.precioUnitario = precioUnitario; // Guarda el precio.
    } // Fin del constructor.
    public double subtotal() { // Calcula el importe de la línea.
        return cantidad * precioUnitario; // Multiplica unidades por precio.
    } // Fin del método.
} // Fin de la clase.
```

**Pedido.java**

```java
package feip.poo.examen.e26; // Identifica el paquete de esta clase.

import java.util.ArrayList; // Implementación de lista.
import java.util.List; // Interfaz de colección ordenada.
public class Pedido { // Agrupa líneas de compra.
    private final List<LineaPedido> lineas = new ArrayList<>(); // Guarda las líneas internamente.
    public void agregar(LineaPedido linea) { // Recibe una línea inmutable.
        lineas.add(linea); // Añade la referencia a la colección.
    } // Fin del método.
    public double total() { // Calcula el total de todas las líneas.
        double suma = 0; // Acumula subtotales.
        for (LineaPedido linea : lineas) { // Recorre las líneas.
            suma += linea.subtotal(); // Delega el cálculo de cada subtotal.
        } // Fin del for.
        return suma; // Devuelve la suma.
    } // Fin del método.
    public int cantidadLineas() { // Consulta el número de líneas.
        return lineas.size(); // Devuelve el tamaño.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Agregar dos líneas: 2 unidades a 30 y 3 a 10 → total 90.0; cantidadLineas() → 2.

### 27 — Interfaces múltiples: impresora

**Imprimible.java**

```java
package feip.poo.examen.e27; // Identifica el paquete de esta clase.

public interface Imprimible { // Contrato de impresión.
    String imprimir(String texto); // Define la operación.
} // Fin de la interfaz.
```

**Escaneable.java**

```java
package feip.poo.examen.e27; // Identifica el paquete de esta clase.

public interface Escaneable { // Contrato de escaneo.
    String escanear(); // Define la operación.
} // Fin de la interfaz.
```

**Multifuncion.java**

```java
package feip.poo.examen.e27; // Identifica el paquete de esta clase.

public class Multifuncion implements Imprimible, Escaneable { // Cumple dos contratos.
    private String documento; // Documento cargado.
    public Multifuncion(String documento) { // Inicializa el equipo.
        this.documento = documento; // Guarda el documento.
    } // Fin del constructor.
    public void cargar(String documento) { // Reemplaza el documento.
        this.documento = documento; // Actualiza el estado interno.
    } // Fin del método.
    @Override // Implementa Imprimible.
    public String imprimir(String texto) { // Simula la impresión.
        return "Imprimiendo: " + texto; // Devuelve la descripción.
    } // Fin del método.
    @Override // Implementa Escaneable.
    public String escanear() { // Simula el escaneo.
        return "Escaneado: " + documento; // Devuelve la descripción.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Multifuncion("Contrato"); escanear() → "Escaneado: Contrato"; imprimir("Hola") → "Imprimiendo: Hola".

### 28 — Encapsulamiento: array defensivo

**RegistroNotas.java**

```java
package feip.poo.examen.e28; // Identifica el paquete de esta clase.

import java.util.Arrays; // Utilidades para copiar arrays.
public class RegistroNotas { // Encapsula un array mutable.
    private final int[] notas; // Referencia privada al array propio.
    public RegistroNotas(int[] notas) { // Recibe los datos iniciales.
        this.notas = Arrays.copyOf(notas, notas.length); // Evita compartir el array externo.
    } // Fin del constructor.
    public int[] getNotas() { // Permite consultar las notas.
        return Arrays.copyOf(notas, notas.length); // Devuelve una copia defensiva.
    } // Fin del getter.
    public int mayorNota() { // Busca el mayor valor.
        int mayor = Integer.MIN_VALUE; // Inicializa con el menor int posible.
        for (int nota : notas) { // Recorre todas las notas.
            if (nota > mayor) { // Compara con el máximo actual.
                mayor = nota; // Actualiza el máximo.
            } // Fin del if.
        } // Fin del for.
        return mayor; // Devuelve el máximo o el centinela si está vacío.
    } // Fin del método.
    public double promedio() { // Calcula la media.
        if (notas.length == 0) { // Evita dividir por cero.
            return 0.0; // Resultado definido para array vacío.
        } // Fin de la condición.
        double suma = 0; // Acumula en double para evitar división entera.
        for (int nota : notas) { // Recorre las notas.
            suma += nota; // Suma el valor actual.
        } // Fin del for.
        return suma / notas.length; // Calcula el promedio real.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** RegistroNotas([40,80]); cambiar el array original a [100,80] no altera mayorNota() → 80 ni promedio() → 60.0.

### 29 — Herencia, super y estado: transporte

**Vehiculo.java**

```java
package feip.poo.examen.e29; // Identifica el paquete de esta clase.

public class Vehiculo { // Superclase de transporte.
    private final String marca; // Marca del vehículo.
    private int velocidad; // Velocidad mutable.
    public Vehiculo(String marca, int velocidad) { // Inicializa el estado común.
        this.marca = marca; // Guarda la marca.
        this.velocidad = velocidad; // Guarda la velocidad.
    } // Fin del constructor.
    public String getMarca() { // Consulta la marca.
        return marca; // Devuelve el atributo.
    } // Fin del getter.
    public int getVelocidad() { // Consulta la velocidad.
        return velocidad; // Devuelve el atributo.
    } // Fin del getter.
    public void acelerar(int incremento) { // Aumenta la velocidad.
        if (incremento > 0) { // Valida el incremento.
            velocidad += incremento; // Actualiza el estado.
        } // Fin del if.
    } // Fin del método.
    public String descripcion() { // Describe el estado común.
        return marca + ": " + velocidad; // Construye el texto base.
    } // Fin del método.
} // Fin de la clase.
```

**Camion.java**

```java
package feip.poo.examen.e29; // Identifica el paquete de esta clase.

public class Camion extends Vehiculo { // Especializa el vehículo.
    private final int carga; // Atributo exclusivo del camión.
    public Camion(String marca, int velocidad, int carga) { // Inicializa ambos niveles.
        super(marca, velocidad); // Delega el estado común a la superclase.
        this.carga = carga; // Guarda la carga propia.
    } // Fin del constructor.
    public int getCarga() { // Consulta la carga.
        return carga; // Devuelve el atributo.
    } // Fin del getter.
    @Override // Sobrescribe la descripción heredada.
    public String descripcion() { // Agrega información específica.
        return super.descripcion() + " - carga: " + carga; // Reutiliza el texto del padre.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Camion("Ford",20,500); acelerar(10); descripcion() → "Ford: 30 - carga: 500".

### 30 — Integrador: biblioteca de recursos y préstamos

**Prestable.java**

```java
package feip.poo.examen.e30; // Identifica el paquete de esta clase.

public interface Prestable { // Contrato para elementos que se prestan.
    boolean prestar(); // Informa si se pudo realizar el préstamo.
    void devolver(); // Restablece la disponibilidad.
} // Fin de la interfaz.
```

**Recurso.java**

```java
package feip.poo.examen.e30; // Identifica el paquete de esta clase.

public abstract class Recurso implements Prestable { // Base abstracta con estado común.
    private final String titulo; // Título inmutable.
    private boolean prestado = false; // Estado inicial disponible.
    public Recurso(String titulo) { // Inicializa el recurso.
        this.titulo = titulo; // Guarda el título.
    } // Fin del constructor.
    public String getTitulo() { // Consulta el título.
        return titulo; // Devuelve el dato.
    } // Fin del getter.
    public boolean isPrestado() { // Consulta disponibilidad.
        return prestado; // Devuelve el estado actual.
    } // Fin del getter.
    @Override // Implementa la interfaz.
    public boolean prestar() { // Intenta prestar el recurso.
        if (prestado) { // Comprueba si ya fue prestado.
            return false; // Rechaza un segundo préstamo.
        } // Fin del if.
        prestado = true; // Marca el recurso ocupado.
        return true; // Confirma el préstamo.
    } // Fin del método.
    @Override // Implementa la interfaz.
    public void devolver() { // Restablece disponibilidad.
        prestado = false; // Marca el recurso disponible.
    } // Fin del método.
    public abstract int diasPrestamo(); // Cada subtipo define su plazo.
} // Fin de la clase abstracta.
```

**Libro.java**

```java
package feip.poo.examen.e30; // Identifica el paquete de esta clase.

public class Libro extends Recurso { // Recurso de tipo libro.
    public Libro(String titulo) { // Recibe el título.
        super(titulo); // Inicializa el estado heredado.
    } // Fin del constructor.
    @Override // Define el plazo específico.
    public int diasPrestamo() { // Consulta el plazo del libro.
        return 14; // Los libros se prestan 14 días.
    } // Fin del método.
} // Fin de la clase.
```

**Revista.java**

```java
package feip.poo.examen.e30; // Identifica el paquete de esta clase.

public class Revista extends Recurso { // Recurso de tipo revista.
    public Revista(String titulo) { // Recibe el título.
        super(titulo); // Inicializa el estado heredado.
    } // Fin del constructor.
    @Override // Define el plazo específico.
    public int diasPrestamo() { // Consulta el plazo de la revista.
        return 7; // Las revistas se prestan 7 días.
    } // Fin del método.
} // Fin de la clase.
```

**Biblioteca.java**

```java
package feip.poo.examen.e30; // Identifica el paquete de esta clase.

import java.util.ArrayList; // Lista mutable.
import java.util.List; // Interfaz List.
public class Biblioteca { // Administra recursos heterogéneos.
    private final List<Recurso> recursos = new ArrayList<>(); // Colección privada de recursos.
    public void agregar(Recurso recurso) { // Recibe cualquier subtipo de Recurso.
        recursos.add(recurso); // Agrega el objeto a la colección.
    } // Fin del método.
    public List<Recurso> disponibles() { // Filtra recursos libres.
        List<Recurso> resultado = new ArrayList<>(); // Crea una lista nueva.
        for (Recurso recurso : recursos) { // Recorre los recursos en orden.
            if (!recurso.isPrestado()) { // Selecciona los no prestados.
                resultado.add(recurso); // Agrega la referencia al resultado.
            } // Fin del if.
        } // Fin del for.
        return resultado; // Devuelve la lista filtrada.
    } // Fin del método.
    public boolean prestarPorTitulo(String titulo) { // Busca y presta por título.
        for (Recurso recurso : recursos) { // Recorre la colección.
            if (recurso.getTitulo().equalsIgnoreCase(titulo) && !recurso.isPrestado()) { // Verifica título y disponibilidad.
                return recurso.prestar(); // Presta la primera coincidencia disponible.
            } // Fin del if.
        } // Fin del for.
        return false; // No se encontró una coincidencia disponible.
    } // Fin del método.
} // Fin de la clase.
```

**Ejemplo esperado:** Agregar Libro("Java") y Revista("Tech"); prestarPorTitulo("JAVA") → true; disponibles() → solo Tech; prestarPorTitulo("Java") → false.
