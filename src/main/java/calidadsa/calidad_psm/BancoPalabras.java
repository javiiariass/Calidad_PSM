package calidadsa.calidad_psm;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BancoPalabras {

    private static final List<String> PALABRAS_POR_DEFECTO = List.of(
            "AHORCADO",
            "CALIDAD",
            "CODIGO",
            "CONSOLA",
            "DEFECTO",
            "DISEÑO",
            "ENTORNO",
            "ESFUERZO",
            "JAVA",
            "METRICA",
            "PROCESO",
            "PROYECTO",
            "PRUEBA",
            "VERSION"
    );

    private final List<String> palabras;
    private final Random random;

    public BancoPalabras() {
        this(PALABRAS_POR_DEFECTO, new SecureRandom());
    }

    public BancoPalabras(List<String> palabras, Random random) {
        if (palabras == null || palabras.isEmpty()) {
            throw new IllegalArgumentException("La lista de palabras no puede ser nula ni vacía.");
        }
        if (random == null) {
            throw new IllegalArgumentException("El generador aleatorio no puede ser nulo.");
        }

        List<String> normalizadas = new ArrayList<>(palabras.size());
        for (String palabra : palabras) {
            normalizadas.add(Partida.normalizarPalabra(palabra));
        }

        this.palabras = List.copyOf(normalizadas);
        this.random = random;
    }

    public String seleccionarPalabra() {
        return palabras.get(random.nextInt(palabras.size()));
    }
}
