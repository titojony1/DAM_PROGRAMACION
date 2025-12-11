/* Definir una cadena de caracteres con tu nombre y apellidos.
 * Mostrar: 
 * Longitud de la cadena
 * Caracter que ocupa la posición 3
 * Reemplazar el carácter o por un *
 * Convierte la cadena en todo masyusculas
 * Convierte la cadena en todo minusculas
 * Subcadena desde la posicion 2 hast ael final
 * Subcadena desde la posicion 3 hasta la 10
 * Posicion que aparezca primera vez la o
 */


public class Cadenas {

	public static void main(String[] args) {
		
		String nombre = new String("Xana Lopez Menendez");
		
		System.out.printf("La cadena es: %s", nombre);
		System.out.printf("\nLa longitud de la cadena es: %s",nombre.length());
		System.out.printf("\nEl caracter es: %s",nombre.charAt(3));
		System.out.printf("\nLa cadena es: %s",nombre.replace('o', '*'));
		System.out.printf("\nLa cadena es: %s",nombre.toUpperCase());
		System.out.printf("\nLa cadena es: %s",nombre.toLowerCase());
		System.out.printf("\nLa cadena es: %s",nombre.substring(2));
		System.out.printf("\nLa cadena es: %s",nombre.substring(3, 10));
		System.out.printf("\nLa cadena es: %s",nombre.indexOf('o'));
	
	}
}
