package calidadsa.calidad_psm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SmokeTest {

    @Test
    void entornoDePruebasDetectaElPaquetePrincipal() {
        assertEquals("calidadsa.calidad_psm", Calidad_PSM.class.getPackageName());
    }
}
