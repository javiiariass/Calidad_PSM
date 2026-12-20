package calidadsa.calidad_psm;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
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

    @Test
    void leePalabraSecretaConLectorSinEcoSinMostrarAvisoDeEco() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        AtomicInteger limpiezas = new AtomicInteger();
        JuegoConsola juego = new JuegoConsola(
                new Scanner(""),
                new PrintStream(buffer, true, StandardCharsets.UTF_8),
                () -> "  diseño ",
                limpiezas::incrementAndGet
        );

        String palabra = juego.leerPalabraSecreta("Jugador 1");
        String salida = buffer.toString(StandardCharsets.UTF_8);

        assertEquals("DISEÑO", palabra);
        assertEquals(1, limpiezas.get());
        assertTrue(salida.contains("Jugador 1"));
        assertFalse(salida.contains("eco"));
    }

    @Test
    void leePalabraSecretaEnModoRespaldoAvisandoAlAdivinadorYLimpiandoTerminal() {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        JuegoConsola juego = new JuegoConsola(
                new Scanner("java\n"),
                new PrintStream(buffer, true, StandardCharsets.UTF_8)
        );

        String palabra = juego.leerPalabraSecreta("Jugador 2");
        String salida = buffer.toString(StandardCharsets.UTF_8);

        assertEquals("JAVA", palabra);
        assertTrue(salida.contains("Aviso:"));
        assertTrue(salida.contains("adivinador"));
        assertTrue(salida.contains("\u001B[H\u001B[2J"));
        assertNull(juego.leerPalabraSecreta("Jugador 2"));
    }

    @Test
    void reintentaSiLaPalabraSecretaEsInvalidaYDevuelveNullEnEof() {
        Queue<String> entradas = new ArrayDeque<>(List.of("", "JAVA 1", "café", "ahorcado"));
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        AtomicInteger limpiezas = new AtomicInteger();
        JuegoConsola juego = new JuegoConsola(
                new Scanner(""),
                new PrintStream(buffer, true, StandardCharsets.UTF_8),
                entradas::poll,
                limpiezas::incrementAndGet
        );

        String palabra = juego.leerPalabraSecreta("Ana");

        assertEquals("AHORCADO", palabra);
        assertEquals(4, limpiezas.get());
        assertTrue(buffer.toString(StandardCharsets.UTF_8).contains("Palabra inválida"));

        assertNull(juego.leerPalabraSecreta("Ana"));
        assertEquals(4, limpiezas.get());
    }

    @Test
    void rechazaLectorLimpiadorORetadorNulos() {
        Scanner scanner = new Scanner("");
        PrintStream salida = new PrintStream(new ByteArrayOutputStream(), true, StandardCharsets.UTF_8);

        assertThrows(IllegalArgumentException.class, () -> new JuegoConsola(scanner, salida, null, () -> {}));
        assertThrows(IllegalArgumentException.class, () -> new JuegoConsola(scanner, salida, () -> "SOL", null));

        JuegoConsola juego = new JuegoConsola(scanner, salida);
        assertThrows(IllegalArgumentException.class, () -> juego.leerPalabraSecreta(null));
        assertThrows(IllegalArgumentException.class, () -> juego.leerPalabraSecreta("   "));
        assertThrows(IllegalArgumentException.class, () -> juego.jugarCompeticion(null));
        assertThrows(IllegalArgumentException.class, () -> juego.ejecutarMenu(null));
    }

    @Test
    void ejecutaCompeticionAlMejorDeCincoYDeclaraGanador() {
        Queue<String> palabras = new ArrayDeque<>(List.of("SOL", "MAR", "LUZ"));
        String letras = """
                a
                b
                c
                d
                e
                f
                m
                m
                a
                r
                a
                b
                c
                d
                e
                f
                """;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        JuegoConsola juego = new JuegoConsola(
                new Scanner(letras),
                new PrintStream(buffer, true, StandardCharsets.UTF_8),
                palabras::poll,
                () -> {}
        );
        Competicion competicion = new Competicion();

        String ganador = juego.jugarCompeticion(competicion);
        String salida = buffer.toString(StandardCharsets.UTF_8);

        assertEquals("Jugador 1", ganador);
        assertTrue(competicion.estaTerminada());
        assertEquals(3, competicion.getPuntosJugador1());
        assertEquals(0, competicion.getPuntosJugador2());
        assertTrue(salida.contains("Ronda 1/5"));
        assertTrue(salida.contains("Ronda 2/5"));
        assertTrue(salida.contains("Ronda 3/5"));
        assertTrue(salida.contains("Letra ya introducida. No consume intento."));
        assertTrue(salida.contains("Ganador de la competición: Jugador 1"));
    }

    @Test
    void saleLimpiamenteDeCompeticionAnteEofEnPalabraOEnPartida() {
        ByteArrayOutputStream bufferSinPalabra = new ByteArrayOutputStream();
        JuegoConsola juegoSinPalabra = new JuegoConsola(
                new Scanner(""),
                new PrintStream(bufferSinPalabra, true, StandardCharsets.UTF_8),
                () -> null,
                () -> {}
        );
        Competicion competicion1 = new Competicion();

        assertNull(juegoSinPalabra.jugarCompeticion(competicion1));
        assertFalse(competicion1.estaTerminada());
        assertEquals(0, competicion1.getPartidasJugadas());

        ByteArrayOutputStream bufferPartidaCortada = new ByteArrayOutputStream();
        Queue<String> palabras = new ArrayDeque<>(List.of("SOL"));
        JuegoConsola juegoCortado = new JuegoConsola(
                new Scanner("s\n"),
                new PrintStream(bufferPartidaCortada, true, StandardCharsets.UTF_8),
                palabras::poll,
                () -> {}
        );
        Competicion competicion2 = new Competicion();

        assertNull(juegoCortado.jugarCompeticion(competicion2));
        assertFalse(competicion2.estaTerminada());
        assertEquals(0, competicion2.getPartidasJugadas());
    }

    @Test
    void ejecutaMenuParaModoIndividualModoCompeticionOpcionInvalidaYEof() {
        BancoPalabras banco = new BancoPalabras(List.of("SOL"), new Random(0));

        ByteArrayOutputStream buffer1P = new ByteArrayOutputStream();
        JuegoConsola juego1P = new JuegoConsola(
                new Scanner("9\nabc\n1\ns\no\nl\n"),
                new PrintStream(buffer1P, true, StandardCharsets.UTF_8)
        );
        juego1P.ejecutarMenu(banco);
        String salida1P = buffer1P.toString(StandardCharsets.UTF_8);
        assertTrue(salida1P.contains("Opción inválida"));
        assertTrue(salida1P.contains("¡Victoria!"));
        assertTrue(salida1P.contains("SOL"));

        Queue<String> palabras = new ArrayDeque<>(List.of("SOL", "MAR", "LUZ"));
        String entrada2P = """
                2
                s
                o
                l
                x
                b
                c
                d
                e
                f
                l
                u
                z
                """;
        ByteArrayOutputStream buffer2P = new ByteArrayOutputStream();
        JuegoConsola juego2P = new JuegoConsola(
                new Scanner(entrada2P),
                new PrintStream(buffer2P, true, StandardCharsets.UTF_8),
                palabras::poll,
                () -> {}
        );
        juego2P.ejecutarMenu(banco);
        String salida2P = buffer2P.toString(StandardCharsets.UTF_8);
        assertTrue(salida2P.contains("Ganador de la competición: Jugador 2"));

        ByteArrayOutputStream bufferEof = new ByteArrayOutputStream();
        JuegoConsola juegoEof = new JuegoConsola(
                new Scanner(""),
                new PrintStream(bufferEof, true, StandardCharsets.UTF_8)
        );
        juegoEof.ejecutarMenu(banco);
        assertTrue(bufferEof.toString(StandardCharsets.UTF_8).contains("1."));
    }

    @Test
    void ejecutaSesionInteractivaSinScannerUsandoLectoresInyectados() {
        PrintStream salidaDescartada = new PrintStream(new ByteArrayOutputStream(), true, StandardCharsets.UTF_8);
        assertThrows(
                IllegalArgumentException.class,
                () -> new JuegoConsola((Supplier<String>) null, salidaDescartada, () -> "SOL", () -> {})
        );

        Queue<String> lineas = new ArrayDeque<>(List.of("2", "s", "o", "l", "x", "b", "c", "d", "e", "f", "l", "u", "z"));
        Queue<String> palabrasOcultas = new ArrayDeque<>(List.of("SOL", "MAR", "LUZ"));
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        JuegoConsola juego = new JuegoConsola(
                lineas::poll,
                new PrintStream(buffer, true, StandardCharsets.UTF_8),
                palabrasOcultas::poll,
                () -> {}
        );

        juego.ejecutarMenu(new BancoPalabras(List.of("SOL"), new Random(0)));
        String salida = buffer.toString(StandardCharsets.UTF_8);

        assertTrue(salida.contains("Ganador de la competición: Jugador 2"));
        assertFalse(salida.contains("eco"));
    }
}
