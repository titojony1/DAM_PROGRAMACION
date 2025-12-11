import java.util.Scanner;
public class AlumnoEjecutable {

	public static void main(String[] args) {
		
		Scanner t = new Scanner(System.in);
		
		Alumno al1;
		Alumno al2;
		
		al1 = new Alumno();
		
		System.out.println(al1.toString());
		
		al1.setNombre("Xana");
		al1.setApellidos("López Menéndez");
		System.out.println("Dime la nota");
		al1.setNota(t.nextDouble());
		
		System.out.println("Datos al1: " +al1.toString());
		
		al2 = new Alumno();
		
		al2.setNombre("Luna");
		al2.setApellidos("López Menéndez");
		System.out.println("Dame la nota");
		al2.setNota(t.nextDouble());
		
		System.out.println("Datos al2: " +al2.toString());
	}

}
