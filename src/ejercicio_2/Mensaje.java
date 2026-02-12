package ejercicio_2;

import java.util.ArrayList;
import java.util.List;

public class Mensaje {
	private String texto;
	private String fechaPublicacion;
	private String autor;
	private List<String> etiquetas;
	private String imagen;

	public Mensaje(String texto, String fechaPublicacion) {
		this.texto = texto;
		this.fechaPublicacion = fechaPublicacion;
		this.autor = "";
		this.etiquetas = new ArrayList<>();
		this.imagen = "";
	}

	// Este metodo lo utilizo para ponerle un autor al mensaje
	public void PonerAutor(String name) {
		this.autor = name;
	}

	// Este metodo lo utilizo para quitarle el autor al mensaje
	public void QuitarAutor(String name) {
		this.autor = "";
	}

	// Este metodo para agregar etiquetas
	public void AgregarEtiqueta(String HashTag) {
		HashTag = "#" + HashTag;
		etiquetas.add(HashTag);
	}

	// Este metodo para eliminar etiquetas
	public void EliminarEtiqueta(String HashTag) {
		HashTag = "#" + HashTag;
		etiquetas.remove(HashTag);
	}

	// Este metodo lo utilizo para agregar una url
	public void agregarUrl(String url) {
		imagen = url;
	}

	// El metodo para mostrar un mensaje
	public String MostrarMensaje() {
		return texto + "\nAutor: " + autor + "Fecha de Publicacion:" + fechaPublicacion + "\n" + etiquetas + "\n"
				+ imagen;
	}

	// Tuve que poner un ToString, porque al imprimir el mensaje con el metodo
	// "Mostrar Usuario" en la clase Usuario, me salia la direccion de memoria y no
	// el mensaje, por eso agregue un toString
	@Override
	public String toString() {
		return "Publicacion: " + texto + "\nFecha de Publicacion: " + fechaPublicacion + "\nAutor: " + autor + "\t"
				+ etiquetas + "\nUrl:" + imagen;
	}

}
