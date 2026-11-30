package Tareas_Ud2y3.Practica_Solo.Estilo_Examen;
import java.util.Scanner;
@SuppressWarnings("serial")

//Excepcion en caso de que el robot clasifique
class ClasificadoException extends Exception{
	public ClasificadoException (String mensaje) {
		super (mensaje);	
	}
}
public class SimulacroExamen {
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
	
	//Calcula la puntuación tomando los dos números del centro
	public static Integer CalculaPuntuacion(String identificador) {
		//Variables
		Integer numero1;
		Integer numero2;
		
		//Código
		numero1 = Integer.parseInt(identificador.substring(2,3));
		numero2 = Integer.parseInt(identificador.substring(3,4));
		return (numero1 * 2) + (numero2 * 3);
	}
	
	//Forma el nuevo identificador
	public static String GeneraEtiqueta(StringBuilder identificador) {
		//Variables
		String primerasLetras;
		String ultimaLetra;
		
		//Código
		primerasLetras = identificador.substring(0,2);
		ultimaLetra = identificador.substring(4,5);
		return primerasLetras + "-" + CalculaPuntuacion(identificador.toString()) + ultimaLetra;
	}
	
	public static void CompruebaClasificacion(String identificador) throws ClasificadoException {
		//Variables
		Integer puntuacion;
		
		//Código
		puntuacion = CalculaPuntuacion(identificador);
		if (puntuacion >= 12) {
			throw new ClasificadoException("¡El robot ha clasificado!");
		}	else {
				System.out.println("El robot no ha clasificado.");
		}
	}
	
	//Programa principal
	public static void main(String[] args) {
		//Variables
		String identificador = "";
		
		//Código
		Scanner sc = new Scanner(System.in);
		
		
		while (!identificador.equals("SALIR")) {
			System.out.println("\nIntroduce el identificador del robot ('SALIR' para terminar):");
			identificador = sc.nextLine();
			if (!identificador.equals("SALIR")) {
				if (ValidaIdentificador(identificador)) {
					identificador = NormalizaIdentificador(identificador);
					System.out.println("Etiqueta: " + CalculaPuntuacion(identificador));
					System.out.println("Identificador: " + GeneraEtiqueta(new StringBuilder(identificador)));
					try {
						CompruebaClasificacion(identificador);
					}	catch (ClasificadoException e) {
							System.out.println(e.getMessage());
						}
				}	else {
						System.out.println("El robot no está clasificado.");
					}
			}
		}
		sc.close();
	}
}