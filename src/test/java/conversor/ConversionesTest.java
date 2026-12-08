package conversor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConversionesTest {

    private static Conversion buscar(List<Conversion> lista, String etiqueta) {
        return lista.stream().filter(c -> c.etiqueta().equals(etiqueta)).findFirst().orElseThrow();
    }

    @Test
    void solesADolares() {
        assertEquals(28.0, buscar(Conversiones.MONEDAS, "Soles a Dólares").convertir(100), 1e-9);
    }

    @Test
    void dolaresASolesEsLaInversa() {
        Conversion ida = buscar(Conversiones.MONEDAS, "Soles a Dólares");
        Conversion vuelta = buscar(Conversiones.MONEDAS, "Dólares a Soles");
        assertEquals(100.0, vuelta.convertir(ida.convertir(100)), 1e-9);
    }

    @Test
    void cadaParDeMonedasEsInverso() {
        List<Conversion> m = Conversiones.MONEDAS;
        for (int i = 0; i < m.size(); i += 2) {
            assertEquals(1.0, m.get(i).factor() * m.get(i + 1).factor(), 1e-9, m.get(i).etiqueta());
        }
    }

    @Test
    void longitudes() {
        assertEquals(2500.0, buscar(Conversiones.LONGITUDES, "Kilómetros a Metros").convertir(2.5), 1e-9);
        assertEquals(350.0, buscar(Conversiones.LONGITUDES, "Metros a Centímetros").convertir(3.5), 1e-9);
        assertEquals(1.5, buscar(Conversiones.LONGITUDES, "Metros a Kilómetros").convertir(1500), 1e-9);
        assertEquals(1.2, buscar(Conversiones.LONGITUDES, "Centímetros a Metros").convertir(120), 1e-9);
    }

    @Test
    void origenYDestinoSeSeparanDeLaEtiqueta() {
        Conversion c = buscar(Conversiones.MONEDAS, "Soles a Libras Esterlinas");
        assertEquals("Soles", c.origen());
        assertEquals("Libras Esterlinas", c.destino());
    }

    @Test
    void leerNumeroAceptaPuntoYComa() {
        assertEquals(12.5, Conversiones.leerNumero("12.5"), 0);
        assertEquals(12.5, Conversiones.leerNumero(" 12,5 "), 0);
    }

    @Test
    void leerNumeroRechazaTextoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> Conversiones.leerNumero("abc"));
        assertThrows(IllegalArgumentException.class, () -> Conversiones.leerNumero(""));
        assertThrows(IllegalArgumentException.class, () -> Conversiones.leerNumero(null));
        assertThrows(IllegalArgumentException.class, () -> Conversiones.leerNumero("NaN"));
    }
}
