package Tareas_Ud2y3.Practica_Solo.Estilo_Examen;
import java.util.Scanner;
@SuppressWarnings("serial")
//Empecé a las 4:53 aprox...

//Excepción en caso de que la nave no pueda despegar
class DespegueAutorizadoException extends Exception {
	public DespegueAutorizadoException (String mensaje) {
		super(mensaje);
	}
}

public class ControlDeNaves {
	//Comprueba si la nave puede despegar o no, en el último caso mandará una excepción
	public static void compruebaDespegue(String codigoNave) throws DespegueAutorizadoException {
		if (calculaEnergia(codigoNave) >= 30) {
			System.out.println("Despegue autorizado");
		}	else {
				throw new DespegueAutorizadoException("El despegue no se autoriza por falta de energía.");
			}
	}
	
	//Genera la matrícula eliminando los -, invirtiendo el texto y posteriormente añadiendole un "-OK" al final
	public static String generaMatricula(StringBuilder sb) {
		//Variables
		int posicion1;
		int posicion2;
		
		//Código
		posicion1 = sb.indexOf("-");
		sb.deleteCharAt(posicion1);
		posicion2 = sb.indexOf("-");
		sb.deleteCharAt(posicion2);
		sb.reverse();
		sb.append("-OK");
		return sb.toString();
	}
	
	//Calcula la energía de la nave sacando los 3 dígitos centrales más el número de vocales calculado previamente
	public static int calculaEnergia(String codigoNave) {
		//Variables
		int posicionGuion;
		String numerosCentrales;
		int numero1;
		int numero2;
		int numero3;
		
		//Código
		posicionGuion = codigoNave.indexOf("-");
		numerosCentrales = codigoNave.substring(posicionGuion + 1, posicionGuion + 4);
		numero1 = Character.getNumericValue(numerosCentrales.charAt(0));
		numero2 = Character.getNumericValue(numerosCentrales.charAt(1));
		numero3 = Character.getNumericValue(numerosCentrales.charAt(2));
		return (numero1 * 2) + (numero2 * 3) + (numero3 * 4) + (cuentaVocales(codigoNave) * 5);
	}
	
	//Cuenta la cantidad de vocales que tiene el código
	public static int cuentaVocales(String codigoNave) {
		if (codigoNave.isEmpty()) {
			return 0;
			//Si la palabra que está comprobando (la primera) contiene una de las vocales devuelve 1 y pasa a la siguiente letra
		}	else if (codigoNave.substring(0, 1).matches("[aeiou]")) {
				return 1 + cuentaVocales(codigoNave.substring(1));
				// En caso de no tener ninguna vocal pasa directamete a la siguiente letra
			}	else {
					return cuentaVocales(codigoNave.substring(1));
				}
	}
	
	//Comprueba si el código tiene el formato correcto
	public static boolean validaCodigo(String codigoNave) {
		//Si contiene el formato LL-NNN-L indicará que es verdero, por lo tanto en el main seguirá el códgio con normalidad hasta pedir la siguiente información
		if (codigoNave.matches("^[a-z]{2}-\\d{3}-[a-z]$")) {
			return true;
		}	else {
				return false;
			}
	}
	
	//Limpia el código por los lados y lo deja todo en minúsculas para mejor inspección
	public static String normalizaCodigo(String codigoNave) {
		return codigoNave.toLowerCase().trim();
	}
	
	//Código principal
	public static void main(String[] args) {
		//Variables
		String codigoNave;
		
		//Código
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce el código de la nave (DEBE SEGUIR EL SIGUIENTE FORMATO -> LL-NNN-L) (En caso de haber terminado escribir 'SALIR'):");
		codigoNave = sc.nextLine();
		//Empieza el bucle hasta que se escriba por comando "SALIR"
		while (!codigoNave.equals("SALIR")) {
			   String normalizado = normalizaCodigo(codigoNave);
	            if (validaCodigo(normalizado)) {
	                try {
	                    System.out.println("Código válido.");
	                    System.out.println("Vocales: " + cuentaVocales(normalizado));
	                    System.out.println("Energía: " + calculaEnergia(normalizado));
	                    System.out.println("Matrícula: " + generaMatricula(new StringBuilder(normalizado)));
	                    compruebaDespegue(normalizado);
	                }	catch (DespegueAutorizadoException e) {
	                    	System.out.println(e.getMessage());
	                	}
	            } 	else {
	                System.out.println("Código inválido.");
	            	}	
	            System.out.println("\nIntroduce el código de la nave (DEBE SEGUIR EL SIGUIENTE FORMATO -> LL-NNN-L):");
				codigoNave = sc.nextLine();
		}
		sc.close();
	}
}