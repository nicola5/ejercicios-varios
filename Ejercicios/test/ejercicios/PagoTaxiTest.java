package ejercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PagoTaxiTest {

    @ParameterizedTest
    @CsvSource({
        "3000, 5000, 7000, true",
        "3000, 4000, 7000, true",   // justo lo necesario
        "3000, 3999, 7000, false",
        "0, 0, 1, false",
        "2000000000, 2000000000, 5000, true",   // la suma no cabe en un int
    })
    void comparaElDineroReunidoConElValorDeLaCarrera(int a, int b, int carrera, boolean esperado) {
        assertEquals(esperado, PagoTaxi.alcanza(a, b, carrera));
    }
}
