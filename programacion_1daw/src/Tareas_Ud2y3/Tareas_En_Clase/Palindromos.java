package Tareas_Ud2y3.Tareas_En_Clase;
import java.util.Scanner;
@SuppressWarnings("serial")

class TipoException extends Exception{
	public TipoException (String mensaje) {
		super(mensaje);
	}
}
public class Palindromos {
	public static boolean esPalindromo(String frase) throws TipoException {
		//Variables
		int i;
		char caracter;
		
		//Ejercicio
		for (i = 0; i < frase.length(); i++) {
			caracter = frase.charAt(i);    
			//Excepcion si hay un número en la frase
			if (Character.isDigit(caracter)) {
				throw new TipoException("Error. La frase no puede contener dígitos.");
			}
			
		}
		return true;
	}
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		//Variables
		String frase;
		String esarf;
		
		//Ejercicio
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce la frase para saber si es palíndromo o no:");
		frase = sc.nextLine();
		try {
			System.out.println(esPalindromo(frase));
		}	catch (TipoException e) {
				System.out.println(e.getMessage());
			}
		sc.close();
	}
}