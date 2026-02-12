package ejercicio_1;

public class Jugador {
	private String nickname;
	private String rango;

	public Jugador(String nickname, String rango) {
		this.nickname = nickname;
		this.rango = rango;
	}

	@Override
	public String toString() {
		return "Jugador: " + nickname + ", Rango: " + rango;
	}
}