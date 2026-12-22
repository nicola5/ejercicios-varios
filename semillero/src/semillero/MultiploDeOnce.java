package semillero;

import java.io.PrintStream;
import java.math.BigInteger;
import java.util.Scanner;

/**
 * UVa 10929 - You can say 11. Los números pueden tener hasta 1000 dígitos,
 * por eso se usa {@link BigInteger}. La entrada termina con un 0.
 */
public final class MultiploDeOnce {

    private static final BigInteger ONCE = BigInteger.valueOf(11);
    private static final String FIN = "0";

    private MultiploDeOnce() {
    }

    static boolean esMultiplo(String numero) {
        return new BigInteger(numero).mod(ONCE).signum() == 0;
    }

    static void resolver(Scanner entrada, PrintStream salida) {
        while (entrada.hasNext()) {
            String numero = entrada.next();
            if (numero.equals(FIN)) {
                return;
            }
            salida.println(numero + (esMultiplo(numero) ? " is" : " is not") + " a multiple of 11.");
        }
    }

    public static void main(String[] args) {
        resolver(new Scanner(System.in), System.out);
    }
}
