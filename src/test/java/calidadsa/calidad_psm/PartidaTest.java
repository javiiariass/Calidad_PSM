package calidadsa.calidad_psm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PartidaTest {

    @Test
    void inicializaPalabraOcultaConGuionesSeparadosPorEspacio() {
        Partida partida = new Partida("java");

        assertEquals("_ _ _ _", partida.getPalabraOculta());
        assertEquals("JAVA", partida.getPalabraSecreta());
        assertEquals(0, partida.getIntentosFallidos());
        assertEquals(Partida.MAX_INTENTOS, partida.getIntentosRestantes());
        assertEquals(EstadoPartida.EN_CURSO, partida.getEstado());
        assertFalse(partida.estaTerminada());
    }

    @Test
    void aceptaPalabraConEnieYEspaciosExternos() {
        Partida partida = new Partida("  diseño ");

        assertEquals("DISEÑO", partida.getPalabraSecreta());
        assertEquals("_ _ _ _ _ _", partida.getPalabraOculta());
    }

    @Test
    void aceptaPalabraDeUnaSolaLetraSinEspaciosExtra() {
        Partida partida = new Partida("a");

        assertEquals("A", partida.getPalabraSecreta());
        assertEquals("_", partida.getPalabraOculta());
    }

    @Test
    void rechazaPalabraSecretaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> new Partida(null));
        assertThrows(IllegalArgumentException.class, () -> new Partida(""));
        assertThrows(IllegalArgumentException.class, () -> new Partida("   "));
        assertThrows(IllegalArgumentException.class, () -> new Partida("JAVA 1"));
        assertThrows(IllegalArgumentException.class, () -> new Partida("CAFÉ"));
    }
}
