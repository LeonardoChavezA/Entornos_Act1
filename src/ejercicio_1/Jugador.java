package ejercicio_1;

// Esta clase de podria decir que sirve de manera auxiliar, se la crea para que se puedan 
// instanciar estructuras de tipo "Jugador" con los atributos de la clase, y dado el tipo 
// de relacion en la que un jugador compone a un equipo, no tiene sentido que un jugador exista sin un equipo
public class Jugador {
	private String nickname;
	private String rango;

	public Jugador(String nickname, String rango) {
		this.nickname = nickname;
		this.rango = rango;
	}

	@Override
	public String toString() {
		return "\n\tJugador: " + nickname + ", Rango: " + rango;
	}

}
