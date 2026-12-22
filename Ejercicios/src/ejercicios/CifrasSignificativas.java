package ejercicios;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * Suma y multiplica dos números aplicando las reglas de cifras significativas.
 *
 * <p>Los números se reciben como texto porque los ceros finales importan:
 * {@code 1.20} tiene tres cifras significativas y {@code 1.2} tiene dos.
 */
public final class CifrasSignificativas {

    private static final Pattern NUMERO_DECIMAL = Pattern.compile("[+-]?(\\d+\\.?\\d*|\\.\\d+)");

    private CifrasSignificativas() {
    }

    /**
     * Cuenta las cifras desde la primera distinta de cero. El signo, el punto y
     * los ceros a la izquierda no cuentan; el cero tiene 0 cifras.
     *
     * @throws NumberFormatException si el texto no es un número decimal simple
     */
    static int contar(String numero) {
        validar(numero);
        String digitos = numero.replaceAll("\\D", "");
        return digitos.replaceFirst("^0+", "").length();
    }

    /** Suma y redondea a la menor cantidad de decimales de los operandos. */
    static String sumar(String a, String b) {
        BigDecimal x = convertir(a);
        BigDecimal y = convertir(b);
        int decimales = Math.min(x.scale(), y.scale());
        return x.add(y).setScale(decimales, RoundingMode.HALF_UP).toPlainString();
    }

    /** Multiplica y redondea a la menor cantidad de cifras significativas de los operandos. */
    static String multiplicar(String a, String b) {
        BigDecimal producto = convertir(a).multiply(convertir(b));
        if (producto.signum() == 0) {
            return "0";
        }
        int cifras = Math.min(contar(a), contar(b));
        return producto.round(new MathContext(cifras, RoundingMode.HALF_UP)).toPlainString();
    }

    private static BigDecimal convertir(String numero) {
        validar(numero);
        return new BigDecimal(numero.trim());
    }

    private static void validar(String numero) {
        if (!NUMERO_DECIMAL.matcher(numero.trim()).matches()) {
            throw new NumberFormatException("No es un número decimal: " + numero);
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduzca el primer número:");
        String a = entrada.nextLine();
        System.out.println("Introduzca el segundo número:");
        String b = entrada.nextLine();
        try {
            System.out.println("El primer número tiene " + contar(a) + " cifras significativas");
            System.out.println("El segundo número tiene " + contar(b) + " cifras significativas");
            System.out.println("Suma: " + sumar(a, b));
            System.out.println("Multiplicación: " + multiplicar(a, b));
        } catch (NumberFormatException e) {
            System.out.println("Revise el formato de los números introducidos");
        }
    }
}
