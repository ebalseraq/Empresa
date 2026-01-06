package modelo;

public class Cliente {
	private String dni;
	private String nombre;
	private String telefono;
	
	
	
	public Cliente() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Cliente(String dni, String nombre, String telefono) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.telefono = telefono;
	}



	@Override
	public String toString() {
		return "Cliente [dni=" + dni + ", nombre=" + nombre + ", telefono=" + telefono + "]";
	}
	
	
	
	

}
