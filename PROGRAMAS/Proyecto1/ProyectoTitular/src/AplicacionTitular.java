
public class AplicacionTitular {
	
	
	public static double saldo(double...num) {
		double sumaTot = 0.0;
		for(double valor: num)
			sumaTot += valor;
		
		System.out.println("Número de cuentas: " +num.length);
		System.out.println("Suma total: " +sumaTot);
		return sumaTot / num.length;
	}
	
	
	public static double media(CuentaCorriente...num) {
		double sumaTot = 0.0;
		for(CuentaCorriente valor: num)
			sumaTot += valor.getSaldo();
		
		System.out.println("Número de cuentas: " +num.length);
		System.out.println("Suma total: " +sumaTot);
		return sumaTot / num.length;
	}


	

	public static void main(String[] args) {

		Titular titular1;
		titular1 = new Titular("Xana", "López", 19);
		double saldoMedio, mediaSaldo;

		
		CuentaCorriente ctaTitular1;
		ctaTitular1 = new CuentaCorriente(titular1, "123", Tipo.FONDO);
		
		ctaTitular1.Ingresar(500);
		
		ctaTitular1.Reintegro(100);
		
		System.out.println(ctaTitular1.toString());
		
		
		CuentaCorriente ctaTitular2;
		ctaTitular2 = new CuentaCorriente(titular1, "420", Tipo.APLAZO);
		
		ctaTitular1.Ingresar(1000);
		
		ctaTitular1.Reintegro(200);
		
		System.out.println(ctaTitular1.toString());
		
		saldoMedio = saldo(ctaTitular1.getSaldo(), ctaTitular2.getSaldo());
		System.out.printf("\nSaldo medio: %.3f", saldoMedio);
		
		mediaSaldo = media(ctaTitular1, ctaTitular2);
		System.out.printf("\nSaldo medio: %.3f", mediaSaldo);
		
	}

}
