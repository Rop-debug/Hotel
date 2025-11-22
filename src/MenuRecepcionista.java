import javax.swing.*;

public class MenuRecepcionista extends JFrame {

    private Principal sistema;

    public MenuRecepcionista(Principal sistema) {
        this.sistema = sistema;
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JLabel titulo = new JLabel("Menú Recepcionista");
        JButton btnHues = new JButton("Gestionar Huéspedes");
        JButton btnRes = new JButton("Crear Reserva");
        JButton btnIn = new JButton("Check-in");
        JButton btnCon = new JButton("Registrar Consumo");
        JButton btnOut = new JButton("Check-out");

        setLayout(new java.awt.GridLayout(6, 1));
        add(titulo);
        add(btnHues);
        add(btnRes);
        add(btnIn);
        add(btnCon);
        add(btnOut);

        setSize(300, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}

