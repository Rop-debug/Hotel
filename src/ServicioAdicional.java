import javax.swing.JOptionPane;

public class ServicioAdicional implements Mostrable {
    private String idServicio;
    private String nombre;
    private String tipoServicio;
    private double precio;
    private String descripcion;

    public ServicioAdicional(String idServicio, String nombre, String tipoServicio, double precio, String descripcion) {
        this.idServicio = idServicio;
        this.nombre = nombre;
        this.tipoServicio = tipoServicio;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    public String getIdServicio() { return idServicio; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public String getTipoServicio() { return tipoServicio; }

    @Override
    public void mostrarDatos() {
        JOptionPane.showMessageDialog(null,
            "Servicio: " + nombre +
            "\nID: " + idServicio +
            "\nTipo: " + tipoServicio +
            "\nPrecio: S/." + precio +
            "\nDesc: " + descripcion
        );
    }
}
