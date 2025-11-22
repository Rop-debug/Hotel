import javax.swing.JOptionPane;

public abstract class Empleado implements Mostrable {

    protected String dni;
    protected String nombres;
    protected String apellidos;
    protected String usuario;
    protected String password;
    protected String rol;

    public Empleado(String dni, String nombres, String apellidos,
                    String usuario, String password, String rol) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.usuario = usuario;
        this.password = password;
        this.rol = rol;
    }

    public boolean iniciarSesion(String u, String p) {
        return usuario.equals(u) && password.equals(p);
    }

    @Override
    public void mostrarDatos() {
        JOptionPane.showMessageDialog(null,
            "DNI: " + dni +
            "\nNombres: " + nombres +
            "\nApellidos: " + apellidos +
            "\nUsuario: " + usuario +
            "\nRol: " + rol
        );
    }

    public String getRol() {
        return rol;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getPassword() {
        return password;
    }
}