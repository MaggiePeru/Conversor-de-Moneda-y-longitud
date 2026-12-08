package conversor;

/**
 * Una conversión concreta, por ejemplo "Soles a Dólares".
 * Guarda el texto que ve el usuario y el factor por el que se multiplica.
 */
public record Conversion(String etiqueta, double factor) {

    private static final String SEPARADOR = " a ";

    /** Unidad o moneda de origen: "Soles" en "Soles a Dólares". */
    public String origen() {
        return etiqueta.substring(0, etiqueta.indexOf(SEPARADOR));
    }

    /** Unidad o moneda de destino: "Dólares" en "Soles a Dólares". */
    public String destino() {
        return etiqueta.substring(etiqueta.indexOf(SEPARADOR) + SEPARADOR.length());
    }

    public double convertir(double valor) {
        return valor * factor;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
