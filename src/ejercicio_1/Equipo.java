package ejercicio_1;

import java.util.ArrayList;
import java.util.List;

public class Equipo {
	private String name;
	// Inicializamos una lista de tipo "Jugador"
	private List<Jugador> Lista_Jugadores;

	public Equipo(String name) {
		this.name = name;
		Lista_Jugadores = new ArrayList<>();
	}

	// Metodo para agregar jugadores
	public void agregarJugadores(String nickname, String rango) {
		Lista_Jugadores.add(new Jugador(nickname, rango));
	}

	@Override
	public String toString() {
		return "Equipo: " + name + ",\nLista_Jugadores=" + Lista_Jugadores;
	}

}
