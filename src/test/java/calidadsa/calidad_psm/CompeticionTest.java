package calidadsa.calidad_psm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CompeticionTest {

    @Test
    void inicializaCompeticionPorDefectoEnRondaUnoConJugador1ComoRetador() {
        Competicion competicion = new Competicion();

        assertEquals(5, Competicion.MAX_PARTIDAS);
        assertEquals(3, Competicion.VICTORIAS_PARA_GANAR);
        assertEquals("Jugador 1", competicion.getJugador1());
        assertEquals("Jugador 2", competicion.getJugador2());
        assertEquals(1, competicion.getNumeroRonda());
        assertEquals("Jugador 1", competicion.getJugadorRetador());
        assertEquals("Jugador 2", competicion.getJugadorAdivinador());
        assertEquals(0, competicion.getPuntosJugador1());
        assertEquals(0, competicion.getPuntosJugador2());
        assertEquals(0, competicion.getPartidasJugadas());
        assertFalse(competicion.estaTerminada());
        assertNull(competicion.getGanador());
    }

    @Test
    void permiteNombresPersonalizadosNormalizandoEspacios() {
        Competicion competicion = new Competicion("  Ana ", " Luis  ");

        assertEquals("Ana", competicion.getJugador1());
        assertEquals("Luis", competicion.getJugador2());
        assertEquals("Ana", competicion.getJugadorRetador());
        assertEquals("Luis", competicion.getJugadorAdivinador());
    }

    @Test
    void rechazaNombresNulosVaciosOIguales() {
        assertThrows(IllegalArgumentException.class, () -> new Competicion(null, "Luis"));
        assertThrows(IllegalArgumentException.class, () -> new Competicion("Ana", null));
        assertThrows(IllegalArgumentException.class, () -> new Competicion("", "Luis"));
        assertThrows(IllegalArgumentException.class, () -> new Competicion("Ana", "   "));
        assertThrows(IllegalArgumentException.class, () -> new Competicion("Ana", "Ana"));
        assertThrows(IllegalArgumentException.class, () -> new Competicion("Ana", " ana "));
    }

    @Test
    void alternaRolesEnTodasLasRondasHastaElMaximoDeCinco() {
        Competicion competicion = new Competicion("Ana", "Luis");

        assertEquals(1, competicion.getNumeroRonda());
        assertEquals("Ana", competicion.getJugadorRetador());
        assertEquals("Luis", competicion.getJugadorAdivinador());

        competicion.avanzarRonda();
        assertEquals(2, competicion.getNumeroRonda());
        assertEquals("Luis", competicion.getJugadorRetador());
        assertEquals("Ana", competicion.getJugadorAdivinador());

        competicion.avanzarRonda();
        assertEquals(3, competicion.getNumeroRonda());
        assertEquals("Ana", competicion.getJugadorRetador());
        assertEquals("Luis", competicion.getJugadorAdivinador());

        competicion.avanzarRonda();
        assertEquals(4, competicion.getNumeroRonda());
        assertEquals("Luis", competicion.getJugadorRetador());
        assertEquals("Ana", competicion.getJugadorAdivinador());

        competicion.avanzarRonda();
        assertEquals(5, competicion.getNumeroRonda());
        assertEquals("Ana", competicion.getJugadorRetador());
        assertEquals("Luis", competicion.getJugadorAdivinador());

        assertThrows(IllegalStateException.class, competicion::avanzarRonda);
    }

    @Test
    void ganaJugador1PorTresACeroAlternandoRolesSinJugarRondasExtra() {
        Competicion competicion = new Competicion();

        competicion.registrarResultadoPartida(EstadoPartida.PERDIDA);
        assertEquals(1, competicion.getPuntosJugador1());
        assertEquals(0, competicion.getPuntosJugador2());
        assertEquals(1, competicion.getPartidasJugadas());
        assertEquals(2, competicion.getNumeroRonda());
        assertEquals("Jugador 2", competicion.getJugadorRetador());
        assertFalse(competicion.estaTerminada());

        competicion.registrarResultadoPartida(EstadoPartida.GANADA);
        assertEquals(2, competicion.getPuntosJugador1());
        assertEquals(0, competicion.getPuntosJugador2());
        assertEquals(3, competicion.getNumeroRonda());
        assertEquals("Jugador 1", competicion.getJugadorRetador());

        competicion.registrarResultadoPartida(EstadoPartida.PERDIDA);
        assertEquals(3, competicion.getPuntosJugador1());
        assertEquals(0, competicion.getPuntosJugador2());
        assertEquals(3, competicion.getPartidasJugadas());
        assertEquals(3, competicion.getNumeroRonda());
        assertTrue(competicion.estaTerminada());
        assertEquals("Jugador 1", competicion.getGanador());
        assertThrows(IllegalStateException.class, () -> competicion.registrarResultadoPartida(EstadoPartida.GANADA));
        assertThrows(IllegalStateException.class, competicion::avanzarRonda);
    }

    @Test
    void ganaJugador2PorTresAUnoYTerminaEnCuartaRonda() {
        Competicion competicion = new Competicion("Ana", "Luis");

        competicion.registrarResultadoPartida(EstadoPartida.GANADA);
        competicion.registrarResultadoPartida(EstadoPartida.PERDIDA);
        competicion.registrarResultadoPartida(EstadoPartida.PERDIDA);
        assertEquals(1, competicion.getPuntosJugador1());
        assertEquals(2, competicion.getPuntosJugador2());
        assertEquals(4, competicion.getNumeroRonda());
        assertFalse(competicion.estaTerminada());
        assertNull(competicion.getGanador());

        competicion.registrarResultadoPartida(EstadoPartida.PERDIDA);
        assertEquals(1, competicion.getPuntosJugador1());
        assertEquals(3, competicion.getPuntosJugador2());
        assertEquals(4, competicion.getPartidasJugadas());
        assertEquals(4, competicion.getNumeroRonda());
        assertTrue(competicion.estaTerminada());
        assertEquals("Luis", competicion.getGanador());
    }

    @Test
    void decideGanadorEnQuintaRondaPorTresADos() {
        Competicion competicion = new Competicion("Ana", "Luis");

        competicion.registrarResultadoPartida(EstadoPartida.PERDIDA);
        competicion.registrarResultadoPartida(EstadoPartida.PERDIDA);
        competicion.registrarResultadoPartida(EstadoPartida.PERDIDA);
        competicion.registrarResultadoPartida(EstadoPartida.PERDIDA);

        assertEquals(2, competicion.getPuntosJugador1());
        assertEquals(2, competicion.getPuntosJugador2());
        assertEquals(4, competicion.getPartidasJugadas());
        assertEquals(5, competicion.getNumeroRonda());
        assertFalse(competicion.estaTerminada());
        assertNull(competicion.getGanador());

        competicion.registrarResultadoPartida(EstadoPartida.GANADA);
        assertEquals(2, competicion.getPuntosJugador1());
        assertEquals(3, competicion.getPuntosJugador2());
        assertEquals(5, competicion.getPartidasJugadas());
        assertEquals(5, competicion.getNumeroRonda());
        assertTrue(competicion.estaTerminada());
        assertEquals("Luis", competicion.getGanador());
    }

    @Test
    void rechazaResultadoNuloOEnCurso() {
        Competicion competicion = new Competicion();

        assertThrows(IllegalArgumentException.class, () -> competicion.registrarResultadoPartida(null));
        assertThrows(IllegalArgumentException.class, () -> competicion.registrarResultadoPartida(EstadoPartida.EN_CURSO));
        assertEquals(0, competicion.getPartidasJugadas());
        assertEquals(1, competicion.getNumeroRonda());
    }
}
