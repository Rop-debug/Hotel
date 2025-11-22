import javax.swing.JOptionPane;

public class Herramientas {

    public static String leerTexto(String msg) {
        String r = JOptionPane.showInputDialog(msg);
        if (r == null) return "";
        return r.trim();
    }

    public static int leerEntero(String msg) {
        while (true) {
            try {
                String r = JOptionPane.showInputDialog(msg);
                if (r == null) return -1;
                return Integer.parseInt(r.trim());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
            }
        }
    }

    public static double leerDouble(String msg) {
        while (true) {
            try {
                String r = JOptionPane.showInputDialog(msg);
                if (r == null) return -1;
                return Double.parseDouble(r.trim());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número válido");
            }
        }
    }
}
