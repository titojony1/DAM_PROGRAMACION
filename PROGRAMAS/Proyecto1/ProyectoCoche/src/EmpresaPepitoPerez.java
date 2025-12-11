import java.util.Scanner;

public class EmpresaPepitoPerez {

	public static void main(String[] args) {
		
		Scanner t = new Scanner(System.in);
		
		Coche cocheEmpresaVentas;
		cocheEmpresaVentas = new Coche("Seat", "Panda", "Rojo", "5555KKK");
		System.out.println("Dime el año del coche de ventas");
		cocheEmpresaVentas.setAño(t.nextInt());
		
		Coche cocheEmpresaDireccion;
		cocheEmpresaDireccion = new Coche("0000BBB");
		System.out.println("Dime el año del coche del jefe");
		cocheEmpresaDireccion.setAño(t.nextInt());
		
		cocheEmpresaVentas.imprimeCoche();
		
		System.out.println("\nMatricula del coche de ventas" +cocheEmpresaVentas.getMatricula());
		System.out.println("El año del coche de ventas es:" +cocheEmpresaVentas.getAño());
		
		System.out.println("\nMatricula del coche del jefe" +cocheEmpresaDireccion.getMatricula());
		System.out.println("El año del coche del jefe es:" +cocheEmpresaDireccion.getAño());
		
		t.close();
	}

}
