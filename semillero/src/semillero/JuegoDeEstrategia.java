package semillero;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * Juego de estrategia: con los puntos de J jugadores en R rondas, indica quién
 * gana. En caso de empate gana el último jugador que alcanzó el máximo en el
 * orden de juego. Hay varios casos de prueba hasta el fin de la entrada.
 */
public final class JuegoDeEstrategia {

    private JuegoDeEstrategia() {
    }

    /** Devuelve el número del ganador, contando desde 1. */
    static int ganador(int[] puntajes) {
        int ganador = 0;
        for (int i = 1; i < puntajes.length; i++) {
            // Con >= los empates favorecen al jugador de turno más tardío.
            if (puntajes[i] >= puntajes[ganador]) {
                ganador = i;
            }
        }
        return ganador + 1;
    }

    static void resolver(Scanner entrada, PrintStream salida) {
        while (entrada.hasNextInt()) {
            int jugadores = entrada.nextInt();
            int rondas = entrada.nextInt();
            int[] puntajes = new int[jugadores];
            for (int ronda = 0; ronda < rondas; ronda++) {
                for (int jugador = 0; jugador < jugadores; jugador++) {
                    puntajes[jugador] += entrada.nextInt();
                }
            }
            salida.println(ganador(puntajes));
        }
    }

    public static void main(String[] args) {
        resolver(new Scanner(System.in), System.out);
    }
}
