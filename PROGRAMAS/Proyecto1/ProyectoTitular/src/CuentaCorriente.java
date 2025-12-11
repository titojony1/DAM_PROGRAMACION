enum Tipo{APLAZO, FONDO, MANCOMUNADA}

public class CuentaCorriente {

	private Titular titular;
	private String cuenta;
	private double saldo;
	private Tipo tipo;
	
	
	public CuentaCorriente(Titular titular, String cuenta, double saldo) {
		super();
		this.titular = titular;
		this.cuenta = cuenta;
		this.saldo = saldo;
	}


	public CuentaCorriente(Titular titular, String cuenta, Tipo tipo) {
		super();
		this.titular = titular;
		this.cuenta = cuenta;
		this.tipo = tipo;
		saldo = 0;
	}


	public String getCuenta() {
		return cuenta;
	}


	public double getSaldo() {
		return saldo;
	}
	
	
	public void Ingresar(double cantidad) {
		saldo += cantidad; 
	}
	
	
	public void Reintegro(double cantidad) {
		saldo -= cantidad;
	}


	
	public String toString() {
		return "CuentaCorriente [titular=" + titular + ", cuenta=" + cuenta + ", saldo=" + saldo + ", tipo=" + tipo+ "]";
	}
	
	
	
	
	


	
	
	
	
}
