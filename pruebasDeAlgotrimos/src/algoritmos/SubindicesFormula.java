package algoritmos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Extrae los subíndices de una fórmula química: {@code C6H12O6} da 6, 12 y 6. */
public final class SubindicesFormula {

    private static final Pattern NUMERO = Pattern.compile("[0-9]+");

    private SubindicesFormula() {
    }

    static List<Integer> extraer(String formula) {
        List<Integer> subindices = new ArrayList<>();
        Matcher numeros = NUMERO.matcher(formula);
        while (numeros.find()) {
            subindices.add(Integer.valueOf(numeros.group()));
        }
        return subindices;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Escriba una fórmula química (por ejemplo, H2):");
        for (int subindice : extraer(entrada.next())) {
            System.out.println(subindice);
        }
    }
}
