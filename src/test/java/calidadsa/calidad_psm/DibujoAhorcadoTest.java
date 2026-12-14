package calidadsa.calidad_psm;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DibujoAhorcadoTest {

    @Test
    void devuelveSieteEtapasDistintasDeCeroASeis() {
        Set<String> dibujos = new HashSet<>();

        for (int fallos = 0; fallos <= Partida.MAX_INTENTOS; fallos++) {
            String dibujo = DibujoAhorcado.obtenerDibujo(fallos);
            assertNotNull(dibujo);
            assertFalse(dibujo.isBlank());
            dibujos.add(dibujo);
        }

        assertEquals(7, dibujos.size());
    }

    @Test
    void etapaInicialNoTieneCabezaYEtapaFinalTieneFiguraCompleta() {
        String inicial = DibujoAhorcado.obtenerDibujo(0);
        String finalAhorcado = DibujoAhorcado.obtenerDibujo(Partida.MAX_INTENTOS);

        assertFalse(inicial.contains("O"));
        assertTrue(finalAhorcado.contains("O"));
        assertTrue(finalAhorcado.contains("/ \\"));
    }

    @Test
    void rechazaIntentosFueraDeRango() {
        assertThrows(IllegalArgumentException.class, () -> DibujoAhorcado.obtenerDibujo(-1));
        assertThrows(IllegalArgumentException.class, () -> DibujoAhorcado.obtenerDibujo(7));
    }
}
