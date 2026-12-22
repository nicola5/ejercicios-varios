package ejercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TrianguloAsteriscosTest {

    @Test
    void cadaFilaTieneUnAsteriscoMasQueLaAnterior() {
        assertEquals("*\n**\n***\n****\n*****\n", TrianguloAsteriscos.dibujar(5));
    }

    @Test
    void alturaCeroNoDibujaNada() {
        assertEquals("", TrianguloAsteriscos.dibujar(0));
    }
}
