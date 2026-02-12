// Este ejercicio tiene una relacion de composicion, de tipo asociacion es decir, en este caso no tiene sentido 
// que exista un jugador sin formar parte de un equipo, por lo que se crea el jugador al añadirlo al equipo
package ejercicio_1;

public class Test {

	public static void init() {
		// Inyección de dependencias manual
        IEquipoService miEquipo = new Equipo("StringBuilders");

        // Los jugadores se crean fuera (Single Responsibility) y se añaden
        miEquipo.agregarJugador(new Jugador("Leo", "Pro"));
        miEquipo.agregarJugador(new Jugador("Matias", "Novato"));
        miEquipo.agregarJugador(new Jugador("Martin", "Intermedio"));
        miEquipo.agregarJugador(new Jugador("Felix", "Novato"));

        // La salida por consola también podría estar en una clase Printer (SRP)
        System.out.println(miEquipo);
	}

}
