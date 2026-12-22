package semillero;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * UVa 11044 - Searching for Nessy. Mínimo de sonares para vigilar una
 * cuadrícula de n x m: cada uno cubre un bloque de 3x3 y el borde no se vigila.
 */
public final class BuscandoANessy {

    private static final int LADO_SONAR = 3;

    private BuscandoANessy() {
    }

    static int contarSonares(int filas, int columnas) {
        return (filas / LADO_SONAR) * (columnas / LADO_SONAR);
    }

    static void resolver(Scanner entrada, PrintStream salida) {
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            salida.println(contarSonares(entrada.nextInt(), entrada.nextInt()));
        }
    }

    public static void main(String[] args) {
        resolver(new Scanner(System.in), System.out);
    }
}
