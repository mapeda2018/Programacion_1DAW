package Tareas_Ud2y3.Practica_Solo.Recursiva;

public class Vocales {
	public static int ContarVocales (String texto) {
		texto = texto.toLowerCase();
		if (texto.isEmpty()) {
			return 0;
		}	else if (texto.substring(0, 1).matches("[aeiou]")) {
				return 1 + ContarVocales(texto.substring(1));
			}	else {
				return ContarVocales(texto.substring(1));
				}
	}
	public static void main(String[] args) {
		System.out.println(ContarVocales("encefalograma"));
	}
}