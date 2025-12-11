/*Introducir por teclado las edades de los alumnos de un centro educativo,
 * hasta que tecleemos una edad negativa. Calcular y mostrar el número de alumnos,
 * la media de edad de todos y el número de alumnos mayores de edad.
 */


import java.util.Scanner;
public class Edades {

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);

		int edad, cont = 0, mayor = 0, sum = 0;
		double media;

		System.out.println("Dime una edad: ");
		edad = t.nextInt();

		while ( edad >= 0) {
			cont++;
			sum += edad;

			if ( edad > 18) {
				mayor++;

			}
			
			System.out.println("Dime otra edad: ");
			edad = t.nextInt();
		}
		
		media = sum/cont;
		
		System.out.printf("Hay %d alumnos", cont);
		System.out.printf("\nHay %d alumnos mayores de edad", mayor);
		System.out.printf("\nLa media es %.2f", media);


	}
}
