package ejercicio_1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo implements IEquipoService {
	private final String name;
	private final List<Jugador> listaJugadores;

	public Equipo(String name) {
		this.name = name;
		this.listaJugadores = new ArrayList<>();
	}

	@Override
	public void agregarJugador(Jugador jugador) {
		this.listaJugadores.add(jugador);
	}

	@Override
	public List<Jugador> obtenerJugadores() {
		return Collections.unmodifiableList(listaJugadores);
	}

	@Override
	public String obtenerNombreEquipo() {
		return this.name;
	}

	@Override
	public String toString() {
		return "Equipo: " + name + ",\nLista_Jugadores=" + listaJugadores;
	}
}
