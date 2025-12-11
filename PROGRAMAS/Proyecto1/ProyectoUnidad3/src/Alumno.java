
public class Alumno {
	private String nombre;
	private String apellidos;
	private double nota;
	
	
	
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
	
	public double getNota() {
		return nota;
	}
	
	public void setNota(double nota) {
		this.nota = nota;
	}
	
	
	
	public String toString() {
		return "Alumno [nombre=" + nombre + ", apellidos=" + apellidos + ", nota=" + nota + "]";
	}
	
	

}
