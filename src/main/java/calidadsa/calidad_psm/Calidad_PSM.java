package calidadsa.calidad_psm;

import java.io.Console;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Scanner;

public class Calidad_PSM {

    @SuppressWarnings("java:S106")
    public static void main(String[] args) {
        BancoPalabras banco = new BancoPalabras();
        Console consola = System.console();
        if (consola != null) {
            JuegoConsola juego = JuegoConsola.conLectores(
                    consola::readLine,
                    System.out,
                    () -> leerPassword(consola),
                    () -> {}
            );
            juego.ejecutarMenu(banco);
            return;
        }
        try (Scanner entrada = new Scanner(System.in, StandardCharsets.UTF_8)) {
            JuegoConsola juego = new JuegoConsola(entrada, System.out);
            juego.ejecutarMenu(banco);
        }
    }

    private static String leerPassword(Console consola) {
        char[] caracteres = consola.readPassword();
        if (caracteres == null) {
            return null;
        }
        String palabra = new String(caracteres);
        Arrays.fill(caracteres, '\0');
        return palabra;
    }
}
