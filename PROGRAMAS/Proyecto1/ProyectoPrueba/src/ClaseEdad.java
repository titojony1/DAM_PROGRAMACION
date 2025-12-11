/*Programa que nos pide introducir por teclado la eadd de 10 personas, 
 *mostrando por cada una de ellas si es mayor o menor de edad, además,
 *calculará y mostrará cuantos mayores de edad y cuantos menores de edad se teclearon,
 *también calculara  y mostrará la media de edad total.
 */


import java.util.Scanner;
public class ClaseEdad {

	public static void main(String[] args) {
		Scanner t = new Scanner(System.in);

		int mayor = 0;
		int menor = 0;
		int edad; 
		double media = 0;
		int suma = 0; 

		for(int i = 0; i < 10; i++) {

			System.out.println("Dime una edad: ");
			edad = t.nextInt();
			suma += edad; 

			if(edad >= 18) {
				mayor += 1;
				System.out.println("Es mayor de edad");
			}
			else {
				menor += 1;
				System.out.println("Es menor de edad");
			}

		}
		
		media = suma/100;
		
		System.out.printf("\nHay %d mayores de edad", mayor);
		System.out.printf("\nHay %d menores de edad", menor);
		System.out.printf("La edad media es: %.2f", media);
		
		t.close();

	}

}
