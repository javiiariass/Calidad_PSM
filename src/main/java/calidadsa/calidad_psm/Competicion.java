package calidadsa.calidad_psm;

import java.util.Locale;

public class Competicion {

    public static final int MAX_PARTIDAS = 5;
    public static final int VICTORIAS_PARA_GANAR = 3;

    private final String jugador1;
    private final String jugador2;
    private int puntosJugador1;
    private int puntosJugador2;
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
        this.puntosJugador1 = 0;
        this.puntosJugador2 = 0;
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

    public int getPartidasJugadas() {
        return puntosJugador1 + puntosJugador2;
    }

    public int getPuntosJugador1() {
        return puntosJugador1;
    }

    public int getPuntosJugador2() {
        return puntosJugador2;
    }

    public String getJugadorRetador() {
        return esTurnoRetadorJugador1() ? jugador1 : jugador2;
    }

    public String getJugadorAdivinador() {
        return esTurnoRetadorJugador1() ? jugador2 : jugador1;
    }

    public void registrarResultadoPartida(EstadoPartida resultado) {
        if (estaTerminada()) {
            throw new IllegalStateException("La competición ya ha finalizado.");
        }
        if (resultado == null || resultado == EstadoPartida.EN_CURSO) {
            throw new IllegalArgumentException("El resultado de la partida debe ser GANADA o PERDIDA.");
        }
        boolean puntuaJugador1 = esTurnoRetadorJugador1()
                ? resultado == EstadoPartida.PERDIDA
                : resultado == EstadoPartida.GANADA;
        if (puntuaJugador1) {
            puntosJugador1++;
        } else {
            puntosJugador2++;
        }
        if (!estaTerminada()) {
            avanzarRonda();
        }
    }

    public boolean estaTerminada() {
        return puntosJugador1 >= VICTORIAS_PARA_GANAR || puntosJugador2 >= VICTORIAS_PARA_GANAR;
    }

    public String getGanador() {
        if (puntosJugador1 >= VICTORIAS_PARA_GANAR) {
            return jugador1;
        }
        if (puntosJugador2 >= VICTORIAS_PARA_GANAR) {
            return jugador2;
        }
        return null;
    }

    private boolean esTurnoRetadorJugador1() {
        return rondaActual % 2 != 0;
    }

    void avanzarRonda() {
        if (estaTerminada() || rondaActual >= MAX_PARTIDAS) {
            throw new IllegalStateException("No se pueden superar las " + MAX_PARTIDAS + " rondas.");
        }
        rondaActual++;
    }
}
