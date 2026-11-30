package Tareas_Ud2y3.Practica_Solo.Recursiva;

public class StringSinVocales {
	public static String SinVocales (String texto) {
		texto = texto.toLowerCase();
		if (texto.isEmpty()) {
			return "";
		}	else if (texto.substring(0, 1).matches("[aeiou]")) {
				return SinVocales(texto.substring(1));
			}	else {
					return texto.charAt(0) + SinVocales(texto.substring(1));
				}
	}
	public static void main(String[] args) {
		System.out.println(SinVocales("MuercIElago"));
	}
}