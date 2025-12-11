import java.util.Scanner;
public class EjemploRelaciones {

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);
		
		int x, y;
		String cadena;
		boolean resultado;
		
		System.out.println("Introducir primer número: ");
		x = t.nextInt();
		 
		System.out.println("Introducir segundo número: ");
		y = t.nextInt();
		
		cadena = (x == y)? "iguales" : "distintos";
		
		System.out.printf("Los números %d y %d son %s\n", x, y, cadena);
		resultado = (x != y);
		System.out.println("x != y // es " + resultado);
		resultado = (x < y);
		System.out.println("x < y // es " + resultado);
		resultado = (x > y);
		System.out.println("x > y // es " + resultado);
		resultado = (x <= y);
		System.out.println("x <= y // es " + resultado);
		resultado = (x >= y);
		System.out.println("x >= y // es " + resultado);
		

	}

}
