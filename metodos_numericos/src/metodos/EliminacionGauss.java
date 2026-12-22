package metodos;

import java.util.Locale;
import java.util.Scanner;

/**
 * Resuelve sistemas de n ecuaciones lineales con n incógnitas mediante
 * eliminación de Gauss con pivoteo parcial y sustitución hacia atrás.
 */
public final class EliminacionGauss {

    /** Relativa al mayor coeficiente, para que no dependa de las unidades. */
    private static final double TOLERANCIA_RELATIVA = 1e-12;

    private EliminacionGauss() {
    }

    /**
     * Resuelve el sistema dado por su matriz aumentada: n filas de n + 1 valores,
     * donde la última columna son los términos independientes. No la modifica.
     *
     * @throws IllegalArgumentException si las dimensiones no son correctas
     * @throws ArithmeticException si el sistema no tiene solución única
     */
    static double[] resolver(double[][] matrizAumentada) {
        double[][] a = copiarValidando(matrizAumentada);
        double tolerancia = mayorCoeficiente(a) * TOLERANCIA_RELATIVA;
        triangular(a, tolerancia);
        return sustituirHaciaAtras(a);
    }

    private static double[][] copiarValidando(double[][] matriz) {
        int n = matriz.length;
        double[][] copia = new double[n][];
        for (int i = 0; i < n; i++) {
            if (matriz[i].length != n + 1) {
                throw new IllegalArgumentException("La matriz aumentada debe ser de n x (n + 1)");
            }
            copia[i] = matriz[i].clone();
        }
        return copia;
    }

    private static double mayorCoeficiente(double[][] a) {
        double mayor = 0;
        for (double[] fila : a) {
            for (int j = 0; j < a.length; j++) {
                mayor = Math.max(mayor, Math.abs(fila[j]));
            }
        }
        return mayor;
    }

    /** Deja en cero los coeficientes que están debajo de la diagonal. */
    private static void triangular(double[][] a, double tolerancia) {
        int n = a.length;
        for (int k = 0; k < n; k++) {
            int pivote = filaDelPivote(a, k);
            if (Math.abs(a[pivote][k]) <= tolerancia) {
                throw new ArithmeticException("El sistema no tiene solución única");
            }
            double[] temporal = a[k];
            a[k] = a[pivote];
            a[pivote] = temporal;

            for (int i = k + 1; i < n; i++) {
                double factor = a[i][k] / a[k][k];
                for (int j = k; j <= n; j++) {
                    a[i][j] -= factor * a[k][j];
                }
            }
        }
    }

    /** Pivoteo parcial: evita dividir por cero y reduce el error de redondeo. */
    private static int filaDelPivote(double[][] a, int columna) {
        int pivote = columna;
        for (int i = columna + 1; i < a.length; i++) {
            if (Math.abs(a[i][columna]) > Math.abs(a[pivote][columna])) {
                pivote = i;
            }
        }
        return pivote;
    }

    private static double[] sustituirHaciaAtras(double[][] a) {
        int n = a.length;
        double[] x = new double[n];
        for (int i = n - 1; i >= 0; i--) {
            double suma = a[i][n];
            for (int j = i + 1; j < n; j++) {
                suma -= a[i][j] * x[j];
            }
            x[i] = suma / a[i][i];
        }
        return x;
    }

    public static void main(String[] args) {
        // Locale.ROOT: los decimales se escriben con punto en cualquier sistema.
        Scanner entrada = new Scanner(System.in).useLocale(Locale.ROOT);
        System.out.println("Cantidad de ecuaciones:");
        int n = entrada.nextInt();
        if (n < 1) {
            System.out.println("La cantidad debe ser un entero positivo");
            return;
        }

        double[][] matriz = new double[n][n + 1];
        System.out.println("Matriz aumentada, fila por fila (" + (n + 1) + " valores por fila):");
        for (double[] fila : matriz) {
            for (int j = 0; j < fila.length; j++) {
                fila[j] = entrada.nextDouble();
            }
        }

        try {
            double[] x = resolver(matriz);
            for (int i = 0; i < x.length; i++) {
                System.out.printf(Locale.ROOT, "x%d = %.6f%n", i + 1, x[i]);
            }
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
