package ejercicio_1;

import java.util.ArrayList;
import java.util.List;

public class Equipo implements IEquipoService {
	private String name;
	private List<Jugador> lista_Jugadores;

	public Equipo(String name) {
		this.name = name;
		this.lista_Jugadores = new ArrayList<>();
	}

	@Override
	public void agregarJugador(Jugador jugador) {
		lista_Jugadores.add(jugador);
	}

	@Override
	public List<Jugador> obtenerJugadores() {
		return lista_Jugadores;
	}

	@Override
	public String obtenerNombreEquipo() {
		return this.name;
	}
}