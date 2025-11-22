import javax.swing.JOptionPane;

public class Habitacion implements Mostrable {
    private int numero;
    private int capacidadMaxima;
    private double precioPorNoche;
    private String tipo; // Simple, Doble, Suite
    private String estadoHabitacion; // Libre, Reservada, Ocupada, Sucia, Limpieza
    private String descripcion;

    public Habitacion(int numero, int capacidadMaxima, double precioPorNoche, String tipo, String descripcion) {
        this.numero = numero;
        this.capacidadMaxima = capacidadMaxima;
        this.precioPorNoche = precioPorNoche;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.estadoHabitacion = "Libre";
    }

    public int getNumero() { return numero; }
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public double getPrecioPorNoche() { return precioPorNoche; }
    public String getTipo() { return tipo; }
    public String getEstadoHabitacion() { return estadoHabitacion; }
    public void setEstadoHabitacion(String estado) { this.estadoHabitacion = estado; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String d) { this.descripcion = d; }

    public void marcarOcupada() { this.estadoHabitacion = "Ocupada"; }
    public void marcarLibre() { this.estadoHabitacion = "Libre"; }
    public void marcarSucia() { this.estadoHabitacion = "Sucia"; }
    public void marcarLimpieza() { this.estadoHabitacion = "Limpieza"; }

    @Override
    public void mostrarDatos() {
        JOptionPane.showMessageDialog(null,
            "Habitación: " + numero +
            "\nTipo: " + tipo +
            "\nCapacidad: " + capacidadMaxima +
            "\nPrecio/noche: S/." + precioPorNoche +
            "\nEstado: " + estadoHabitacion +
            "\nDesc: " + descripcion
        );
    }
}
