package calidadsa.calidad_psm;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SmokeTest {

    @Test
    void mainMuestraSalidaInicial() {
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
            Calidad_PSM.main(new String[0]);
        } finally {
            System.setOut(salidaOriginal);
        }

        assertEquals("Hello World!", buffer.toString(StandardCharsets.UTF_8).trim());
    }
}
