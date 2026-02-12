package ejercicio_1;

public class Jugador {
	private final String nickname;
	private final String rango;

	public Jugador(String nickname, String rango) {
		this.nickname = nickname;
		this.rango = rango;
	}

	@Override
	public String toString() {
		return "\n\tJugador: " + nickname + ", Rango: " + rango;
	}
}