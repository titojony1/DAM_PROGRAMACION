/*Teclea una serie de números enteros, indicando pra cada unos de ellos si es par o impar.
 * Después de teclear cada número se preguntará si se desea finalizar, si la respuesta es no,
 * se pedirá otro número y si la respuesta es si, se mostrará cuantos números pares e impares se teclearon.
 */


import java.util.Scanner;
public class ParImpar {

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);
		
		int numero, par = 0, impar = 0;
		String resp;
		
		do {
			
			System.out.println("Dame un número entero: ");
			numero = t.nextInt();
			
			if (numero % 2 == 0) {
				par++;
			}
			else {
				impar++;
			}
			
			System.out.println("¿Desea finalizar?");
			resp = t.next();
			
		} while (resp.equalsIgnoreCase("no"));
		
		System.out.printf("\nSe teclearon %d pares", par);
		System.out.printf("\nSe teclearon %d impares", impar);
		
		t.close();

	}

}
