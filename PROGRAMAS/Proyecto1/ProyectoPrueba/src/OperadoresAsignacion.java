
public class OperadoresAsignacion {

	public static void main(String[] args) {
		int x;
		int y;
		x = 5;
		y = 3;
		
		System.out.printf("El valor de x es %d y el valor de y es %d\n", x, y);
		x += y;
		System.out.println("Suma combinada: x += y " + "........... x vale " + x);
		x = 5;
		x -= y;
		System.out.println("Resta combinada: x -= y " + ".......... x vale " + x);
		x = 5;
		x *= y;
		System.out.println("Producto combinado: x *= y " + "........... x vale " + x);
		x = 5;
		x /= y;
		System.out.println("División combinada: x /= y " + "........... x vale " + x);
		x = 5;
		x %= y;
		System.out.println("Resto combinada: x %= y " + "........... x vale " + x);
		
	}

}
