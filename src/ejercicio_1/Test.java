// Este ejercicio tiene una relacion de composicion, de tipo asociacion es decir, en este caso no tiene sentido 
// que exista un jugador sin formar parte de un equipo, por lo que se crea el jugador al añadirlo al equipo
package ejercicio_1;

public class Test {

	public static void main(String[] args) {
		// Creo mi equipo
		Equipo a = new Equipo("StringBuilders");
		// Añado 4 jugadores
		a.agregarJugadores("Leo", "Pro");
		a.agregarJugadores("Matias", "Novato");
		a.agregarJugadores("Martin", "Intermedio");
		a.agregarJugadores("Felix", "Novato");
		// Imprimo mi equipo
		System.out.println(a);
	}

}
