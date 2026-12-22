package semillero;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import org.junit.jupiter.api.Test;

class MultiploDeOnceTest {

    @Test
    void resuelveHastaEncontrarElCero() {
        String entrada = "112233\n2937\n112234\n0\n11\n";
        String esperado = "112233 is a multiple of 11.\n"
                + "2937 is a multiple of 11.\n"
                + "112234 is not a multiple of 11.\n";
        assertEquals(esperado, Consola.ejecutar(MultiploDeOnce::resolver, entrada));
    }

    @Test
    void terminaAunqueFalteElCeroFinal() {
        assertEquals("11 is a multiple of 11.\n", Consola.ejecutar(MultiploDeOnce::resolver, "11\n"));
    }

    @Test
    void admiteNumerosDeMilDigitos() {
        String milUnos = String.join("", Collections.nCopies(1000, "1"));
        assertTrue(MultiploDeOnce.esMultiplo(milUnos));
        assertFalse(MultiploDeOnce.esMultiplo(milUnos.substring(1)));
    }
}
