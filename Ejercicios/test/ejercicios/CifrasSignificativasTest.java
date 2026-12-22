package ejercicios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class CifrasSignificativasTest {

    @ParameterizedTest
    @CsvSource({
        "2.5, 2",
        "1.20, 3",      // los ceros finales cuentan
        "1.05, 3",      // los ceros intermedios cuentan
        "0.05, 1",      // los ceros a la izquierda no
        "007, 1",
        "-5, 1",        // el signo no es una cifra
        "+3.1, 2",
        ".5, 1",
        "5., 1",
        "0.0, 0",
    })
    void cuentaCifrasSignificativas(String numero, int esperado) {
        assertEquals(esperado, CifrasSignificativas.contar(numero));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", ".", "abc", "1e5", "5f", "NaN", "1.2.3", "1,5"})
    void rechazaTextoQueNoEsUnDecimalSimple(String texto) {
        assertThrows(NumberFormatException.class, () -> CifrasSignificativas.contar(texto));
        assertThrows(NumberFormatException.class, () -> CifrasSignificativas.sumar(texto, "1"));
        assertThrows(NumberFormatException.class, () -> CifrasSignificativas.multiplicar("1", texto));
    }

    @ParameterizedTest
    @CsvSource({
        "2.5, 3.15, 5.7",      // 5.65 redondeado a un decimal
        "9.99, 0.5, 10.5",
        "0.05, 2, 2",
        "1.20, 1.30, 2.50",
        "-1.5, 1.5, 0.0",
    })
    void laSumaConservaLosDecimalesDelMenosPreciso(String a, String b, String esperado) {
        assertEquals(esperado, CifrasSignificativas.sumar(a, b));
    }

    @ParameterizedTest
    @CsvSource({
        "2.5, 3.15, 7.9",      // 7.875 con dos cifras
        "0.05, 2, 0.1",
        "2.0, 3.0, 6.0",
        "25, 41, 1000",        // 1025 con dos cifras
        "-2.5, 3.15, -7.9",
        "0, 3.15, 0",
    })
    void elProductoConservaLasCifrasDelMenosPreciso(String a, String b, String esperado) {
        assertEquals(esperado, CifrasSignificativas.multiplicar(a, b));
    }
}
