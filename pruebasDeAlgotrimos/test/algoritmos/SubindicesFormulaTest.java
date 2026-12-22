package algoritmos;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Collections;
import org.junit.jupiter.api.Test;

class SubindicesFormulaTest {

    @Test
    void extraeUnSubindice() {
        assertEquals(Collections.singletonList(2), SubindicesFormula.extraer("H2"));
    }

    @Test
    void extraeVariosSubindicesEnOrden() {
        assertEquals(Arrays.asList(2, 4), SubindicesFormula.extraer("H2SO4"));
    }

    @Test
    void leeCompletosLosSubindicesDeVariasCifras() {
        assertEquals(Arrays.asList(6, 12, 6), SubindicesFormula.extraer("C6H12O6"));
        assertEquals(Arrays.asList(10, 22), SubindicesFormula.extraer("C10H22"));
    }

    @Test
    void sinSubindicesDevuelveUnaListaVacia() {
        assertEquals(Collections.emptyList(), SubindicesFormula.extraer("NaCl"));
    }
}
