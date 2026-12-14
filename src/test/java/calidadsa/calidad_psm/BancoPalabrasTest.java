package calidadsa.calidad_psm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BancoPalabrasTest {

    @Test
    void seleccionaPalabraValidaDelBancoPredefinido() {
        BancoPalabras banco = new BancoPalabras();

        String palabra = banco.seleccionarPalabra();

        assertNotNull(palabra);
        assertFalse(palabra.isBlank());
        assertTrue(palabra.matches("[A-ZÑ]+"));
    }

    @Test
    void seleccionaPalabraDeterministaConRandom() {
        List<String> palabras = List.of("JAVA", "CALIDAD", "DISEÑO");
        Random semillaEsperada = new Random(0);
        String esperada = palabras.get(semillaEsperada.nextInt(palabras.size()));
        BancoPalabras banco = new BancoPalabras(palabras, new Random(0));

        assertEquals(esperada, banco.seleccionarPalabra());
    }

    @Test
    void normalizaPalabrasPersonalizadasAMayusculas() {
        BancoPalabras banco = new BancoPalabras(List.of("  diseño "), new Random(0));

        assertEquals("DISEÑO", banco.seleccionarPalabra());
    }

    @Test
    void copiaDefensivaImpideModificarElBancoExternamente() {
        List<String> listaMutable = new ArrayList<>(List.of("JAVA"));
        BancoPalabras banco = new BancoPalabras(listaMutable, new Random(0));
        listaMutable.clear();

        assertEquals("JAVA", banco.seleccionarPalabra());
    }

    @Test
    void rechazaListaDePalabrasNulaOVacia() {
        Random random = new Random(0);
        assertThrows(IllegalArgumentException.class, () -> new BancoPalabras(null, random));
        assertThrows(IllegalArgumentException.class, () -> new BancoPalabras(List.of(), random));
    }

    @Test
    void rechazaRandomNulo() {
        List<String> palabras = List.of("JAVA");
        assertThrows(IllegalArgumentException.class, () -> new BancoPalabras(palabras, null));
    }

    @Test
    void rechazaListaConPalabraInvalida() {
        Random random = new Random(0);
        List<String> conNulo = Arrays.asList("JAVA", null);
        List<String> conVacia = List.of("JAVA", "   ");
        List<String> conNumero = List.of("JAVA1");

        assertThrows(IllegalArgumentException.class, () -> new BancoPalabras(conNulo, random));
        assertThrows(IllegalArgumentException.class, () -> new BancoPalabras(conVacia, random));
        assertThrows(IllegalArgumentException.class, () -> new BancoPalabras(conNumero, random));
    }
}
