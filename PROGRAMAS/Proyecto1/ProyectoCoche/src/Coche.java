
public class Coche {

	private String marca;
	private String modelo;
	private String color;
	private boolean pintura;
	private String matricula;
	private int año;


	public Coche(String matricula) {
		super();
		this.matricula = matricula;
	}



	public Coche(String marca, String modelo, String color, String matricula) {
		super();
		this.marca = marca;
		this.modelo = modelo;
		this.color = color;
		this.matricula = matricula;
	}



	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public boolean isPintura() {
		return pintura;
	}

	public void setPintura(boolean pintura) {
		this.pintura = pintura;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public int getAño() {
		return año;
	}

	public void setAño(int año) {
		this.año = año;
	}


	public void imprimeCoche() {
		System.out.printf("Tiene un coche de marca: %s modelo: %s de color: %s", getMarca(), getModelo(), getColor()); 
	}

}
