# Semillero

Soluciones en Java a problemas de programación competitiva. Leen los casos por la
entrada estándar y escriben la respuesta en la salida estándar.

| Clase | Problema |
|---|---|
| `PuntajeOX` | UVa 1585 - Score |
| `BuscandoANessy` | UVa 11044 - Searching for Nessy |
| `MultiploDeOnce` | UVa 10929 - You can say 11 |
| `SaltosDeMario` | UVa 11764 - Jumping Mario |
| `JuegoDeEstrategia` | Ganador de un juego por rondas; los empates los gana el último jugador |

## Uso

Requiere Maven y un JDK 8 o superior.

```
mvn test
java -cp target/classes semillero.PuntajeOX < entrada.txt
```

Para enviar una solución a un juez en línea hay que quitar la línea `package` y
llamar `Main` a la clase.

## Incompletos

La carpeta `incompletos/` guarda dos intentos que no terminan (ciclos infinitos) y
que no se compilan: `E.java`, sin resolver, y `JavaApplication16.java`, una primera
versión de `MultiploDeOnce`.

## Contexto

Semillero de programación competitiva de la universidad.
