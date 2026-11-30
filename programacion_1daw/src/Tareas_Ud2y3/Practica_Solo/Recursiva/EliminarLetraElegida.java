package Tareas_Ud2y3.Practica_Solo.Recursiva;
import java.util.Scanner;

public class EliminarLetraElegida {
	public static String EliminarLetra(String texto, char letraElegida) {
		if (texto.isEmpty()) {
			return "";
		}	else if (texto.charAt(0) == letraElegida) {
				return "" + EliminarLetra(texto.substring(1), letraElegida);
			}	else {
					return texto.charAt(0) + EliminarLetra(texto.substring(1), letraElegida);
				}
	}
	public static void main(String[] args) {
		//Variables
		String texto;
		char letraElegida;
		String resultado;
		
		//Código
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce la palabra o frase que quiera:");
		texto = sc.nextLine().toLowerCase();
		System.out.println("Elige la letra que quiera eliminar:");
		letraElegida = sc.next().toLowerCase().charAt(0);
		resultado = EliminarLetra(texto, letraElegida);
		System.out.println("El resultado tras eliminar la letra '" + letraElegida + "' de '" + texto + "' es:");
		System.out.println(resultado);
		sc.close();
	}
}