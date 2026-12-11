| Instrucción | Excepción posible |
|---|---|
| `throw new IllegalArgumentException()` | `IllegalArgumentException` |
| `Integer.parseInt(texto)` | `NumberFormatException` |
| `cantidades[numero]` | `ArrayIndexOutOfBoundsException` |
| `gramos / valor` | `ArithmeticException` |
| Acceder a un array nulo | `NullPointerException` |



| Gramos | Array | String | Resultado |
|---:|---|---|---|
| 100 | `{10, 20}` | `"0"` | Resultado: 10 |
| -5 | `{10, 20}` | `"0"` | Gramos incorrectos |
| 100 | `{10, 20}` | `"hola"` | Formato incorrecto |
| 100 | `{10, 20}` | `"8"` | Posicion incorrecta |
| 100 | `{0, 20}` | `"0"` | Error aritmetico |
| 100 | `null` | `"0"` | Array nulo |