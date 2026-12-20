package calidadsa.calidad_psm;

import java.io.PrintStream;
import java.util.Scanner;
import java.util.stream.Collectors;

public class JuegoConsola {

    private final Scanner entrada;
    private final PrintStream salida;

    public JuegoConsola(Scanner entrada, PrintStream salida) {
        if (entrada == null) {
            throw new IllegalArgumentException("El lector de entrada no puede ser nulo.");
        }
        if (salida == null) {
            throw new IllegalArgumentException("El flujo de salida no puede ser nulo.");
        }
        this.entrada = entrada;
        this.salida = salida;
    }

    public EstadoPartida jugarPartida(Partida partida) {
        if (partida == null) {
            throw new IllegalArgumentException("La partida no puede ser nula.");
        }

        while (!partida.estaTerminada()) {
            mostrarEstado(partida);
            Character letra = leerLetra();
            if (letra == null) {
                return partida.getEstado();
            }
            procesarResultado(partida.probarLetra(letra));
        }

        mostrarResultadoFinal(partida);
        return partida.getEstado();
    }

    private Character leerLetra() {
        while (entrada.hasNextLine()) {
            String linea = entrada.nextLine().trim();
            if (linea.length() == 1) {
                return linea.charAt(0);
            }
            salida.println("Entrada inválida. Introduce una única letra.");
            salida.print("Introduce una letra: ");
        }
        return null;
    }

    private void procesarResultado(ResultadoIntento resultado) {
        switch (resultado) {
            case ACIERTO -> salida.println("¡Acierto!");
            case FALLO -> salida.println("Fallo.");
            case REPETIDA -> salida.println("Letra ya introducida. No consume intento.");
            case ENTRADA_INVALIDA -> salida.println("Entrada inválida. Introduce una letra válida (A-Z o Ñ).");
        }
    }

    private void mostrarEstado(Partida partida) {
        salida.print(DibujoAhorcado.obtenerDibujo(partida.getIntentosFallidos()));
        salida.println("Palabra: " + partida.getPalabraOculta());
        if (!partida.getLetrasProbadas().isEmpty()) {
            String letras = partida.getLetrasProbadas().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            salida.println("Letras probadas: " + letras);
        }
        salida.println("Intentos restantes: " + partida.getIntentosRestantes());
        salida.print("Introduce una letra: ");
    }

    private void mostrarResultadoFinal(Partida partida) {
        salida.print(DibujoAhorcado.obtenerDibujo(partida.getIntentosFallidos()));
        salida.println("Palabra: " + partida.getPalabraOculta());
        if (partida.getEstado() == EstadoPartida.GANADA) {
            salida.println("¡Victoria! Has adivinado la palabra: " + partida.getPalabraSecreta());
        } else {
            salida.println("Derrota. Has agotado los intentos. La palabra era: " + partida.getPalabraSecreta());
        }
    }
}
