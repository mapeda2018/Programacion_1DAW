package Tareas_Ud2y3.Tareas_En_Clase;
import java.util.Scanner;

public class Robot {
	//Elimina huecos delante y detrás de la etiqueta
	public static String NormalizaIdentificador(String identificador) {
		return identificador.toLowerCase().trim();
	}
	
	//Comprueba si el formato de la etiqueta es válido
	public static Boolean ValidaIdentificador(String identificador) {
		if (NormalizaIdentificador(identificador).matches("^[a-z]{2}\\d{2}[a-z]$")) {
			return true;
		}	else {
				return false;
			}
	}
	
	//
	public static Integer CalculaPuntuacion(String identificador) {
		//Variables
		Integer numero1;
		Integer numero2;
		
		//Código
		numero1 = Integer.parseInt(identificador.substring(2,3));
		numero2 = Integer.parseInt(identificador.substring(3,4));
		return (numero1 * 2) + (numero2 * 3);
	}
	
	/*public static String GeneraEtiqueta(StringBuilder identificador) {
		
	}
	
	/*public static void CompruebaClasificacion(String identificador) {
		
	}*/
	
	//Programa principal
	public static void main(String[] args) {
		//Variables
		String identificador = "";
		
		//Código
		Scanner sc = new Scanner(System.in);
		
		
		while (!identificador.equals("SALIR")) {
			System.out.println("\nIntroduce el identificador del robot ('SALIR' para terminar):");
			identificador = sc.nextLine();
			if (ValidaIdentificador(identificador)) {
				System.out.println("Etiqueta: " + CalculaPuntuacion(identificador));
			}	else {
					System.out.println("El robot no está clasificado.");
				}
		}
		sc.close();
	}
}