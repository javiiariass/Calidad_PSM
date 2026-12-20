package calidadsa.calidad_psm;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JuegoConsolaTest {

    @Test
    void ejecutaPartidaCompletaConVictoriaYRechazaEntradasInvalidas() {
        String input = "\n   \n12\n@\ns\nz\no\nl\n";
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        JuegoConsola juego = new JuegoConsola(
                new Scanner(input),
                new PrintStream(buffer, true, StandardCharsets.UTF_8)
        );

        EstadoPartida estado = juego.jugarPartida(new Partida("SOL"));
        String salida = buffer.toString(StandardCharsets.UTF_8);

        assertEquals(EstadoPartida.GANADA, estado);
        assertTrue(salida.contains("Entrada inválida"));
        assertTrue(salida.contains("¡Acierto!"));
        assertTrue(salida.contains("Fallo."));
        assertTrue(salida.contains("¡Victoria!"));
        assertTrue(salida.contains("SOL"));
    }

    @Test
    void ejecutaPartidaCompletaConDerrotaMostrandoAhorcadoYPalabraSecreta() {
        String input = "a\nb\nc\nd\ne\nf\n";
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        JuegoConsola juego = new JuegoConsola(
                new Scanner(input),
                new PrintStream(buffer, true, StandardCharsets.UTF_8)
        );

        EstadoPartida estado = juego.jugarPartida(new Partida("SOL"));
        String salida = buffer.toString(StandardCharsets.UTF_8);

        assertEquals(EstadoPartida.PERDIDA, estado);
        assertTrue(salida.contains("/ \\"));
        assertTrue(salida.contains("Derrota"));
        assertTrue(salida.contains("SOL"));
    }

    @Test
    void saleLimpiamenteSiLaEntradaTerminaAntesDeAcabar() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        JuegoConsola juego = new JuegoConsola(
                new Scanner("s\n"),
                new PrintStream(buffer, true, StandardCharsets.UTF_8)
        );

        EstadoPartida estado = juego.jugarPartida(new Partida("SOL"));

        assertEquals(EstadoPartida.EN_CURSO, estado);
        assertTrue(buffer.toString(StandardCharsets.UTF_8).contains("S _ _"));
    }

    @Test
    void rechazaDependenciasOPartidaNulas() {
        Scanner scanner = new Scanner("");
        PrintStream salida = new PrintStream(new ByteArrayOutputStream(), true, StandardCharsets.UTF_8);

        assertThrows(IllegalArgumentException.class, () -> new JuegoConsola(null, salida));
        assertThrows(IllegalArgumentException.class, () -> new JuegoConsola(scanner, null));

        JuegoConsola juego = new JuegoConsola(scanner, salida);
        assertThrows(IllegalArgumentException.class, () -> juego.jugarPartida(null));
    }

    @Test
    void muestraAvisoYLetrasProbadasSinConsumirIntentoAlRepetirLetra() {
        String input = "z\nZ\ns\nS\no\nl\n";
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        JuegoConsola juego = new JuegoConsola(
                new Scanner(input),
                new PrintStream(buffer, true, StandardCharsets.UTF_8)
        );
        Partida partida = new Partida("SOL");

        EstadoPartida estado = juego.jugarPartida(partida);
        String salida = buffer.toString(StandardCharsets.UTF_8);

        assertEquals(EstadoPartida.GANADA, estado);
        assertEquals(1, partida.getIntentosFallidos());
        assertTrue(salida.contains("Letra ya introducida. No consume intento."));
        assertTrue(salida.contains("Letras probadas: Z, S"));
    }
}
