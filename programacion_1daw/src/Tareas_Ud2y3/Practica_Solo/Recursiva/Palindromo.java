package Tareas_Ud2y3.Practica_Solo.Recursiva;

public class Palindromo {
	public static boolean ComprobarPalindromo (String texto) {
		texto = texto.toLowerCase().replace(" ", "");
		if (texto.length() <= 1) {
			return true;
		}	else if (texto.charAt(0) != texto.charAt(texto.length() - 1)) {
				return false;
			}	else {
					return ComprobarPalindromo(texto.substring(1, texto.length() - 1));
				}
	}
	public static void main(String[] args) {
		System.out.println(ComprobarPalindromo("aibofobia"));
		System.out.println(ComprobarPalindromo("hola"));
		System.out.println(ComprobarPalindromo("Anita lava la tina"));
		System.out.println(ComprobarPalindromo("Hola mundo"));
	}
}