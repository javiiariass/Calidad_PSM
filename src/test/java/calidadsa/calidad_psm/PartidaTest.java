package calidadsa.calidad_psm;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    @Test
    void revelaLetraAcertadaEnTodasSusPosiciones() {
        Partida partida = new Partida("AHORCADO");

        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('a'));
        assertEquals("A _ _ _ _ A _ _", partida.getPalabraOculta());
        assertEquals(0, partida.getIntentosFallidos());
    }

    @Test
    void revelaVariasLetrasAcertadasAcumulandoProgreso() {
        Partida partida = new Partida("JAVA");

        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('J'));
        assertEquals("J _ _ _", partida.getPalabraOculta());
        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('a'));
        assertEquals("J A _ A", partida.getPalabraOculta());
    }

    @Test
    void aceptaLetraEnieEnMinusculaYMayuscula() {
        Partida partidaMinuscula = new Partida("DISEÑO");
        assertEquals(ResultadoIntento.ACIERTO, partidaMinuscula.probarLetra('ñ'));
        assertEquals("_ _ _ _ Ñ _", partidaMinuscula.getPalabraOculta());

        Partida partidaMayuscula = new Partida("DISEÑO");
        assertEquals(ResultadoIntento.ACIERTO, partidaMayuscula.probarLetra('Ñ'));
        assertEquals("_ _ _ _ Ñ _", partidaMayuscula.getPalabraOculta());
    }

    @Test
    void repetirLetraYaAcertadaDevuelveRepetidaSinConsumirIntento() {
        Partida partida = new Partida("JAVA");

        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('a'));
        assertEquals(ResultadoIntento.REPETIDA, partida.probarLetra('A'));
        assertEquals("_ A _ A", partida.getPalabraOculta());
        assertEquals(0, partida.getIntentosFallidos());
        assertEquals(EstadoPartida.EN_CURSO, partida.getEstado());
        assertEquals(List.of('A'), new ArrayList<>(partida.getLetrasProbadas()));
        assertThrows(UnsupportedOperationException.class, () -> partida.getLetrasProbadas().add('B'));
    }

    @Test
    void devuelveFalloSiLaLetraNoEstaEnLaPalabra() {
        Partida partida = new Partida("JAVA");

        assertEquals(ResultadoIntento.FALLO, partida.probarLetra('z'));
        assertEquals("_ _ _ _", partida.getPalabraOculta());
    }

    @Test
    void rechazaCaracterNoAlfabeticoOConTildeSinAlterarProgreso() {
        Partida partida = new Partida("JAVA");

        assertEquals(ResultadoIntento.ENTRADA_INVALIDA, partida.probarLetra('5'));
        assertEquals(ResultadoIntento.ENTRADA_INVALIDA, partida.probarLetra(' '));
        assertEquals(ResultadoIntento.ENTRADA_INVALIDA, partida.probarLetra('á'));
        assertEquals("_ _ _ _", partida.getPalabraOculta());
        assertEquals(0, partida.getIntentosFallidos());
    }

    @Test
    void repetirLetraFalladaDevuelveRepetidaSinConsumirIntento() {
        Partida partida = new Partida("JAVA");

        assertEquals(ResultadoIntento.FALLO, partida.probarLetra('z'));
        assertEquals(1, partida.getIntentosFallidos());
        assertEquals(5, partida.getIntentosRestantes());

        for (int i = 0; i < Partida.MAX_INTENTOS; i++) {
            assertEquals(ResultadoIntento.REPETIDA, partida.probarLetra(i % 2 == 0 ? 'z' : 'Z'));
        }
        assertEquals(1, partida.getIntentosFallidos());
        assertEquals(5, partida.getIntentosRestantes());
        assertEquals(EstadoPartida.EN_CURSO, partida.getEstado());
        assertFalse(partida.estaTerminada());
    }

    @Test
    void repetirLetraEnieAcertadaOFalladaNoConsumeIntento() {
        Partida partidaAcertada = new Partida("DISEÑO");
        assertEquals(ResultadoIntento.ACIERTO, partidaAcertada.probarLetra('ñ'));
        assertEquals(ResultadoIntento.REPETIDA, partidaAcertada.probarLetra('Ñ'));
        assertEquals(0, partidaAcertada.getIntentosFallidos());

        Partida partidaFallada = new Partida("JAVA");
        assertEquals(ResultadoIntento.FALLO, partidaFallada.probarLetra('ñ'));
        assertEquals(ResultadoIntento.REPETIDA, partidaFallada.probarLetra('Ñ'));
        assertEquals(1, partidaFallada.getIntentosFallidos());
    }

    @Test
    void registraLetrasProbadasEnOrdenSinIncluirEntradasInvalidas() {
        Partida partida = new Partida("SOL");

        assertTrue(partida.getLetrasProbadas().isEmpty());
        assertEquals(ResultadoIntento.ENTRADA_INVALIDA, partida.probarLetra('5'));
        assertEquals(ResultadoIntento.FALLO, partida.probarLetra('z'));
        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('s'));
        assertEquals(ResultadoIntento.REPETIDA, partida.probarLetra('Z'));
        assertEquals(ResultadoIntento.ENTRADA_INVALIDA, partida.probarLetra('á'));

        assertEquals(List.of('Z', 'S'), new ArrayList<>(partida.getLetrasProbadas()));
    }

    @Test
    void alcanzaElMaximoDeSeisIntentosFallidosYDejaCeroRestantes() {
        Partida partida = new Partida("SOL");

        for (char c : new char[]{'a', 'b', 'c', 'd', 'e'}) {
            assertEquals(ResultadoIntento.FALLO, partida.probarLetra(c));
        }

        assertEquals(5, partida.getIntentosFallidos());
        assertEquals(EstadoPartida.EN_CURSO, partida.getEstado());
        assertFalse(partida.estaTerminada());

        assertEquals(ResultadoIntento.FALLO, partida.probarLetra('f'));

        assertEquals(Partida.MAX_INTENTOS, partida.getIntentosFallidos());
        assertEquals(0, partida.getIntentosRestantes());
        assertEquals(EstadoPartida.PERDIDA, partida.getEstado());
        assertTrue(partida.estaTerminada());
        assertThrows(IllegalStateException.class, () -> partida.probarLetra('g'));
    }

    @Test
    void ganaAlDescubrirTodasLasLetrasYBloqueaNuevosIntentos() {
        Partida partida = new Partida("SOL");

        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('s'));
        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('o'));
        assertEquals(EstadoPartida.EN_CURSO, partida.getEstado());
        assertFalse(partida.estaTerminada());

        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('l'));
        assertEquals("S O L", partida.getPalabraOculta());
        assertEquals(EstadoPartida.GANADA, partida.getEstado());
        assertTrue(partida.estaTerminada());
        assertThrows(IllegalStateException.class, () -> partida.probarLetra('a'));
        assertThrows(IllegalStateException.class, () -> partida.probarLetra('s'));
    }

    @Test
    void ganaAlCompletarPalabraConLetrasRepetidas() {
        Partida partida = new Partida("ALA");

        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('a'));
        assertEquals(EstadoPartida.EN_CURSO, partida.getEstado());

        assertEquals(ResultadoIntento.ACIERTO, partida.probarLetra('l'));
        assertEquals("A L A", partida.getPalabraOculta());
        assertEquals(EstadoPartida.GANADA, partida.getEstado());
        assertTrue(partida.estaTerminada());
    }
}
