package ejercicios;

import java.util.Random;

/**
 * Parcial: genera una tabla de 6x4 con valores al azar, la reduce a una de 6x2
 * sumando columnas vecinas, luego a una de 3x2 sumando filas vecinas, y resume
 * la última (pares, impares, mayor, menor y sumatoria).
 */
public final class TablasParcial {

    private static final int FILAS = 6;
    private static final int COLUMNAS = 4;
    private static final int VALOR_MINIMO = 350;
    private static final int CANTIDAD_VALORES = 30;

    private TablasParcial() {
    }

    /** Estadísticas de una tabla. Las posiciones empiezan en 0. */
    static final class Resumen {
        int pares;
        int impares;
        int sumatoria;
        int mayor = Integer.MIN_VALUE;
        int filaMayor;
        int columnaMayor;
        int menor = Integer.MAX_VALUE;
        int filaMenor;
        int columnaMenor;
    }

    static int[][] generar(Random azar) {
        int[][] tabla = new int[FILAS][COLUMNAS];
        for (int[] fila : tabla) {
            for (int j = 0; j < fila.length; j++) {
                fila[j] = VALOR_MINIMO + azar.nextInt(CANTIDAD_VALORES);
            }
        }
        return tabla;
    }

    /** Suma las columnas de dos en dos; la cantidad de columnas debe ser par. */
    static int[][] sumarColumnasVecinas(int[][] tabla) {
        int[][] resultado = new int[tabla.length][tabla[0].length / 2];
        for (int i = 0; i < resultado.length; i++) {
            for (int j = 0; j < resultado[i].length; j++) {
                resultado[i][j] = tabla[i][2 * j] + tabla[i][2 * j + 1];
            }
        }
        return resultado;
    }

    /** Suma las filas de dos en dos; la cantidad de filas debe ser par. */
    static int[][] sumarFilasVecinas(int[][] tabla) {
        int[][] resultado = new int[tabla.length / 2][tabla[0].length];
        for (int i = 0; i < resultado.length; i++) {
            for (int j = 0; j < resultado[i].length; j++) {
                resultado[i][j] = tabla[2 * i][j] + tabla[2 * i + 1][j];
            }
        }
        return resultado;
    }

    /** Si el mayor o el menor se repite, conserva la primera posición. */
    static Resumen resumir(int[][] tabla) {
        Resumen resumen = new Resumen();
        for (int i = 0; i < tabla.length; i++) {
            for (int j = 0; j < tabla[i].length; j++) {
                int valor = tabla[i][j];
                if (valor % 2 == 0) {
                    resumen.pares++;
                } else {
                    resumen.impares++;
                }
                if (valor > resumen.mayor) {
                    resumen.mayor = valor;
                    resumen.filaMayor = i;
                    resumen.columnaMayor = j;
                }
                if (valor < resumen.menor) {
                    resumen.menor = valor;
                    resumen.filaMenor = i;
                    resumen.columnaMenor = j;
                }
                resumen.sumatoria += valor;
            }
        }
        return resumen;
    }

    private static void imprimir(String titulo, int[][] tabla) {
        System.out.println(titulo);
        for (int[] fila : tabla) {
            for (int valor : fila) {
                System.out.print(valor + "  ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] primera = generar(new Random());
        int[][] segunda = sumarColumnasVecinas(primera);
        int[][] tercera = sumarFilasVecinas(segunda);
        imprimir("Primera tabla", primera);
        imprimir("Segunda tabla", segunda);
        imprimir("Tercera tabla", tercera);

        Resumen r = resumir(tercera);
        System.out.println("Los pares son " + r.pares + " y los impares son " + r.impares);
        System.out.println("El mayor está en la posición " + (r.filaMayor + 1) + ","
                + (r.columnaMayor + 1) + " y es el número " + r.mayor);
        System.out.println("El menor está en la posición " + (r.filaMenor + 1) + ","
                + (r.columnaMenor + 1) + " y es el número " + r.menor);
        System.out.println("La sumatoria es igual a " + r.sumatoria);
    }
}
