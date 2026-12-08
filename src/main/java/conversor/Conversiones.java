package conversor;

import java.util.List;

/** Catálogo de conversiones disponibles (misma lista y tasas del programa original). */
public final class Conversiones {

    private Conversiones() {
    }

    public static final List<Conversion> MONEDAS = List.of(
            new Conversion("Soles a Dólares", 0.28),
            new Conversion("Dólares a Soles", 1 / 0.28),
            new Conversion("Soles a Euros", 0.23),
            new Conversion("Euros a Soles", 1 / 0.23),
            new Conversion("Soles a Libras Esterlinas", 0.20),
            new Conversion("Libras Esterlinas a Soles", 1 / 0.20),
            new Conversion("Soles a Yen Japonés", 30.10),
            new Conversion("Yen Japonés a Soles", 1 / 30.10),
            new Conversion("Soles a Won sul-coreano", 318.70),
            new Conversion("Won sul-coreano a Soles", 1 / 318.70)
    );

    public static final List<Conversion> LONGITUDES = List.of(
            new Conversion("Kilómetros a Metros", 1000),
            new Conversion("Metros a Centímetros", 100),
            new Conversion("Metros a Kilómetros", 0.001),
            new Conversion("Centímetros a Metros", 0.01)
    );

    /**
     * Convierte el texto escrito por el usuario a número.
     * Acepta coma o punto decimal.
     *
     * @throws IllegalArgumentException si el texto está vacío o no es un número válido
     */
    public static double leerNumero(String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Debes ingresar un número.");
        }
        try {
            double valor = Double.parseDouble(texto.trim().replace(',', '.'));
            if (Double.isNaN(valor) || Double.isInfinite(valor)) {
                throw new NumberFormatException();
            }
            return valor;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("\"" + texto + "\" no es un número válido.");
        }
    }
}
