package calidadsa.calidad_psm;

import java.util.Locale;

public class Competicion {

    public static final int MAX_PARTIDAS = 5;
    public static final int VICTORIAS_PARA_GANAR = 3;

    private final String jugador1;
    private final String jugador2;
    private int rondaActual;

    public Competicion() {
        this("Jugador 1", "Jugador 2");
    }

    public Competicion(String jugador1, String jugador2) {
        this.jugador1 = normalizarNombre(jugador1, "El nombre del jugador 1 no puede ser nulo ni estar vacío.");
        this.jugador2 = normalizarNombre(jugador2, "El nombre del jugador 2 no puede ser nulo ni estar vacío.");
        if (this.jugador1.toLowerCase(Locale.ROOT).equals(this.jugador2.toLowerCase(Locale.ROOT))) {
            throw new IllegalArgumentException("Los dos jugadores deben tener nombres distintos.");
        }
        this.rondaActual = 1;
    }

    private static String normalizarNombre(String nombre, String mensajeError) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(mensajeError);
        }
        return nombre.trim();
    }

    public String getJugador1() {
        return jugador1;
    }

    public String getJugador2() {
        return jugador2;
    }

    public int getNumeroRonda() {
        return rondaActual;
    }

    public String getJugadorRetador() {
        return esTurnoRetadorJugador1() ? jugador1 : jugador2;
    }

    public String getJugadorAdivinador() {
        return esTurnoRetadorJugador1() ? jugador2 : jugador1;
    }

    private boolean esTurnoRetadorJugador1() {
        return rondaActual % 2 != 0;
    }

    void avanzarRonda() {
        if (rondaActual >= MAX_PARTIDAS) {
            throw new IllegalStateException("No se pueden superar las " + MAX_PARTIDAS + " rondas.");
        }
        rondaActual++;
    }
}
