/*Añadir otro método que nos devuelva la media aritmética de un número indefinido de valores reales
 *mostrando también la suma total y el número de valores.
*/

public class Suma {
	public static double sumTotal(int...numeros) {
		int suma = 0;
		for(int i: numeros)
			suma += i;

		System.out.println("Número de elemtos: " +numeros.length);
		System.out.println("Suma total: " +suma);
		return (double)  suma / numeros.length;

	}
	
	
	public static double mediaAritmetica(int...num) {
		int sumaTot = 0;
		for(double valor: num)
			sumaTot += valor;
		
		System.out.println("Número de elemtos: " +num.length);
		System.out.println("Suma total: " +sumaTot);
		return (double)  sumaTot / num.length;
	}

	
	public static void main(String[] args) {
		double valor_media1, valor_media2, valor_media3, valor_media4;

		valor_media1 = sumTotal(2,5,7);
		System.out.printf("La suma de 2 + 5 + 7 = %.2",valor_media1);

		valor_media2 = sumTotal(1,2,3,4,5,6);
		System.out.printf("\nLa suma de 1 + 2 + 3 + 4 + 5 + 6 = %.2f",valor_media2);

		valor_media3 =  sumTotal(-4,18,31,23,29);
		System.out.printf("La media es: %.2f", valor_media3);
		
		valor_media4 = mediaAritmetica(-10, 5, 3.4, 7.75);
		System.out.printf("La media es: %.2f", valor_media4);

		
		
		
		

	}


	private static double mediaAritmetica(int i, int j, double d, double e) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
}