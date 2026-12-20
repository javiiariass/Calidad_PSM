package calidadsa.calidad_psm;

import java.io.PrintStream;
import java.util.Scanner;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class JuegoConsola {

    private static final String SECUENCIA_LIMPIEZA_CONSOLA = "\n".repeat(40) + "\u001B[H\u001B[2J";

    private final Supplier<String> lectorLineas;
    private final PrintStream salida;
    private final Supplier<String> lectorPalabraOculta;
    private final Runnable limpiadorPantalla;
    private final boolean lecturaSinEco;

    public JuegoConsola(Scanner entrada, PrintStream salida) {
        this(crearLectorDesdeScanner(entrada), salida);
    }

    private JuegoConsola(Supplier<String> lectorUnico, PrintStream salida) {
        this(lectorUnico, salida, lectorUnico, crearLimpiadorRespaldo(salida), false);
    }

    public JuegoConsola(
            Scanner entrada,
            PrintStream salida,
            Supplier<String> lectorPalabraOculta,
            Runnable limpiadorPantalla
    ) {
        this(crearLectorDesdeScanner(entrada), salida, lectorPalabraOculta, limpiadorPantalla, true);
    }

    public static JuegoConsola conLectores(
            Supplier<String> lectorLineas,
            PrintStream salida,
            Supplier<String> lectorPalabraOculta,
            Runnable limpiadorPantalla
    ) {
        return new JuegoConsola(lectorLineas, salida, lectorPalabraOculta, limpiadorPantalla, true);
    }

    private JuegoConsola(
            Supplier<String> lectorLineas,
            PrintStream salida,
            Supplier<String> lectorPalabraOculta,
            Runnable limpiadorPantalla,
            boolean lecturaSinEco
    ) {
        if (lectorLineas == null) {
            throw new IllegalArgumentException("El lector de entrada no puede ser nulo.");
        }
        if (salida == null) {
            throw new IllegalArgumentException("El flujo de salida no puede ser nulo.");
        }
        if (lectorPalabraOculta == null) {
            throw new IllegalArgumentException("El lector de palabra oculta no puede ser nulo.");
        }
        if (limpiadorPantalla == null) {
            throw new IllegalArgumentException("El limpiador de pantalla no puede ser nulo.");
        }
        this.lectorLineas = lectorLineas;
        this.salida = salida;
        this.lectorPalabraOculta = lectorPalabraOculta;
        this.limpiadorPantalla = limpiadorPantalla;
        this.lecturaSinEco = lecturaSinEco;
    }

    private static Supplier<String> crearLectorDesdeScanner(Scanner entrada) {
        if (entrada == null) {
            throw new IllegalArgumentException("El lector de entrada no puede ser nulo.");
        }
        return () -> entrada.hasNextLine() ? entrada.nextLine() : null;
    }

    private static Runnable crearLimpiadorRespaldo(PrintStream salida) {
        return () -> limpiarConsola(salida);
    }

    public String leerPalabraSecreta(String retador) {
        if (retador == null || retador.isBlank()) {
            throw new IllegalArgumentException("El nombre del retador no puede ser nulo ni estar vacío.");
        }
        if (!lecturaSinEco) {
            salida.println("Aviso: entrada con eco visible. Asegúrate de que el adivinador no mire la pantalla.");
        }
        while (true) {
            salida.print(retador.trim() + ", introduce la palabra secreta: ");
            String linea = lectorPalabraOculta.get();
            if (linea == null) {
                return null;
            }
            limpiadorPantalla.run();
            try {
                return Partida.normalizarPalabra(linea);
            } catch (IllegalArgumentException e) {
                salida.println("Palabra inválida. Usa solo letras A-Z o Ñ sin espacios ni tildes.");
            }
        }
    }

    private static void limpiarConsola(PrintStream salida) {
        salida.print(SECUENCIA_LIMPIEZA_CONSOLA);
        salida.flush();
    }

    public void ejecutarMenu(BancoPalabras banco) {
        if (banco == null) {
            throw new IllegalArgumentException("El banco de palabras no puede ser nulo.");
        }
        salida.println("=== Ahorcado ===");
        salida.println("1. Un jugador (contra el sistema)");
        salida.println("2. Dos jugadores (al mejor de 5)");
        salida.print("Elige una opción: ");
        String linea;
        while ((linea = lectorLineas.get()) != null) {
            String opcion = linea.trim();
            if ("1".equals(opcion)) {
                jugarPartida(new Partida(banco.seleccionarPalabra()));
                return;
            }
            if ("2".equals(opcion)) {
                jugarCompeticion(new Competicion());
                return;
            }
            salida.println("Opción inválida. Elige 1 o 2.");
            salida.print("Elige una opción: ");
        }
    }

    public String jugarCompeticion(Competicion competicion) {
        if (competicion == null) {
            throw new IllegalArgumentException("La competición no puede ser nula.");
        }
        while (!competicion.estaTerminada()) {
            mostrarCabeceraRonda(competicion);
            String palabraSecreta = leerPalabraSecreta(competicion.getJugadorRetador());
            if (palabraSecreta == null) {
                return null;
            }
            EstadoPartida resultado = jugarPartida(new Partida(palabraSecreta));
            if (resultado == EstadoPartida.EN_CURSO) {
                return null;
            }
            competicion.registrarResultadoPartida(resultado);
        }
        mostrarResultadoCompeticion(competicion);
        return competicion.getGanador();
    }

    private void mostrarCabeceraRonda(Competicion competicion) {
        salida.println("=== Ronda " + competicion.getNumeroRonda() + "/" + Competicion.MAX_PARTIDAS + " ===");
        salida.println("Marcador: " + formatearMarcador(competicion));
        salida.println("Propone palabra: " + competicion.getJugadorRetador()
                + " | Adivina: " + competicion.getJugadorAdivinador());
    }

    private void mostrarResultadoCompeticion(Competicion competicion) {
        salida.println("=== Fin de la competición ===");
        salida.println("Marcador final: " + formatearMarcador(competicion));
        salida.println("Ganador de la competición: " + competicion.getGanador());
    }

    private static String formatearMarcador(Competicion competicion) {
        return competicion.getJugador1() + " " + competicion.getPuntosJugador1()
                + " - " + competicion.getPuntosJugador2() + " " + competicion.getJugador2();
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
        String linea;
        while ((linea = lectorLineas.get()) != null) {
            String recortada = linea.trim();
            if (recortada.length() == 1) {
                return recortada.charAt(0);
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
