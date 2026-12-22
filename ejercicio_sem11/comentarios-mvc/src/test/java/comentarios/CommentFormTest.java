package comentarios;

import static org.junit.jupiter.api.Assertions.assertEquals;

import javax.validation.Validation;
import javax.validation.Validator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CommentFormTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @ParameterizedTest
    @CsvSource(nullValues = "NULL", value = {
        "a, true",
        "Hola123, true",
        "1234567890, true",     // 10 caracteres: el máximo
        "12345678901, false",
        "'', false",
        "NULL, false",
        "hola mundo, false",
        "<script>, false",
    })
    void validaElComentario(String comentario, boolean valido) {
        CommentForm form = new CommentForm();
        form.setComment(comentario);
        assertEquals(valido, validator.validate(form).isEmpty());
    }
}
