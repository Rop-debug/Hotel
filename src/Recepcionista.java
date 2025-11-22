import javax.swing.JOptionPane;

public class Recepcionista extends Empleado {

    private String idEmpleado;
    private String turno;

    public Recepcionista(String dni, String nombres, String apellidos,
                         String usuario, String password,
                         String idEmpleado, String turno) {

        super(dni, nombres, apellidos, usuario, password, "RECEP");
        this.idEmpleado = idEmpleado;
        this.turno = turno;
    }

    @Override
    public void mostrarDatos() {
        JOptionPane.showMessageDialog(null,
            "RECEPCIONISTA" +
            "\nID: " + idEmpleado +
            "\nDNI: " + dni +
            "\nNombres: " + nombres +
            "\nApellidos: " + apellidos +
            "\nTurno: " + turno +
            "\nUsuario: " + usuario
        );
    }
}