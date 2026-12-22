package ejercicios;

/** Dibuja un triángulo rectángulo de asteriscos usando ciclos {@code for} anidados. */
public final class TrianguloAsteriscos {

    private static final int ALTURA = 5;

    private TrianguloAsteriscos() {
    }

    /** Devuelve el triángulo: la fila {@code i} tiene {@code i} asteriscos. */
    static String dibujar(int altura) {
        StringBuilder triangulo = new StringBuilder();
        for (int fila = 1; fila <= altura; fila++) {
            for (int columna = 1; columna <= fila; columna++) {
                triangulo.append('*');
            }
            triangulo.append('\n');
        }
        return triangulo.toString();
    }

    public static void main(String[] args) {
        System.out.print(dibujar(ALTURA));
    }
}
