import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {
    private String idReserva;
    private Huesped huesped;
    private Habitacion habitacion; // puede ser null si reserva por tipo (simplificación)
    private String tipoHabitacion; // cuando reserva por tipo
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double precioTotalHabitacion;
    private String estadoReserva; // pendiente, activa, finalizada, cancelada

    public Reserva(String idReserva, Huesped huesped, Habitacion habitacion, String tipoHabitacion,
                   LocalDate fechaInicio, LocalDate fechaFin) {
        this.idReserva = idReserva;
        this.huesped = huesped;
        this.habitacion = habitacion;
        this.tipoHabitacion = tipoHabitacion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estadoReserva = "pendiente";
        this.precioTotalHabitacion = calcularPrecio();
    }

    public String getIdReserva() { return idReserva; }
    public Huesped getHuesped() { return huesped; }
    public Habitacion getHabitacion() { return habitacion; }
    public void setHabitacion(Habitacion h) { this.habitacion = h; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public String getEstadoReserva() { return estadoReserva; }
    public void setEstadoReserva(String s) { this.estadoReserva = s; }

    public int calcularNoches() {
        long dias = ChronoUnit.DAYS.between(fechaInicio, fechaFin);
        return (int)Math.max(dias, 1);
    }

    public double calcularPrecio() {
        // si habitacion asignada usa su precio, si no retorna 0 (se calculará cuando asigne habitacion)
        if (habitacion != null) {
            return calcularNoches() * habitacion.getPrecioPorNoche();
        } else {
            return 0.0;
        }
    }

    public boolean esActiva(LocalDate hoy) {
        return (estadoReserva.equals("activa") ||
            (!hoy.isBefore(fechaInicio) && !hoy.isAfter(fechaFin)));
    }
}
