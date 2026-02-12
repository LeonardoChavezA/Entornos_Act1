package ejercicio_1;

import java.util.List;

public interface IEquipoService {
	void agregarJugador(Jugador jugador);

	List<Jugador> obtenerJugadores();

	String obtenerNombreEquipo();
}