package semillero;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BuscandoANessyTest {

    @Test
    void resuelveVariosCasos() {
        assertEquals("4\n4\n12\n", Consola.ejecutar(BuscandoANessy::resolver, "3\n6 6\n7 7\n9 13\n"));
    }

    @Test
    void filasYColumnasSeCuentanPorSeparado() {
        assertEquals(6, BuscandoANessy.contarSonares(8, 11));
        assertEquals(6, BuscandoANessy.contarSonares(11, 8));
    }
}
