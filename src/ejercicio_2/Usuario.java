package ejercicio_2;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
	private String nombre;
	private String apellidos;
	private String fechaNacimiento;
	private String nickName;
	private List<Mensaje> mensajes;

	public Usuario(String nombre, String apellidos, String fechaNacimiento, String nickName) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.fechaNacimiento = fechaNacimiento;
		this.nickName = nickName;
		this.mensajes = new ArrayList<>();
	}
	
	// Metodo para publicar un mensaje
	public void publicarMensaje(Mensaje msj) {
		msj.PonerAutor(nickName);
		mensajes.add(msj);
	}
	
	// Metodo para eliminar un mensaje
	public void eliminarMensaje(Mensaje msj) {
		msj.QuitarAutor(nickName);
		mensajes.remove(msj);
	}
	
	// Metodo para mostrarUsuario, imprime el usuario y su lista de mensajes, este metodo reemplaza al ToString
	public String mostrarUsuario() {
		return "Nombre Completo: " + nombre + " " + apellidos + "\nFecha de Nacimiento: "+ fechaNacimiento+"\nUsuario: " + nickName + "\nHa publicado los siguientes mensajes:" + "\n" + mensajes;
	}

}
