package Tareas_Ud2y3.Practica_Solo.Estilo_Examen;
import java.util.Scanner;

//Excepción en caso de que el formato no sea válido
@SuppressWarnings("serial")
class FormatoEnvioException extends Exception {
	public FormatoEnvioException (String mensaje) {
		super(mensaje);
	}
}

//Excepción en caso de que el peso sea superior al indicado
@SuppressWarnings("serial")
class SobrepesoException extends Exception {
	public SobrepesoException (String mensaje) {
		super(mensaje);
	}
}
public class EmpresaLogistica {
	
	//Calcula el peso a partir de los números dl código. Para obetener esos números se usa la posición de ambos guiones
	public static double calculaPeso(String producto) throws SobrepesoException {
		//Variables
		int posGuion1;
		int posGuion2;
		String loteTexto;
		Integer lote;
		double peso;
		Double pesoWrapper;
		
		//Código
		posGuion1 = normalizaEnvio(producto).indexOf("-");
		posGuion2 = normalizaEnvio(producto).lastIndexOf("-");
		loteTexto = normalizaEnvio(producto).substring(posGuion1 + 1, posGuion2);
		lote = Integer.valueOf(loteTexto);
		peso = Double.parseDouble(normalizaEnvio(producto).substring(posGuion2 + 1));
		pesoWrapper = Double.valueOf(peso);
		if (pesoWrapper.compareTo(20.0) > 0) {
			throw new SobrepesoException("El paquete supera el peso límite de los 20kg.");
		}	else {
				System.out.println("El paquete no supera el peso límite. Es válido.");
			}
		return (peso * 2.5) + sumaCifrasLote(lote);
	}
	//Suma uno por uno los dígitos del número de lote (los tres números que van después de "EXP-")
	public static int sumaCifrasLote(int lote) {
		if (lote < 10) {
			return lote;
		}
		return (lote % 10) + sumaCifrasLote(lote / 10);
	}
	
	//Comprueba si el formato del código es correcto, de lo contrario enviar una excepción
	public static void validaEnvio(String producto) throws FormatoEnvioException {
		if (normalizaEnvio(producto).startsWith("EXP-") && normalizaEnvio(producto).matches("^EXP-\\d{3}-\\d{2}\\.\\d{2}$")) {
			System.out.println("El formato del código introducido es válido.");
		}	else {
				throw new FormatoEnvioException("El formato del código introducido no es válido.");
			}
	}
	
	//Genera la etiqueta final
	public static String generaEtiqueta(StringBuilder sb) {
		//Variables
		int posGuion2;
		
		//Código
		posGuion2 = sb.lastIndexOf("-");
		sb.delete(posGuion2, sb.length());
		sb.setCharAt(0, 'P');
		sb.insert(3, "#OK");
		return sb.toString();
	}
	
	//Coloca todo en mayúsculas y elemina espacios sobrantes a los lados para mejor inspección
	public static String normalizaEnvio(String producto) {
		return producto.toUpperCase().trim();
	}
	
	//Código principal (main)
	public static void main(String[] args) {
		//Variables
		String producto;
		int lote;
		
		//Código
		Scanner sc = new Scanner(System.in);
		System.out.println("Escriba el código del paquete (DEBE SEGUIR EL FORMATO -> EXP-NNN-PP.PP) (Escriba 'SALIR' para acabar):");
		producto = sc.nextLine();
		while (!producto.equals("SALIR")) {
			try {
				validaEnvio(producto);
				double coste = calculaPeso(producto);
				if (!producto.equals(normalizaEnvio(producto))) {
					System.out.println("El producto escrito correctamente es: " + normalizaEnvio(producto));
				}
				lote = Integer.parseInt(normalizaEnvio(producto).substring(4, 7));
				System.out.println("Suma de las cifras: " + sumaCifrasLote(lote));
				System.out.println("El peso del producto es: " + coste);
				System.out.println("La etiqueta del producto es: " + generaEtiqueta(new StringBuilder(normalizaEnvio(producto))));
			}	catch (FormatoEnvioException e) {
					System.out.println(e.getMessage());
			}	catch (SobrepesoException e) {
					System.out.println(e.getMessage());
			}	finally {
					System.out.println("--- Registro procesado ---");
			}
			System.out.println("\nEscriba el código del paquete (DEBE SEGUIR EL FORMATO -> EXP-NNN-PP.PP) (Escriba 'SALIR' para acabar):");
			producto = sc.nextLine();
		}
		sc.close();
	}
}