package conversor;

import java.util.List;
import javax.swing.JOptionPane;

/** Ventanas del convertidor de longitud. */
public class ConvertorLongitud {

    public static void convertLength() {
        Conversion seleccion = elegir(
                "Elige la Unidad de Longitud que Deseas Convertir:",
                "CONVERSOR DE LONGITUD ALURA",
                Conversiones.LONGITUDES);
        if (seleccion == null) {
            return;
        }

        String texto = JOptionPane.showInputDialog("Ingrese la longitud en " + seleccion.origen());
        if (texto == null) {
            return; // el usuario canceló
        }
        try {
            double resultado = seleccion.convertir(Conversiones.leerNumero(texto));
            JOptionPane.showMessageDialog(null,
                    String.format("La longitud es %.2f %s", resultado, seleccion.destino()));
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Dato inválido", JOptionPane.WARNING_MESSAGE);
        }
    }

    /** Muestra la lista de opciones; devuelve null si el usuario cancela o elige "Atrás". */
    static Conversion elegir(String mensaje, String titulo, List<Conversion> conversiones) {
        Object[] opciones = new Object[conversiones.size() + 1];
        for (int i = 0; i < conversiones.size(); i++) {
            opciones[i] = conversiones.get(i);
        }
        String atras = "Atrás";
        opciones[opciones.length - 1] = atras;

        Object elegida = JOptionPane.showInputDialog(
                null, mensaje, titulo, JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
        return elegida instanceof Conversion c ? c : null;
    }
}
