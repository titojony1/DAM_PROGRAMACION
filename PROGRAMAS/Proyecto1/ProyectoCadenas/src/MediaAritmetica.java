
public class MediaAritmetica {
	public static double mediaAritmetica(double...numeros){
		double suma = 0.0;
		
		for(double num: numeros){
			suma += num;
		}
		
		System.out.println("El número de elementos a calcular la media es: "+numeros.length);
		return suma/numeros.length;
	}

	public static void main(String[] args) {
		double media;
		
		media = mediaAritmetica(-10, 5, 3.4, 7.75);
		System.out.println("La media de -10, 5, 3.4, 7.75 es: "+media);
	}

}

