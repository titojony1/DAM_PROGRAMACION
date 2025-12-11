
public class Vehiculo {

	private String matricula;
	private String color;
	private int ruedas;
	private double cilindrada;
	private double potencia;



	public Vehiculo(String matricula, String color, int ruedas) {
		super();
		this.matricula = matricula;
		this.color = color;
		this.ruedas = ruedas;
	}


	public Vehiculo(String matricula, String color, int ruedas, double cilindrada) {
		super();
		this.matricula = matricula;
		this.color = color;
		this.ruedas = ruedas;
		this.cilindrada = cilindrada;
	}


	public Vehiculo(String matricula, String color, int ruedas, double cilindrada, double potencia) {
		super();
		this.matricula = matricula;
		this.color = color;
		this.ruedas = ruedas;
		this.cilindrada = cilindrada;
		this.potencia = potencia;
	}




	public double getCilindrada() {
		return cilindrada;
	}


	public void setCilindrada(double cilindrada) {
		this.cilindrada = cilindrada;
	}


	public double getPotencia() {
		return potencia;
	}


	public void setPotencia(double potencia) {
		this.potencia = potencia;
	}


	public String getMatricula() {
		return matricula;
	}


	public String getColor() {
		return color;
	}


	public int getRuedas() {
		return ruedas;
	}




	public String toString() {
		return "Vehiculo [matricula=" + matricula + ", color=" + color + ", ruedas=" + ruedas + ", cilindrada="
				+ cilindrada + ", potencia=" + potencia + "]";
	}




}
