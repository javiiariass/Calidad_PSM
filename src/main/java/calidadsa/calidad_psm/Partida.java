package calidadsa.calidad_psm;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

public class Partida {

    public static final int MAX_INTENTOS = 6;

    private final String palabraSecreta;
    private final char[] progreso;
    private final Set<Character> letrasProbadas;
    private int intentosFallidos;
    private EstadoPartida estado;

    public Partida(String palabraSecreta) {
        this.palabraSecreta = normalizarPalabra(palabraSecreta);
        this.progreso = new char[this.palabraSecreta.length()];
        Arrays.fill(this.progreso, '_');
        this.letrasProbadas = new LinkedHashSet<>();
        this.intentosFallidos = 0;
        this.estado = EstadoPartida.EN_CURSO;
    }

    static String normalizarPalabra(String palabra) {
        if (palabra == null) {
            throw new IllegalArgumentException("La palabra no puede ser nula.");
        }
        String normalizada = palabra.trim().toUpperCase(Locale.ROOT);
        if (!normalizada.matches("[A-ZÑ]+")) {
            throw new IllegalArgumentException("La palabra solo puede contener letras A-Z o Ñ: " + palabra);
        }
        return normalizada;
    }

    public ResultadoIntento probarLetra(char letra) {
        if (estaTerminada()) {
            throw new IllegalStateException("No se pueden probar más letras tras finalizar la partida.");
        }

        char letraNormalizada = Character.toUpperCase(letra);
        if (!esLetraValida(letraNormalizada)) {
            return ResultadoIntento.ENTRADA_INVALIDA;
        }
        if (!letrasProbadas.add(letraNormalizada)) {
            return ResultadoIntento.REPETIDA;
        }

        if (revelarLetra(letraNormalizada)) {
            if (estaPalabraCompleta()) {
                estado = EstadoPartida.GANADA;
            }
            return ResultadoIntento.ACIERTO;
        }

        intentosFallidos++;
        if (intentosFallidos >= MAX_INTENTOS) {
            estado = EstadoPartida.PERDIDA;
        }
        return ResultadoIntento.FALLO;
    }

    private boolean revelarLetra(char letraNormalizada) {
        boolean acertada = false;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letraNormalizada) {
                progreso[i] = letraNormalizada;
                acertada = true;
            }
        }
        return acertada;
    }

    private boolean estaPalabraCompleta() {
        for (char c : progreso) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    private static boolean esLetraValida(char c) {
        return (c >= 'A' && c <= 'Z') || c == 'Ñ';
    }

    public String getPalabraOculta() {
        StringBuilder sb = new StringBuilder(progreso.length * 2 - 1);
        for (int i = 0; i < progreso.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(progreso[i]);
        }
        return sb.toString();
    }

    public String getPalabraSecreta() {
        return palabraSecreta;
    }

    public Set<Character> getLetrasProbadas() {
        return Collections.unmodifiableSet(letrasProbadas);
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public int getIntentosRestantes() {
        return MAX_INTENTOS - intentosFallidos;
    }

    public EstadoPartida getEstado() {
        return estado;
    }

    public boolean estaTerminada() {
        return estado != EstadoPartida.EN_CURSO;
    }
}
