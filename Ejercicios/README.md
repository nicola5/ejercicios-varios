# Ejercicios

Ejercicios de introducción a la programación en Java, por consola.

| Clase | Qué hace |
|---|---|
| `TrianguloAsteriscos` | Dibuja un triángulo con ciclos `for` anidados |
| `PagoTaxi` | Indica si el dinero de dos personas alcanza para un taxi |
| `ContadorCifras` | Cuenta las cifras significativas de un número |
| `CifrasSignificativas` | Suma y multiplica dos números aplicando las reglas de cifras significativas |
| `TablasParcial` | Reduce una tabla de 6x4 a una de 3x2 y calcula pares, mayor, menor y sumatoria |

En las cifras significativas, la suma se redondea a la menor cantidad de decimales
y el producto a la menor cantidad de cifras (2.5 + 3.15 = 5.7; 2.5 × 3.15 = 7.9).

## Uso

Requiere Maven y un JDK 8 o superior.

```
mvn test
java -cp target/classes ejercicios.PagoTaxi
```

## Contexto

Primeros semestres de Ingeniería de Sistemas (~2015).
