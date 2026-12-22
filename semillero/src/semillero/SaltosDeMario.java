package semillero;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * UVa 11764 - Jumping Mario. Cuenta los saltos hacia arriba y hacia abajo al
 * recorrer una fila de muros; entre muros de igual altura no se cuenta salto.
 */
public final class SaltosDeMario {

    private SaltosDeMario() {
    }

    /** Devuelve {@code {subidas, bajadas}}. */
    static int[] contarSaltos(int[] muros) {
        int subidas = 0;
        int bajadas = 0;
        for (int i = 1; i < muros.length; i++) {
            if (muros[i] > muros[i - 1]) {
                subidas++;
            } else if (muros[i] < muros[i - 1]) {
                bajadas++;
            }
        }
        return new int[] {subidas, bajadas};
    }

    static void resolver(Scanner entrada, PrintStream salida) {
        int casos = entrada.nextInt();
        for (int caso = 1; caso <= casos; caso++) {
            int[] muros = new int[entrada.nextInt()];
            for (int i = 0; i < muros.length; i++) {
                muros[i] = entrada.nextInt();
            }
            int[] saltos = contarSaltos(muros);
            salida.println("Case " + caso + ": " + saltos[0] + " " + saltos[1]);
        }
    }

    public static void main(String[] args) {
        resolver(new Scanner(System.in), System.out);
    }
}
