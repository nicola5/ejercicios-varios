package ejercicios;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;
import org.junit.jupiter.api.Test;

class TablasParcialTest {

    @Test
    void generaUnaTablaDe6x4ConValoresEntre350Y379() {
        int[][] tabla = TablasParcial.generar(new Random(1));

        assertEquals(6, tabla.length);
        for (int[] fila : tabla) {
            assertEquals(4, fila.length);
            for (int valor : fila) {
                assertTrue(valor >= 350 && valor <= 379, "fuera de rango: " + valor);
            }
        }
    }

    @Test
    void sumaColumnasVecinas() {
        int[][] tabla = {{1, 2, 3, 4}, {5, 6, 7, 8}};
        assertArrayEquals(new int[][] {{3, 7}, {11, 15}}, TablasParcial.sumarColumnasVecinas(tabla));
    }

    @Test
    void sumaFilasVecinas() {
        int[][] tabla = {{1, 2}, {3, 4}, {5, 6}, {7, 8}};
        assertArrayEquals(new int[][] {{4, 6}, {12, 14}}, TablasParcial.sumarFilasVecinas(tabla));
    }

    @Test
    void resumeLaTabla() {
        TablasParcial.Resumen r = TablasParcial.resumir(new int[][] {{5, 8}, {2, 9}, {4, 7}});

        assertEquals(3, r.pares);
        assertEquals(3, r.impares);
        assertEquals(35, r.sumatoria);
        assertEquals(9, r.mayor);
        assertEquals(1, r.filaMayor);
        assertEquals(1, r.columnaMayor);
        assertEquals(2, r.menor);
        assertEquals(1, r.filaMenor);
        assertEquals(0, r.columnaMenor);
    }

    @Test
    void resumeValoresNegativosYMayoresA9999() {
        TablasParcial.Resumen negativos = TablasParcial.resumir(new int[][] {{-5, -3}});
        assertEquals(-3, negativos.mayor);
        assertEquals(2, negativos.impares);

        assertEquals(10000, TablasParcial.resumir(new int[][] {{10000, 20000}}).menor);
    }

    @Test
    void siSeRepiteElMayorConservaLaPrimeraPosicion() {
        TablasParcial.Resumen r = TablasParcial.resumir(new int[][] {{1, 9}, {9, 1}});
        assertEquals(0, r.filaMayor);
        assertEquals(1, r.columnaMayor);
    }
}
