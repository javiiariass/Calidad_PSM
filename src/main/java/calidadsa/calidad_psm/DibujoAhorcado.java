package calidadsa.calidad_psm;

public final class DibujoAhorcado {

    private static final String[] ETAPAS = {
            """
             +---+
             |   |
                 |
                 |
                 |
                 |
            =========
            """,
            """
             +---+
             |   |
             O   |
                 |
                 |
                 |
            =========
            """,
            """
             +---+
             |   |
             O   |
             |   |
                 |
                 |
            =========
            """,
            """
             +---+
             |   |
             O   |
            /|   |
                 |
                 |
            =========
            """,
            """
             +---+
             |   |
             O   |
            /|\\  |
                 |
                 |
            =========
            """,
            """
             +---+
             |   |
             O   |
            /|\\  |
            /    |
                 |
            =========
            """,
            """
             +---+
             |   |
             O   |
            /|\\  |
            / \\  |
                 |
            =========
            """
    };

    private DibujoAhorcado() {
    }

    public static String obtenerDibujo(int intentosFallidos) {
        if (intentosFallidos < 0 || intentosFallidos >= ETAPAS.length) {
            throw new IllegalArgumentException(
                    "Los intentos fallidos deben estar entre 0 y " + (ETAPAS.length - 1) + "."
            );
        }
        return ETAPAS[intentosFallidos];
    }
}
