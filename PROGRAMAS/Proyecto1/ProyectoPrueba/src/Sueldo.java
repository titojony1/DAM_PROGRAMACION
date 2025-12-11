/*Introducir por teclado el sueldo de varios trabajadores. Después de cada sueldo,
 * se preguntará si se desea continuar. Si la respuesta es si, tecleará el segundo sueldo y
 * si la respuesta es no, mostrará el número de sueldos introducidos, el número de sueldos
 * superiores a mil y la media de los sueldos.
 */


import java.util.Scanner;
public class Sueldo {

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);

		double sueldo, suma = 0, media;
		int contsup = 0, cont = 0;
		String res;

		do {
			System.out.println("Dame un sueldo: ");
			sueldo = t.nextDouble();
			cont++;
			suma += sueldo;
			if (sueldo > 1000) {
				contsup++;
			}
			System.out.println("¿Desea continuar?");
			res = t.next();

		} while (res.equalsIgnoreCase("si"));

		System.out.printf("El número de sueldos tecleados es: %f", cont);
		System.out.printf("El número de sueldos superirores a 1000 es: %f", contsup);

		media = suma/cont;
		System.out.printf("El sueldo medio es: %.2f", media);

		t.close();

	}

}
