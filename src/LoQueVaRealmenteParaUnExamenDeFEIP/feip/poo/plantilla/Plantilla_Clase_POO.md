# Plantilla de una clase Java — POO

Esta plantilla se encuentra aparte de los ejercicios. Guardala como `PlantillaClase.java` dentro de `feip/poo/plantilla` de tu raíz de código fuente.

```java
package feip.poo.plantilla; // Nombre del paquete (debe coincidir con la carpeta).

public class PlantillaClase { // Declara una clase pública.

    private String nombre; // Atributo privado de instancia.
    private int cantidad; // Guarda el estado del objeto.

    public PlantillaClase(String nombre, int cantidad) { // Constructor: no tiene tipo de retorno.
        this.nombre = nombre; // Distingue el atributo del parámetro.
        this.cantidad = cantidad; // Inicializa la cantidad.
    } // Fin del constructor.

    public String getNombre() { // Getter para consultar el nombre.
        return nombre; // Retorna el atributo.
    } // Fin del getter.

    public void setNombre(String nombre) { // Setter para cambiar el nombre.
        this.nombre = nombre; // Modifica el atributo de la instancia.
    } // Fin del setter.

    public int getCantidad() { // Getter para consultar la cantidad.
        return cantidad; // Retorna el estado actual.
    } // Fin del getter.

    public void setCantidad(int cantidad) { // Setter para cambiar la cantidad.
        this.cantidad = cantidad; // Actualiza el estado.
    } // Fin del setter.

    public int calcularDoble() { // Método con retorno de tipo int.
        return cantidad * 2; // Calcula y devuelve el doble sin cambiar el objeto.
    } // Fin del método.

    public void incrementar(int incremento) { // Método sin retorno.
        if (incremento > 0) { // Verifica que el incremento sea positivo.
            cantidad += incremento; // Modifica el estado del objeto.
        } // Fin del if.
    } // Fin del método.

    public void mostrar() { // Método sin retorno que imprime.
        System.out.println(nombre + ": " + cantidad); // Muestra el estado en consola.
    } // Fin del método.
} // Fin de la clase.
```

## Cómo se utiliza

```java
PlantillaClase objeto = new PlantillaClase("Java", 5);
int doble = objeto.calcularDoble(); // 10: no modifica el objeto.
objeto.incrementar(3); // Modifica cantidad a 8.
objeto.mostrar(); // Imprime Java: 8.
```

| Concepto | Función |
|---|---|
| `private` | Encapsula atributos. |
| Constructor | Inicializa el objeto, tiene el mismo nombre de la clase y no declara retorno (ni void). |
| `this` | Referencia al objeto actual. |
| Getter | Consulta un atributo mediante return. |
| Setter | Cambia un atributo; normalmente void. |
| Método con retorno | Devuelve un valor del tipo declarado. |
| Método void | No devuelve un valor; puede modificar el estado o imprimir. |
| `extends` | Hereda de una clase. |
| `implements` | Implementa una interfaz. |
| `super(...)` | Invoca el constructor padre. |
| `@Override` | Verifica la sobrescritura de un método. |

No todos los atributos necesitan setter: por ejemplo, un identificador o saldo puede requerir reglas de negocio. Una clase puede tener métodos de comportamiento además de getters y setters.
