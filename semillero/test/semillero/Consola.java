package semillero;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import java.util.function.BiConsumer;

/** Ejecuta la solución de un problema con una entrada dada y captura su salida. */
final class Consola {

    private Consola() {
    }

    static String ejecutar(BiConsumer<Scanner, PrintStream> solucion, String entrada) {
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        PrintStream impresora = new PrintStream(salida);
        solucion.accept(new Scanner(entrada), impresora);
        impresora.flush();
        return salida.toString().replace("\r\n", "\n");
    }
}
