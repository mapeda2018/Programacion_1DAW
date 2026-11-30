package Tareas_Ud2y3.Practica_Solo.Recursiva;
import java.util.Scanner;

public class ContarLetraElegida {
	public static int contarLetra(String texto, char letraBuscada) {
		if (texto.isEmpty()) {
			return 0;
		}	else if (texto.charAt(0) == letraBuscada) {
				return 1 + contarLetra(texto.substring(1), letraBuscada);
			}	else {
					return contarLetra(texto.substring(1), letraBuscada);
				}
	}

	public static void main(String[] args) {
		// Variables
		String frase;
		char letraBuscada;
		int total;
		
		//Código
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce una palabra o frase:");
		frase = sc.nextLine().toLowerCase();
		System.out.println("Introduce la letra que quieres contar:");
		letraBuscada = sc.nextLine().toLowerCase().charAt(0);
		total = contarLetra(frase, letraBuscada);
		System.out.println("La letra '" + letraBuscada + "' aparece " + total + " veces.");
		sc.close();
	}
}