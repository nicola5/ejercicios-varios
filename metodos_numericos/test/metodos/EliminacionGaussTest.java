package metodos;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;

class EliminacionGaussTest {

    private static final double DELTA = 1e-9;

    private static void verificar(double[] esperado, double[][] matriz) {
        assertArrayEquals(esperado, EliminacionGauss.resolver(matriz), DELTA);
    }

    @Test
    void resuelveUnaEcuacion() {
        verificar(new double[] {2}, new double[][] {{2, 4}});
    }

    @Test
    void resuelveUnSistemaDe3x3() {
        verificar(new double[] {2, 3, -1},
                new double[][] {{2, 1, -1, 8}, {-3, -1, 2, -11}, {-2, 1, 2, -3}});
    }

    @Test
    void intercambiaFilasSiElPivoteEsCero() {
        verificar(new double[] {2, 3}, new double[][] {{0, 1, 3}, {1, 0, 2}});
    }

    @Test
    void evitaPivotesMuyPequenos() {
        verificar(new double[] {1, 1}, new double[][] {{1e-20, 1, 1}, {1, 1, 2}});
    }

    @Test
    void admiteCoeficientesMuyPequenos() {
        verificar(new double[] {2, 3}, new double[][] {{1e-15, 0, 2e-15}, {0, 1e-15, 3e-15}});
    }

    @Test
    void laSolucionCumpleLasEcuacionesDeUnSistemaGrande() {
        int n = 30;
        Random azar = new Random(1);
        double[][] matriz = new double[n][n + 1];
        for (double[] fila : matriz) {
            for (int j = 0; j <= n; j++) {
                fila[j] = azar.nextDouble() * 20 - 10;
            }
        }

        double[] x = EliminacionGauss.resolver(matriz);

        for (double[] fila : matriz) {
            double suma = 0;
            for (int j = 0; j < n; j++) {
                suma += fila[j] * x[j];
            }
            assertEquals(fila[n], suma, DELTA);
        }
    }

    @Test
    void rechazaSistemasSinSolucionUnica() {
        double[][] infinitasSoluciones = {{1, 2, 3}, {2, 4, 6}};
        double[][] sinSolucion = {{1, 2, 3}, {2, 4, 7}};
        assertThrows(ArithmeticException.class, () -> EliminacionGauss.resolver(infinitasSoluciones));
        assertThrows(ArithmeticException.class, () -> EliminacionGauss.resolver(sinSolucion));
    }

    @Test
    void rechazaDimensionesIncorrectas() {
        double[][] sinTerminosIndependientes = {{1, 2}, {3, 4}};
        assertThrows(IllegalArgumentException.class,
                () -> EliminacionGauss.resolver(sinTerminosIndependientes));
    }

    @Test
    void noModificaLaMatrizRecibida() {
        double[][] matriz = {{0, 1, 3}, {1, 0, 2}};
        EliminacionGauss.resolver(matriz);
        assertArrayEquals(new double[][] {{0, 1, 3}, {1, 0, 2}}, matriz);
    }
}
