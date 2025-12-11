
public class EjemploCadenas {

	public static void main(String[] args) {
		String cad1 = "CICLO DAM";
		String cad2 = "ciclo dam";
		
		System.out.printf("La cadena csa1 es: %s y cad2 es: %s", cad1, cad2);
		
		System.out.printf("\nLongitud de cad1: %d", cad1.length());
		
		System.out.printf("\nConcatenación: %s", cad1.concat(cad2));
		
		System.out.printf("\ncad1.equls(cad2) es %b", cad1.equals(cad2));
		System.out.printf("\ncad1.equlsIgnoreCase(cad2) es %b", cad1.equalsIgnoreCase(cad2));
		System.out.printf("\ncad1.compareTo(cad2) es %d", cad1.compareTo(cad2));
		
		System.out.printf("\ncad1.substring(0,5) es %s", cad1.substring(0,5));
		
		System.out.printf("\ncad1.toLowerCase() es %s", cad1.toLowerCase());
		
		System.out.println();

	}

}
