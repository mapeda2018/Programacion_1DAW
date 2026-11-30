package Tareas_Ud2y3.Practica_Solo.Recursiva;

public class CensuraNumeros {
	public static String CensuradorNumeros(String texto) {
		if (texto.isEmpty()) {
			return "";
		}	else if (texto.substring(0, 1).matches("[0-9]")) {
				return "*" + CensuradorNumeros(texto.substring(1));
			}	else {
					return texto.charAt(0) + CensuradorNumeros(texto.substring(1));
				}
	}
	
	public static void main(String[] args) {
		System.out.println(CensuradorNumeros("012HOLA34y56ADIOS789"));
	}
}