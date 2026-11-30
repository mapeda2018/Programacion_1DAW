package Tareas_Ud2y3.Practica_Solo.Estilo_Examen;
import java.util.Scanner;
@SuppressWarnings("serial")
//Excepcion en caso de que el formato no sea correcto

class FormatoIncorrectoException extends Exception {
	public FormatoIncorrectoException (String mensaje) {
		super (mensaje);
	}
}

@SuppressWarnings("serial")
//Excepcion en caso de que el código sea inválido
class CodigoInvalidoException extends Exception {
	public CodigoInvalidoException (String mensaje) {
		super (mensaje);
	}
}

//Limpia el texto para una mejor inspección
public class GestionDeProductos {
	public static String LimpiaTexto (String producto) {
		return producto.toLowerCase().trim();
	}
	
	//Comprueba si el producto cumple las regla de formato
	public static void ValidaFormato (String producto) throws FormatoIncorrectoException {
		if (!producto.contains(" - ")) {
			throw new FormatoIncorrectoException("El formato del producto no es correcto. Debe contener ' - '.");
		}
		if (producto.matches("^[a-z]+ - [a-z]{2}\\d{2}$")) {
			System.out.println("El producto tiene un formato correcto.");
		}	else {
				throw new FormatoIncorrectoException("El formato del producto no es correcto.");
			}
	}
	
	//Comprueba cuáles son los digitos del producto y comprueba que en caso de que la suma sea 0 salte una excepción
	public static int SumaDigitosCodigo(String producto) throws CodigoInvalidoException {
		//Variables
		int posGuion;
		String codigo;
		int num1;
		int num2;
		int suma;
		
		//Código
		posGuion = producto.indexOf('-');
		codigo = producto.substring(posGuion + 1).trim();
		num1 = Character.getNumericValue(codigo.charAt(2));
		num2 = Character.getNumericValue(codigo.charAt(3));
		suma = num1 + num2;
		if (suma == 0) {
			throw new CodigoInvalidoException("El código no es válido porque sus dígitos suman 0.");
		}		
		return suma;
	}
	
	// Borra todo lo que haya después del guión y le da la vuelta añadiendo un "-OK" al final para formar la etiqueta
	public static String GeneraEtiqueta(StringBuilder sb) {
		int pos = sb.indexOf(" - ");
		sb.delete(pos, sb.length());
		sb.reverse();
		sb.append("-OK");
		return sb.toString();
	}
	
	//Main
	public static void main(String[] args) {
		//Variables
		String producto;
		
		//Código
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce el producto (debe seguir el siguiente formato -> 'Producto - ab12'):");
		producto = sc.nextLine();
		System.out.println(LimpiaTexto(producto));
		producto = LimpiaTexto(producto);
		try {
			ValidaFormato(producto);
			System.out.println("Suma de dígitos: " + SumaDigitosCodigo(producto));
			System.out.println("Etiqueta final generada: " + GeneraEtiqueta(new StringBuilder(producto)));
		}	catch (FormatoIncorrectoException e) {
				System.out.println(e.getMessage());
		}	catch (CodigoInvalidoException e) {
				System.out.println(e.getMessage());
			}
		sc.close();
	}
}