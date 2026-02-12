// Este ejercicio tiene una relacion de agregacion, de tipo asociacion, ya que segun el enunciado un mensaje sigue existiendo 
// sin estar asociado a un usuario
package ejercicio_2;

public class Test {

	public static void main(String[] args) {
		// Inicializo mi primer usuario
		Usuario a = new Usuario("Leonardo", "Chavez Arvains", "21/02/2002", "LeoStringBuilder");
		// Inicializo mi segundo usuario
		Usuario b = new Usuario("Ana", "Patatas Carrefour", "31/07/2000", "AnaPatatas");
		// Creo mi primer mensaje
		Mensaje msj1 = new Mensaje("Hola, este es un mensaje de prueba", "12/02/2026");
		// Creo mi segundo mensaje
		Mensaje msj2 = new Mensaje("Hola Mundo, me llamo AnaPatatas", "13/02/2026");
		msj1.agregarUrl("www.google.com");
		msj2.agregarUrl("www.youtube.com");
		msj1.AgregarEtiqueta("Hola Mundo");
		msj1.AgregarEtiqueta("Aprendiendo a Programar");
		msj2.AgregarEtiqueta("Bienvenido");
		msj2.AgregarEtiqueta("España");
		a.publicarMensaje(msj1);
		b.publicarMensaje(msj2);
		// Se imprime el usuario con el mensaje publicado
		System.out.println(a.mostrarUsuario());
		// Prueba eliminando el mensaje
		a.eliminarMensaje(msj1);
		System.out.println();
		// Se imprime el usuario sin mensajes
		System.out.println(a.mostrarUsuario());
		System.out.println();
		// Se imprime el msj1, que tal y como se menciono en el enunciado sigue
		// existiendo y no depende del usuario
		System.out.println(msj1.MostrarMensaje());
		System.out.println();
		// Imprimo el usuario b, con su mensaje
		System.out.println(b.mostrarUsuario());
	}

}
