import java.time.LocalDate;

public class Estadia {
    private Reserva reserva;
    private ConsumoServicio[] listaConsumos;
    private int consumoCount;
    private double totalFinal;
    private LocalDate fechaCheckIn;
    private LocalDate fechaCheckOut;
    private String estadoEstadia; // activa, finalizada

    public Estadia(Reserva reserva) {
        this.reserva = reserva;
        this.listaConsumos = new ConsumoServicio[50];
        this.consumoCount = 0;
        this.fechaCheckIn = LocalDate.now();
        this.estadoEstadia = "activa";
        this.totalFinal = 0.0;
    }

    public boolean registrarConsumo(ConsumoServicio c) {
        if (consumoCount < listaConsumos.length) {
            listaConsumos[consumoCount++] = c;
            return true;
        }
        return false;
    }

    public double calcularTotalFinal() {
        double totalServicios = 0.0;
        for (int i = 0; i < consumoCount; i++) {
            totalServicios += listaConsumos[i].calcularSubtotal();
        }
        double totalHabitacion = reserva.calcularPrecio();
        totalFinal = totalHabitacion + totalServicios;
        return totalFinal;
    }

    public void finalizarEstadia() {
        this.estadoEstadia = "finalizada";
        this.fechaCheckOut = LocalDate.now();
        if (reserva.getHabitacion() != null) {
            reserva.getHabitacion().setEstadoHabitacion("Sucia");
        }
        reserva.setEstadoReserva("finalizada");
    }

    public Reserva getReserva() { return reserva; }
    public ConsumoServicio[] getListaConsumos() { return listaConsumos; }
    public int getConsumoCount() { return consumoCount; }
    public String getEstadoEstadia() { return estadoEstadia; }
}
