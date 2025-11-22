import javax.swing.JOptionPane;

public class Administrador extends Empleado {

    private String idEmpleado;

    public Administrador(String dni, String nombres, String apellidos,
                         String usuario, String password, String idEmpleado) {

        super(dni, nombres, apellidos, usuario, password, "ADMIN");
        this.idEmpleado = idEmpleado;
    }

    @Override
    public void mostrarDatos() {
        JOptionPane.showMessageDialog(null,
            "ADMINISTRADOR" +
            "\nID: " + idEmpleado +
            "\nDNI: " + dni +
            "\nNombres: " + nombres +
            "\nApellidos: " + apellidos +
            "\nUsuario: " + usuario
        );
    }
}