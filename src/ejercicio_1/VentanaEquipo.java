package ejercicio_1;

import javax.swing.*;
import java.awt.*;

public class VentanaEquipo extends JFrame {
	private JTextArea areaTexto;

	public VentanaEquipo(String titulo) {
		super(titulo);
		setSize(450, 350);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout());

		areaTexto = new JTextArea();
		areaTexto.setEditable(false);
		areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 13));

		add(new JLabel(" Panel de Gestión de Equipo", SwingConstants.CENTER), BorderLayout.NORTH);
		add(new JScrollPane(areaTexto), BorderLayout.CENTER);
	}

	public void cargarDatos(IEquipoService servicio) {
		StringBuilder sb = new StringBuilder();
		sb.append("EQUIPO: ").append(servicio.obtenerNombreEquipo()).append("\n");
		sb.append("=================================\n");
		for (Jugador j : servicio.obtenerJugadores()) {
			sb.append(" • ").append(j.toString()).append("\n");
		}
		areaTexto.setText(sb.toString());
		setVisible(true);
	}
}