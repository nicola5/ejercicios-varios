package semillero;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * UVa 1585 - Score. Cada {@code O} suma tantos puntos como aciertos
 * consecutivos se lleven; una {@code X} reinicia la racha.
 */
public final class PuntajeOX {

    private PuntajeOX() {
    }

    static int calcular(String respuestas) {
        int puntaje = 0;
        int racha = 0;
        for (char respuesta : respuestas.toCharArray()) {
            if (respuesta == 'O') {
                racha++;
                puntaje += racha;
            } else {
                racha = 0;
            }
        }
        return puntaje;
    }

    static void resolver(Scanner entrada, PrintStream salida) {
        int casos = entrada.nextInt();
        for (int i = 0; i < casos; i++) {
            salida.println(calcular(entrada.next()));
        }
    }

    public static void main(String[] args) {
        resolver(new Scanner(System.in), System.out);
    }
}
