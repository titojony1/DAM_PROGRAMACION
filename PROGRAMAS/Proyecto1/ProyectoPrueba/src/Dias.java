/* Introducir por teclado 15 números enteros del 1 al 7, de tal manera que si tecleamos un 
 * 1, nos muestre lunes, si tecleamos 2, nos muestre martes y así sucesivamente....
 * Si el valor tecleado no pertenece a ese intervalo, se mostrará un mensaje de error.
 * Calcular y mostrar cuántos unos, cuántos doses, etc...y cuántos datos erroneos se teclearon.
 */

import java.util.Scanner;

public class Dias {

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);

		int num, uno = 0, dos = 0, tres = 0, cuatro = 0, cinco = 0, seis = 0, siete = 0, error = 0;

		for (int i = 0; i < 15; i++) {

			System.out.println("Dame un número entre el 1 y el 7: ");
			num = t.nextInt();

			switch (num) {
			case 1:
				System.out.println("Lunes");
				uno++;
				break;

			case 2:
				System.out.println("Martes");
				dos++;
				break;

			case 3:
				System.out.println("Miércoles");
				tres++;
				break;

			case 4:
				System.out.println("Jueves");
				cuatro++;
				break;

			case 5:
				System.out.println("Viernes");
				cinco++;
				break;

			case 6:
				System.out.println("Sábado");
				seis++;
				break;

			case 7:
				System.out.println("Domingo");
				siete++;
				break;

			default:
				System.out.println("Error");
				error++;

			}

		}

		System.out.printf("Hay %d Lunes", uno);
		System.out.printf("\nHay %d Martes", dos);
		System.out.printf("\nHay %d Miércoles", tres);
		System.out.printf("\nHay %d Jueves", cuatro);
		System.out.printf("\nHay %d Viernes", cinco);
		System.out.printf("\nHay %d Sábados", seis);
		System.out.printf("\nHay %d Domiingos", siete);
		System.out.printf("\nHay %d Errores", error);
		
		t.close();
		

	}

}
