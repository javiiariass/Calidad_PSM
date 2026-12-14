package calidadsa.calidad_psm;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Calidad_PSM {

    @SuppressWarnings("java:S106")
    public static void main(String[] args) {
        BancoPalabras banco = new BancoPalabras();
        Partida partida = new Partida(banco.seleccionarPalabra());
        try (Scanner entrada = new Scanner(System.in, StandardCharsets.UTF_8)) {
            JuegoConsola juego = new JuegoConsola(entrada, System.out);
            juego.jugarPartida(partida);
        }
    }
}
