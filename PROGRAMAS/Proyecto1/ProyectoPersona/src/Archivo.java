import java.util.Scanner;
public class Archivo {

	public static void main(String[] args) {
		
		Scanner t = new Scanner(System.in);
		
		Persona per1;
		per1 = new Persona("Xana", "López Menéndez");
		
		System.out.println("Dime el año de nacimiento");
		per1.setAñonac(t.nextInt());
		
		per1.imprime();
		
	
		Persona per2;
		per2 = new Persona("Luna", "López Ménendez");
		
		System.out.println("Dime el año de nacimiento");
		per2.setAñonac(t.nextInt());
		
		per2.imprime();

	}

}
