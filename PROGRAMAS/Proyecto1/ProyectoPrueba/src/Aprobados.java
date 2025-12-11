/*Programa que nosz pide introducir por teclado la nota entera de 15 alumnos.
 * Por cada nota debe mostrar si el alumno está aprobado o suspenso, 
 * además mostrará cuantos aprobados, cuantos suepnsos y la nota media de la clase.
 */

import java.util.Scanner;
public class Aprobados {

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);
		
		int nota;
		int aprobados = 0;
		int suspensos = 0;
		double media = 0;
		int suma = 0;
		
		for(int i = 0; i < 15; i++) {
			
			System.out.println("Dame una nota: ");
			nota = t.nextInt();
			suma += nota;
			
			if(nota < 5) {
				System.out.println("El alumno está suspenso");
				suspensos++;
			}
			else {
				System.out.println("El alumno está aprobado");
				aprobados++;
			}
		}
		
		media = suma/15;
		
		System.out.printf("Hay %d aprobados", aprobados);
		System.out.printf("\nHay %d suspensos", suspensos);
		System.out.printf("\nLa media es: %.2f", media);
		
		t.close();
		

	}

}
