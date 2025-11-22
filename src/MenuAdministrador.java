import javax.swing.*;

public class MenuAdministrador extends JFrame {

    private Principal sistema;

    public MenuAdministrador(Principal sistema) {
        this.sistema = sistema;
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JLabel titulo = new JLabel("Menú Administrador");
        JButton btnEmp = new JButton("Gestionar Empleados");
        JButton btnHab = new JButton("Gestionar Habitaciones");
        JButton btnServ = new JButton("Gestionar Servicios");
        JButton btnRep = new JButton("Reportes");

        setLayout(new java.awt.GridLayout(5, 1));
        add(titulo);
        add(btnEmp);
        add(btnHab);
        add(btnServ);
        add(btnRep);

        setSize(300, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}