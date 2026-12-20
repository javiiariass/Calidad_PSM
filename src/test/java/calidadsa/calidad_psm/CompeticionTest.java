package calidadsa.calidad_psm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
}
