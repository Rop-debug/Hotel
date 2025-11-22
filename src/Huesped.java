import javax.swing.JOptionPane;

public class Huesped implements Mostrable {

    private String dni;
    private String idHuesped;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;
    private String fechaNacimiento;
    private String nacionalidad;

    public Huesped(String dni, String idHuesped, String nombres, 
                   String apellidos, String telefono, String correo,
                   String fechaNacimiento, String nacionalidad) {

        this.dni = dni;
        this.idHuesped = idHuesped;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
        this.fechaNacimiento = fechaNacimiento;
        this.nacionalidad = nacionalidad;
    }

    @Override
    public void mostrarDatos() {
        JOptionPane.showMessageDialog(null,
            "HUESPED" +
            "\nID: " + idHuesped +
            "\nDNI: " + dni +
            "\nNombres: " + nombres +
            "\nApellidos: " + apellidos +
            "\nTelefono: " + telefono +
            "\nCorreo: " + correo
        );
    }

    public String getIdHuesped() {
        return idHuesped;
    }
}