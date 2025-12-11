/*Introducir por teclado la nota entera de 10 alumnos y mostrar la nota alfabética,
 * además, mostrará cuántos susupensos, suficientes, bienes, notables, sobresalientes y
 * errores. (Nota correcta del 1 al 10)
 */


import java.util.Scanner;
public class NotaAlfabetica {

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);

		int nota;
		int suspensos = 0;
		int suficientes = 0;
		int bienes = 0;
		int notables = 0; 
		int sobresalientes = 0; 
		int errores = 0;

		for(int i = 0; i < 10; i++) {
			System.out.println("Dame una nota: ");
			nota = t.nextInt();

			switch (nota){

			case 1,2,3,4:
				suspensos++;
				System.out.println("Suspenso");
			break;

			case 5:
				suficientes++;
				System.out.println("Suficiente");
				break;

			case 6:
				bienes++;
				System.out.println("Bien");
				break;

			case 7,8:
				notables++;
			System.out.println("Notable");
			break;

			case 9,10:
				sobresalientes++;
			System.out.println("sobresaliente");
			break;

			default:
				errores++;
				System.out.println("Error");
				break;

			}
		}

		System.out.printf("Hay %d suspensos", suspensos);
		System.out.printf("\nHay %d suficientes", suficientes);
		System.out.printf("\nHay %d bienes", bienes);
		System.out.printf("\nHay %d notables", notables);
		System.out.printf("\nHay %d sobresalientes", sobresalientes);
		System.out.printf("\nHay %d errores", errores);
		
		t.close();
	}

}
