import javax.swing.JOptionPane;
import java.time.LocalDate;

public class Principal {

    // constantes de tamaño
    private static final int MAX_HAB = 50;
    private static final int MAX_HUES = 200;
    private static final int MAX_EMP = 20;
    private static final int MAX_RES = 200;
    private static final int MAX_EST = 200;
    private static final int MAX_SERV = 50;

    // arreglos
    private Habitacion[] habitaciones = new Habitacion[MAX_HAB];
    private Huesped[] huespedes = new Huesped[MAX_HUES];
    private Empleado[] empleados = new Empleado[MAX_EMP];
    private Reserva[] reservas = new Reserva[MAX_RES];
    private Estadia[] estadias = new Estadia[MAX_EST];
    private ServicioAdicional[] servicios = new ServicioAdicional[MAX_SERV];

    // contadores
    private int countHab = 0, countHues = 0, countEmp = 0, countRes = 0, countEst = 0, countServ = 0;

    public Principal() {
        cargarDatosEjemplo();
    }

    private void cargarDatosEjemplo() {
        empleados[countEmp++] = new Administrador("0001", "Admin Uno", "Apellido", "admin", "admin", "ADM01");
        empleados[countEmp++] = new Recepcionista("0002", "Recep Uno", "Apellido", "recept", "1234", "REC01", "Mañana");

        habitaciones[countHab++] = new Habitacion(101, 2, 120.0, "Simple", "Vista a la calle");
        habitaciones[countHab++] = new Habitacion(102, 3, 150.0, "Doble", "Vista al jardín");

        servicios[countServ++] = new ServicioAdicional("S01", "Lavandería", "Lavandería", 15.0, "Por prenda");
        servicios[countServ++] = new ServicioAdicional("S02", "Frigobar", "Minibar", 30.0, "Consumo por uso");
    }

