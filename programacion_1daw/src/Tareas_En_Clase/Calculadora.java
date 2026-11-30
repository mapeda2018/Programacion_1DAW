package Tareas_En_Clase;
import java.util.Scanner;


class TipoException extends Exception{
	private static final long serialVersionUID = 1L;
	public TipoException (String mensaje) {
		super(mensaje);
	}
}
class TipoExceptionresta extends Exception{
	private static final long serialVersionUID = 1L;
	public TipoExceptionresta (String mensaje) {
		super(mensaje);
	}
}
class TipoExceptiondiv extends Exception{
	private static final long serialVersionUID = 1L;
	public TipoExceptiondiv (String mensaje) {
		super(mensaje);
	}
}
public class Calculadora {	
	public static int calculo(int n1, int n2, char tipo) throws TipoException, TipoExceptiondiv, TipoExceptionresta {
		switch (tipo) {
			case '+':
				return n1 + n2;
			case '-':
				if (n2 > n1) {
					throw new TipoExceptionresta("Error. La resta no puede dar negativo (el primer número debe ser mayor al segundo).");
				}	else {
						return n1 - n2;
					}
			case '*':
				return n1 * n2;
			case '/':
				if (n2 == 0) {
					throw new TipoExceptiondiv("Error. eL divisor no puede ser 0 (el primer número debe ser mayor al segundo).");
				}	else {
					return n1 / n2;
					}
			default:
				throw new TipoException("El término introducido es inválido.");
		}
	}
	public static void main(String[] args) {
		//Variables
		int n1;
		int n2;
		char tipo;
		
		//Código
		Scanner sc = new Scanner(System.in);
		System.out.println("---CALCULADORA---");
		System.out.println("Introduce el primer número:");
		n1 = sc.nextInt();
		System.out.println("Introduce el segundo número:");
		n2 = sc.nextInt();
		System.out.println("Introduce el tipo de cuenta (+ , - , * , /):");
		tipo = sc.next().charAt(0);
		try {
			System.out.println("Resultado: " + calculo(n1, n2, tipo));
		}	catch (TipoException e) {
				System.out.println(e.getMessage());
			}
			catch (TipoExceptionresta e) {
				System.out.println(e.getMessage());
			}
			catch (TipoExceptiondiv e) {
				System.out.println(e.getMessage());
			}
		sc.close();
	}
}


