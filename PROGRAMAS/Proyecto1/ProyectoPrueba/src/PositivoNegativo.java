/*Programa que pide introducir por teclado  números enteros hasta que teclemos un 0, 
 * indicando para cada uno de ellos si es negativo o positivo, además mostrará 
 * positivos y cuantos negativos se teclearon
 */

import java.util.Scanner;
public class PositivoNegativo {

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);

		int positivos = 0;
		int negativos = 0;
		int numero;

		System.out.println("Dame un número: ");
		numero = t.nextInt();

		while(numero != 0) {

			if (numero < 0) {
				System.out.println("El número es negativo");
				negativos =+ 1;
			}
			else {
				System.out.println("El número es positivo");
				positivos =+ 1;
			}

			System.out.println("Dame otro número: ");
			numero = t.nextInt();

		}


		System.out.printf("Hay %d positivos", positivos);
		System.out.printf("\nHay %d negativos", negativos);
		t.close();

	}

}