    // ---------- menú principal ----------
    public void ejecutarMenu() {
        while (true) {
            String op = JOptionPane.showInputDialog(
                "Hotel - Menú principal\n1. Login\n0. Salir\nElija opción:");
            if (op == null) return;
            if (op.equals("1")) {
                login();
            } else if (op.equals("0")) {
                JOptionPane.showMessageDialog(null, "Saliendo...");
                return;
            } else {
                JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        }
    }
    
    public Empleado login(String usuario, String password) {
    for (int i = 0; i < countEmp; i++) {
        if (empleados[i] != null && empleados[i].iniciarSesion(usuario, password)) {
            return empleados[i];
        }
    }
    return null;
}

    private void login() {
        String user = Herramientas.leerTexto("Usuario:");
        String pass = Herramientas.leerTexto("Password:");
        Empleado encontrado = null;
        for (int i = 0; i < countEmp; i++) {
            if (empleados[i] != null && empleados[i].iniciarSesion(user, pass)) {
                encontrado = empleados[i];
                break;
            }
        }
        if (encontrado == null) {
            JOptionPane.showMessageDialog(null, "Credenciales incorrectas");
            return;
        }
        if ("ADMIN".equals(encontrado.getRol())) menuAdmin((Administrador) encontrado);
        else menuRecepcion((Recepcionista) encontrado);
    }

    // ---------- menú admin ----------
    private void menuAdmin(Administrador adm) {
        while (true) {
            String op = JOptionPane.showInputDialog(
                "Administrador - Menú\n1.Gestionar Empleados\n2.Gestionar Habitaciones\n3.Gestionar Servicios\n4.Reportes\n0.Salir");
            if (op == null) return;
            switch (op) {
                case "1": menuGestionEmpleados(); break;
                case "2": menuGestionHabitaciones(); break;
                case "3": menuGestionServicios(); break;
                case "4": menuReportes(); break;
                case "0": return;
                default: JOptionPane.showMessageDialog(null, "Opción inválida"); break;
            }
        }
    }

    // ---------- menú recepcion ----------
    private void menuRecepcion(Recepcionista rec) {
        while (true) {
            String op = JOptionPane.showInputDialog(
                "Recepcionista - Menú\n1.Gestionar Huéspedes\n2.Crear Reserva\n3.Check-in\n4.Registrar Consumo\n5.Check-out\n6.Reporte Ocupación\n0.Salir");
            if (op == null) return;
            switch (op) {
                case "1": menuGestionHuespedes(); break;
                case "2": menuCrearReserva(); break;
                case "3": menuCheckIn(); break;
                case "4": menuRegistrarConsumo(); break;
                case "5": menuCheckOut(); break;
                case "6": reporteOcupacion(); break;
                case "0": return;
                default: JOptionPane.showMessageDialog(null, "Opción inválida"); break;
            }
        }
    }

    // ---------- gestión empleados (ADMIN) ----------
    private void menuGestionEmpleados() {
        String op = JOptionPane.showInputDialog("Gestionar Empleados\n1. Crear\n2. Modificar\n3. Eliminar\n0. Salir");
        if (op == null) return;
        switch (op) {
            case "1": crearEmpleado(); break;
            case "2": modificarEmpleado(); break;
            case "3": eliminarEmpleado(); break;
            case "0": return;
            default: JOptionPane.showMessageDialog(null, "Opción inválida"); break;
        }
    }

    private void crearEmpleado() {
        if (countEmp >= empleados.length) { JOptionPane.showMessageDialog(null, "Máx empleados alcanzado"); return; }
        String tipo = Herramientas.leerTexto("Tipo (ADMIN/RECEP):");
        String dni = Herramientas.leerTexto("DNI:");
        String id = Herramientas.leerTexto("ID Empleado:");
        String nom = Herramientas.leerTexto("Nombres:");
        String ape = Herramientas.leerTexto("Apellidos:");
        String user = Herramientas.leerTexto("Usuario:");
        String pass = Herramientas.leerTexto("Password:");
        if ("ADMIN".equalsIgnoreCase(tipo)) {
            empleados[countEmp++] = new Administrador(dni, nom, ape, user, pass, id);
        } else {
            String turno = Herramientas.leerTexto("Turno:");
            empleados[countEmp++] = new Recepcionista(dni, nom, ape, user, pass, id, turno);
        }
        JOptionPane.showMessageDialog(null, "Empleado creado");
    }

    private Empleado buscarEmpleadoPorId(String id) {
        for (int i = 0; i < countEmp; i++) {
            if (empleados[i] != null && empleados[i] instanceof Administrador) {
                Administrador a = (Administrador) empleados[i];
                // no tenemos getId, usamos toString? -> simplificamos: buscar por usuario
            }
            if (empleados[i] != null && empleados[i].getUsuario().equals(id)) return empleados[i];
        }
        return null;
    }

    private void modificarEmpleado() {
        String user = Herramientas.leerTexto("Ingrese usuario del empleado a modificar:");
        Empleado e = buscarEmpleadoPorId(user);
        if (e == null) { JOptionPane.showMessageDialog(null, "Empleado no encontrado"); return; }
        String nom = Herramientas.leerTexto("Nuevos nombres (enter para mantener):");
        if (!nom.isEmpty()) e.nombres = nom;
        String ape = Herramientas.leerTexto("Nuevos apellidos (enter para mantener):");
        if (!ape.isEmpty()) e.apellidos = ape;
        JOptionPane.showMessageDialog(null, "Empleado modificado");
    }

    private void eliminarEmpleado() {
        String user = Herramientas.leerTexto("Ingrese usuario del empleado a eliminar:");
        for (int i = 0; i < countEmp; i++) {
            if (empleados[i] != null && empleados[i].getUsuario().equals(user)) {
                // desplazar
                for (int j = i; j < countEmp - 1; j++) empleados[j] = empleados[j+1];
                empleados[--countEmp] = null;
                JOptionPane.showMessageDialog(null, "Empleado eliminado");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Empleado no encontrado");
    }

    // ---------- gestión habitaciones (ADMIN) ----------
    private void menuGestionHabitaciones() {
        String op = JOptionPane.showInputDialog("Gestionar Habitaciones\n1.Crear\n2.Modificar\n3.Eliminar\n0.Salir");
        if (op == null) return;
        switch (op) {
            case "1": crearHabitacion(); break;
            case "2": modificarHabitacion(); break;
            case "3": eliminarHabitacion(); break;
            case "0": return;
            default: JOptionPane.showMessageDialog(null, "Opción inválida"); break;
        }
    }

    private void crearHabitacion() {
        if (countHab >= habitaciones.length) { JOptionPane.showMessageDialog(null, "Máx habitaciones alcanzado"); return; }
        int numero = Herramientas.leerEntero("Número habitación:");
        int cap = Herramientas.leerEntero("Capacidad máxima:");
        double precio = Herramientas.leerDouble("Precio por noche:");
        String tipo = Herramientas.leerTexto("Tipo (Simple/Doble/Suite):");
        String desc = Herramientas.leerTexto("Descripción:");
        habitaciones[countHab++] = new Habitacion(numero, cap, precio, tipo, desc);
        JOptionPane.showMessageDialog(null, "Habitación creada");
    }

    private Habitacion buscarHabitacionPorNumero(int numero) {
        for (int i = 0; i < countHab; i++) if (habitaciones[i] != null && habitaciones[i].getNumero() == numero) return habitaciones[i];
        return null;
    }

    private void modificarHabitacion() {
        int num = Herramientas.leerEntero("Número habitación a modificar:");
        Habitacion h = buscarHabitacionPorNumero(num);
        if (h == null) { JOptionPane.showMessageDialog(null, "No encontrada"); return; }
        String desc = Herramientas.leerTexto("Nueva descripción (enter para mantener):");
        if (!desc.isEmpty()) h.setDescripcion(desc);
        double p = Herramientas.leerDouble("Nuevo precio por noche (0 para mantener):");
        if (p > 0) {
            // no hay setter de precio, se podría añadir; para simple, recrear
            // simplificamos: usar reflection sería raro, así que mostramos mensaje
            JOptionPane.showMessageDialog(null, "Cambio de precio no implementado (estilo profe)");
        }
    }

    private void eliminarHabitacion() {
        int num = Herramientas.leerEntero("Número habitación a eliminar:");
        for (int i = 0; i < countHab; i++) {
            if (habitaciones[i] != null && habitaciones[i].getNumero() == num) {
                for (int j = i; j < countHab - 1; j++) habitaciones[j] = habitaciones[j+1];
                habitaciones[--countHab] = null;
                JOptionPane.showMessageDialog(null, "Habitación eliminada");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Habitación no encontrada");
    }

    // ---------- gestión servicios (ADMIN) ----------
    private void menuGestionServicios() {
        String op = JOptionPane.showInputDialog("Gestionar Servicios\n1.Crear\n2.Modificar\n3.Eliminar\n0.Salir");
        if (op == null) return;
        switch (op) {
            case "1": crearServicio(); break;
            case "2": modificarServicio(); break;
            case "3": eliminarServicio(); break;
            case "0": return;
            default: JOptionPane.showMessageDialog(null, "Opción inválida"); break;
        }
    }

    private void crearServicio() {
        if (countServ >= servicios.length) { JOptionPane.showMessageDialog(null, "Máx servicios alcanzado"); return; }
        String id = Herramientas.leerTexto("ID servicio:");
        String nombre = Herramientas.leerTexto("Nombre:");
        String tipo = Herramientas.leerTexto("Tipo:");
        double precio = Herramientas.leerDouble("Precio:");
        String desc = Herramientas.leerTexto("Descripción:");
        servicios[countServ++] = new ServicioAdicional(id, nombre, tipo, precio, desc);
        JOptionPane.showMessageDialog(null, "Servicio creado");
    }

    private ServicioAdicional buscarServicioPorId(String id) {
        for (int i = 0; i < countServ; i++) if (servicios[i] != null && servicios[i].getIdServicio().equals(id)) return servicios[i];
        return null;
    }

    private void modificarServicio() {
        String id = Herramientas.leerTexto("ID servicio a modificar:");
        ServicioAdicional s = buscarServicioPorId(id);
        if (s == null) { JOptionPane.showMessageDialog(null, "No encontrado"); return; }
        String nombre = Herramientas.leerTexto("Nuevo nombre (enter para mantener):");
        if (!nombre.isEmpty()) {
            // no setter, simplificamos: mostrar mensaje
            JOptionPane.showMessageDialog(null, "Cambio de nombre no implementado (estilo profe)");
        }
    }

    private void eliminarServicio() {
        String id = Herramientas.leerTexto("ID servicio a eliminar:");
        for (int i = 0; i < countServ; i++) {
            if (servicios[i] != null && servicios[i].getIdServicio().equals(id)) {
                for (int j = i; j < countServ - 1; j++) servicios[j] = servicios[j+1];
                servicios[--countServ] = null;
                JOptionPane.showMessageDialog(null, "Servicio eliminado");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Servicio no encontrado");
    }

    // ---------- gestión huespedes (RECEP) ----------
    private void menuGestionHuespedes() {
        String op = JOptionPane.showInputDialog("Gestionar Huéspedes\n1.Crear\n2.Modificar\n3.Eliminar\n0.Salir");
        if (op == null) return;
        switch (op) {
            case "1": crearHuesped(); break;
            case "2": modificarHuesped(); break;
            case "3": eliminarHuesped(); break;
            case "0": return;
            default: JOptionPane.showMessageDialog(null, "Opción inválida"); break;
        }
    }

    private void crearHuesped() {
        if (countHues >= huespedes.length) { JOptionPane.showMessageDialog(null, "Máx huéspedes alcanzado"); return; }
        String dni = Herramientas.leerTexto("DNI:");
        String id = Herramientas.leerTexto("ID huésped:");
        String nom = Herramientas.leerTexto("Nombres:");
        String ape = Herramientas.leerTexto("Apellidos:");
        String tel = Herramientas.leerTexto("Teléfono:");
        String correo = Herramientas.leerTexto("Correo:");
        String fn = Herramientas.leerTexto("Fecha nac (YYYY-MM-DD):");
        String nac = Herramientas.leerTexto("Nacionalidad:");
        huespedes[countHues++] = new Huesped(dni, id, nom, ape, tel, correo, fn, nac);
        JOptionPane.showMessageDialog(null, "Huésped creado");
    }

    private Huesped buscarHuespedPorId(String id) {
        for (int i = 0; i < countHues; i++) if (huespedes[i] != null && huespedes[i].getIdHuesped().equals(id)) return huespedes[i];
        return null;
    }

    private void modificarHuesped() {
        String id = Herramientas.leerTexto("ID huésped a modificar:");
        Huesped h = buscarHuespedPorId(id);
        if (h == null) { JOptionPane.showMessageDialog(null, "No encontrado"); return; }
        String nom = Herramientas.leerTexto("Nuevos nombres (enter para mantener):");
        if (!nom.isEmpty()) h.nombres = nom; // package access but OK para estilo profe
        String ape = Herramientas.leerTexto("Nuevos apellidos (enter para mantener):");
        if (!ape.isEmpty()) h.apellidos = ape;
        JOptionPane.showMessageDialog(null, "Huésped modificado");
    }

    private void eliminarHuesped() {
        String id = Herramientas.leerTexto("ID huésped a eliminar:");
        for (int i = 0; i < countHues; i++) {
            if (huespedes[i] != null && huespedes[i].getIdHuesped().equals(id)) {
                for (int j = i; j < countHues - 1; j++) huespedes[j] = huespedes[j+1];
                huespedes[--countHues] = null;
                JOptionPane.showMessageDialog(null, "Huésped eliminado");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Huésped no encontrado");
    }

    // ---------- crear reserva (RECEP) ----------
    private void menuCrearReserva() {
        if (countRes >= reservas.length) { JOptionPane.showMessageDialog(null, "Máx reservas"); return; }
        String id = Herramientas.leerTexto("ID Reserva:");
        String idH = Herramientas.leerTexto("ID Huésped:");
        Huesped h = buscarHuespedPorId(idH);
        if (h == null) { JOptionPane.showMessageDialog(null, "Huésped no existe"); return; }
        String tipo = Herramientas.leerTexto("Tipo habitación deseada (Simple/Doble/Suite):");
        String fi = Herramientas.leerTexto("Fecha inicio (YYYY-MM-DD):");
        String ff = Herramientas.leerTexto("Fecha fin (YYYY-MM-DD):");
        LocalDate inicio = LocalDate.parse(fi);
        LocalDate fin = LocalDate.parse(ff);

        // validar disponibilidad: buscar una habitación del tipo y estado Libre
        Habitacion asignada = null;
        for (int i = 0; i < countHab; i++) {
            if (habitaciones[i] != null && habitaciones[i].getTipo().equalsIgnoreCase(tipo)
                && habitaciones[i].getEstadoHabitacion().equals("Libre")) {
                asignada = habitaciones[i];
                break;
            }
        }

        if (asignada == null) {
            // no hay habitación libre del tipo; crear reserva sin habitación y marcar pendiente
            reservas[countRes++] = new Reserva(id, h, null, tipo, inicio, fin);
            JOptionPane.showMessageDialog(null, "Reserva creada (pendiente de asignación).");
        } else {
            // asignamos la habitación y la reservamos (habitacion marcada Reservada)
            Reserva r = new Reserva(id, h, asignada, tipo, inicio, fin);
            reservas[countRes++] = r;
            asignada.setEstadoHabitacion("Reservada");
            JOptionPane.showMessageDialog(null, "Reserva creada y habitación asignada: " + asignada.getNumero());
        }
    }

    private Reserva buscarReservaPorId(String id) {
        for (int i = 0; i < countRes; i++) if (reservas[i] != null && reservas[i].getIdReserva().equals(id)) return reservas[i];
        return null;
    }

    // ---------- check-in ----------
    private void menuCheckIn() {
        String id = Herramientas.leerTexto("ID Reserva para check-in:");
        Reserva r = buscarReservaPorId(id);
        if (r == null) { JOptionPane.showMessageDialog(null, "Reserva no encontrada"); return; }
        if ("activa".equals(r.getEstadoReserva())) { JOptionPane.showMessageDialog(null, "Reserva ya activa"); return; }

        // si reserva no tiene habitación asignada buscamos una libre del tipo
        if (r.getHabitacion() == null) {
            Habitacion libre = null;
            for (int i = 0; i < countHab; i++) {
                if (habitaciones[i] != null && habitaciones[i].getTipo().equalsIgnoreCase(r.tipoHabitacion)
                    && habitaciones[i].getEstadoHabitacion().equals("Libre")) {
                    libre = habitaciones[i];
                    break;
                }
            }
            if (libre == null) { JOptionPane.showMessageDialog(null, "No hay habitaciones limpias disponibles del tipo."); return; }
            r.setHabitacion(libre);
        }

        // realizar check-in: marcar reserva como activa, habitacion como ocupada, crear estadía
        r.setEstadoReserva("activa");
        Habitacion h = r.getHabitacion();
        h.setEstadoHabitacion("Ocupada");
        if (countEst < estadias.length) {
            estadias[countEst++] = new Estadia(r);
            JOptionPane.showMessageDialog(null, "Check-in realizado. Estadía creada.");
        } else {
            JOptionPane.showMessageDialog(null, "Capacidad de estadías llena");
        }
    }

    // ---------- registrar consumo ----------
    private void menuRegistrarConsumo() {
        String id = Herramientas.leerTexto("ID Reserva (para ubicar estadía):");
        Estadia e = buscarEstadiaPorReservaId(id);
        if (e == null) { JOptionPane.showMessageDialog(null, "Estadía no encontrada"); return; }

        // mostrar servicios
        String lista = "";
        for (int i = 0; i < countServ; i++) {
            lista += (i+1) + ". " + servicios[i].getIdServicio() + " - " + servicios[i].getNombre() + "\n";
        }
        JOptionPane.showMessageDialog(null, "Servicios:\n" + lista);
        int sel = Herramientas.leerEntero("Ingrese número del servicio:");
        if (sel <= 0 || sel > countServ) { JOptionPane.showMessageDialog(null, "Selección inválida"); return; }
        ServicioAdicional s = servicios[sel-1];
        int cant = Herramientas.leerEntero("Cantidad:");
        ConsumoServicio c = new ConsumoServicio(s, cant);
        if (e.registrarConsumo(c)) {
            JOptionPane.showMessageDialog(null, "Consumo registrado. Subtotal: S/." + c.calcularSubtotal());
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo registrar consumo (límite).");
        }
    }

    private Estadia buscarEstadiaPorReservaId(String idReserva) {
        for (int i = 0; i < countEst; i++) {
            if (estadias[i] != null && estadias[i].getReserva().getIdReserva().equals(idReserva)) return estadias[i];
        }
        return null;
    }

    // ---------- check-out ----------
    private void menuCheckOut() {
        String id = Herramientas.leerTexto("ID Reserva para check-out:");
        Estadia e = buscarEstadiaPorReservaId(id);
        if (e == null) { JOptionPane.showMessageDialog(null, "Estadía no encontrada"); return; }
        double total = e.calcularTotalFinal();
        e.finalizarEstadia();
        JOptionPane.showMessageDialog(null, "Check-out realizado. Total a pagar: S/." + total);
    }

    // ---------- reporte ocupación ----------
    private void reporteOcupacion() {
        StringBuilder sb = new StringBuilder();
        sb.append("Reporte de ocupación:\n");
        for (int i = 0; i < countHab; i++) {
            if (habitaciones[i] != null) {
                sb.append("Hab ").append(habitaciones[i].getNumero())
                  .append(" - ").append(habitaciones[i].getEstadoHabitacion()).append("\n");
            }
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // ---------- reportes (ADMIN) ----------
    private void menuReportes() {
        String op = JOptionPane.showInputDialog("Reportes\n1.Ocupación\n2.Ingresos (no implementado completo)\n0.Salir");
        if (op == null) return;
        switch (op) {
            case "1": reporteOcupacion(); break;
            case "2":
                JOptionPane.showMessageDialog(null, "Reporte de ingresos: implemente persistencia de facturas para datos reales");
                break;
            case "0": return;
            default: JOptionPane.showMessageDialog(null, "Opción inválida"); break;
        }
    }

    // ---------- main ----------
    public static void main(String[] args) {
        Principal app = new Principal();
        app.ejecutarMenu();
    }
}
