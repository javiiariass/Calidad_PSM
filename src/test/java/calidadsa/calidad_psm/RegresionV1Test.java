package calidadsa.calidad_psm;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegresionV1Test {

    @Test
    void modoIndividualDesdeMenuCompletaVictoriaConAciertosMultiplesYReglaDeRepetida() {
        BancoPalabras banco = new BancoPalabras(List.of("AHORCADO"), new Random(0));
        String entrada = """
                1
                12
                @
                á
                a
                A
                z
                Z
                h
                o
                r
                c
                d
                """;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream salidaStream = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            JuegoConsola juego = new JuegoConsola(new Scanner(entrada), salidaStream);
            juego.ejecutarMenu(banco);
        }

        String salida = buffer.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Palabra: _ _ _ _ _ _ _ _"));
        assertTrue(salida.contains("Intentos restantes: 6"));
        assertTrue(salida.contains("Palabra: A _ _ _ _ A _ _"));
        assertTrue(salida.contains("Entrada inválida"));
        assertTrue(salida.contains("Letra ya introducida. No consume intento."));
        assertEquals(5, salida.split("Intentos restantes: 6", -1).length - 1);
        assertTrue(salida.contains("Intentos restantes: 5"));
        assertFalse(salida.contains("Intentos restantes: 4"));
        assertTrue(salida.contains("¡Victoria! Has adivinado la palabra: AHORCADO"));
    }

    @Test
    void modoIndividualDesdeMenuSoportaPalabraConEnie() {
        BancoPalabras banco = new BancoPalabras(List.of("DISEÑO"), new Random(0));
        String entrada = """
                1
                d
                i
                s
                e
                ñ
                o
                """;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream salidaStream = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            JuegoConsola juego = new JuegoConsola(new Scanner(entrada), salidaStream);
            juego.ejecutarMenu(banco);
        }

        String salida = buffer.toString(StandardCharsets.UTF_8);
        assertTrue(salida.contains("Palabra: _ _ _ _ _ _"));
        assertTrue(salida.contains("Palabra: D I S E Ñ _"));
        assertTrue(salida.contains("¡Victoria! Has adivinado la palabra: DISEÑO"));
    }

    @Test
    void modoIndividualDesdeMenuRecorreTodasLasEtapasDelAhorcadoHastaDerrotaAlSextoFallo() {
        BancoPalabras banco = new BancoPalabras(List.of("SOL"), new Random(0));
        String entrada = """
                1
                x
                X
                5
                b
                c
                d
                e
                f
                """;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream salidaStream = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            JuegoConsola juego = new JuegoConsola(new Scanner(entrada), salidaStream);
            juego.ejecutarMenu(banco);
        }

        String salida = buffer.toString(StandardCharsets.UTF_8);
        for (int fallos = 0; fallos <= Partida.MAX_INTENTOS; fallos++) {
            assertTrue(salida.contains(DibujoAhorcado.obtenerDibujo(fallos)));
        }
        assertTrue(salida.contains("Letra ya introducida. No consume intento."));
        assertTrue(salida.contains("Derrota. Has agotado los intentos. La palabra era: SOL"));
    }

    @Test
    void conservaCompatibilidadDirectaDeApiV1SinMenuNiCompeticion() {
        BancoPalabras banco = new BancoPalabras();
        Partida partida = new Partida(banco.seleccionarPalabra());
        StringBuilder letrasSecretas = new StringBuilder();
        for (char c : partida.getPalabraSecreta().toCharArray()) {
            letrasSecretas.append(c).append('\n');
        }

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        EstadoPartida resultado;
        try (PrintStream salidaStream = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            JuegoConsola juego = new JuegoConsola(new Scanner(letrasSecretas.toString()), salidaStream);
            resultado = juego.jugarPartida(partida);
        }

        assertEquals(EstadoPartida.GANADA, resultado);
        assertEquals(0, partida.getIntentosFallidos());
        assertThrows(IllegalStateException.class, () -> partida.probarLetra('a'));
        assertTrue(buffer.toString(StandardCharsets.UTF_8).contains("¡Victoria! Has adivinado la palabra: " + partida.getPalabraSecreta()));
    }
}
