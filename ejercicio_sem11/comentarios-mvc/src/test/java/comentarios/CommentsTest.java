package comentarios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class CommentsTest {

    private final Comments comments = new Comments();

    @Test
    void empiezaSinComentarios() {
        assertTrue(comments.getComments().isEmpty());
    }

    @Test
    void conservaElOrdenDeLosComentarios() {
        comments.addComment("hola");
        comments.addComment("mundo");
        assertEquals(Arrays.asList("hola", "mundo"), comments.getComments());
    }

    @Test
    void laListaNoSePuedeModificarDesdeAfuera() {
        assertThrows(UnsupportedOperationException.class, () -> comments.getComments().add("x"));
    }
}
