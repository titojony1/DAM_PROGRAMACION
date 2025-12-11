
public class Persona {
	
	private String nombre;
	private String apellidos;
	private int añonac;
	
	
	public Persona(String nombre, String apellidos) {
		super();
		this.nombre = nombre;
		this.apellidos = apellidos;
	}

	

	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellidos() {
		return apellidos;
	}


	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}


	public int getAñonac() {
		return añonac;
	}


	public void setAñonac(int añonac) {
		this.añonac = añonac;
	}



	public void imprime() {
		System.out.println("Datos personales: " + nombre + " " + apellidos + " " + añonac + " ");
	}
	
	
	
	
	
	
	

}
