package semillero;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JuegoDeEstrategiaTest {

    @Test
    void resuelveVariosCasosHastaElFinDeLaEntrada() {
        String entrada = "3 3\n1 1 1\n1 2 2\n3 3 1\n2 3\n1 0\n1 1\n2 2\n";
        assertEquals("2\n1\n", Consola.ejecutar(JuegoDeEstrategia::resolver, entrada));
    }

    @Test
    void enCasoDeEmpateGanaElUltimo() {
        assertEquals(3, JuegoDeEstrategia.ganador(new int[] {7, 2, 7}));
    }

    @Test
    void unSoloJugadorSiempreGana() {
        assertEquals(1, JuegoDeEstrategia.ganador(new int[] {0}));
    }
}
