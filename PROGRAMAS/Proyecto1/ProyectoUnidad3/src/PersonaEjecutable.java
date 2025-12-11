
public class PersonaEjecutable {

	public static void main(String[] args) {
		Persona per1;
		Persona per2;
		
		per1 = new Persona("Ana", 0);
		per2 = new Persona("Luis", 20);
		
		System.out.println(per1.toString());
		per1.setEdad(21);
		System.out.println("Datos de per1: " +per1.toString());
		System.out.println(per2.getNombre());
		System.out.println("Datos de per2: " +per2.toString());

	}

}
