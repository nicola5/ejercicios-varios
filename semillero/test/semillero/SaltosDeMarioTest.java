package semillero;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SaltosDeMarioTest {

    @Test
    void resuelveVariosCasos() {
        String entrada = "3\n8\n1 4 2 2 3 5 3 4\n1\n9\n5\n1 2 3 4 5\n";
        assertEquals("Case 1: 4 2\nCase 2: 0 0\nCase 3: 4 0\n",
                Consola.ejecutar(SaltosDeMario::resolver, entrada));
    }

    @Test
    void murosDeIgualAlturaNoCuentanComoSalto() {
        assertArrayEquals(new int[] {0, 0}, SaltosDeMario.contarSaltos(new int[] {3, 3, 3}));
    }

    @Test
    void cuentaElUltimoSalto() {
        assertArrayEquals(new int[] {0, 2}, SaltosDeMario.contarSaltos(new int[] {5, 3, 1}));
    }
}
