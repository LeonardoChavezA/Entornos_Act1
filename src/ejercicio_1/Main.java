package ejercicio_1;

public class Main {
    public static void main(String[] args) {
        // Una sola línea que dispara toda la aplicación
        AppController.init();
    }
}

// Clase controladora para separar la lógica del punto de entrada
class AppController {
    public static void init() {
        // 1. Creamos la lógica
        IEquipoService miEquipo = new Equipo("StringBuilders");
        
        // 2. Añadimos datos iniciales
        miEquipo.agregarJugador(new Jugador("Leo", "Pro"));
        miEquipo.agregarJugador(new Jugador("Matias", "Novato"));
        miEquipo.agregarJugador(new Jugador("Martin", "Intermedio"));
        miEquipo.agregarJugador(new Jugador("Felix", "Novato"));

        // 3. Iniciamos la interfaz gráfica
        javax.swing.SwingUtilities.invokeLater(() -> {
            VentanaEquipo gui = new VentanaEquipo("Sistema de Gestión DAM");
            gui.cargarDatos(miEquipo);
        });
    }
}