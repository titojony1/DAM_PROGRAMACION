import java.util.Scanner;
public class PruebaVehiculo {

	public static void main(String[] args) {
		
		Scanner t = new Scanner(System.in);
		
		Vehiculo cocheJuan;
		cocheJuan = new Vehiculo ("1111AAA", "azul", 5);
		System.out.println(cocheJuan.toString());
		cocheJuan.setCilindrada(5);
		cocheJuan.setPotencia(100);
		System.out.println(cocheJuan.toString());
		
		
		Vehiculo cocheMarta;
		cocheMarta = new Vehiculo ("2222BBB", "blanco", 3);
		System.out.println(cocheMarta.toString());
		cocheMarta.setCilindrada(8);
		cocheMarta.setPotencia(110);
		System.out.println(cocheMarta.toString());

		
		

	}

}
