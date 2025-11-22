import java.time.LocalDate;

public class ConsumoServicio {
    private ServicioAdicional servicio;
    private int cantidad;
    private LocalDate fechaConsumo;

    public ConsumoServicio(ServicioAdicional servicio, int cantidad) {
        this.servicio = servicio;
        this.cantidad = cantidad;
        this.fechaConsumo = LocalDate.now();
    }

    public double calcularSubtotal() {
        return servicio.getPrecio() * cantidad;
    }

    public ServicioAdicional getServicio() { return servicio; }
    public int getCantidad() { return cantidad; }
    public LocalDate getFechaConsumo() { return fechaConsumo; }
}