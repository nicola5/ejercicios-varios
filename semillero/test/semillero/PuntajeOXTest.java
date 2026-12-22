package semillero;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PuntajeOXTest {

    @ParameterizedTest
    @CsvSource({"O, 1", "X, 0", "XXXX, 0", "OOO, 6", "OOXO, 4", "'', 0"})
    void calculaElPuntaje(String respuestas, int esperado) {
        assertEquals(esperado, PuntajeOX.calcular(respuestas));
    }

    @Test
    void resuelveVariosCasos() {
        String entrada = "5\nOOXXOXXOOO\nOOXXOOXXOO\nOXOXOXOXOXOXOX\nOOOOOOOOOO\nOOOOXOOOOXOOOOX\n";
        assertEquals("10\n9\n7\n55\n30\n", Consola.ejecutar(PuntajeOX::resolver, entrada));
    }
}
