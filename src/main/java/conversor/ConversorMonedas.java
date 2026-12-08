package conversor;

import javax.swing.JOptionPane;

/** Ventanas del convertidor de monedas. */
public class ConversorMonedas {

    public static void convertCurrency() {
        Conversion seleccion = ConvertorLongitud.elegir(
                "Elige la Moneda que Deseas Convertir:",
                "CONVERSOR DE MONEDAS ALURA",
                Conversiones.MONEDAS);
        if (seleccion == null) {
            return;
        }

        String texto = JOptionPane.showInputDialog("Ingrese monto de " + seleccion.origen() + ":");
        if (texto == null) {
            return; // el usuario canceló
        }
        try {
            double resultado = seleccion.convertir(Conversiones.leerNumero(texto));
            JOptionPane.showMessageDialog(null,
                    String.format("Tienes %.2f %s", resultado, seleccion.destino()));
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Dato inválido", JOptionPane.WARNING_MESSAGE);
        }
    }

}
