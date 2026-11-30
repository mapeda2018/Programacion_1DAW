package Tareas_Ud2y3.Practica_Solo.Recursiva;

public class InvertirPalabra {
	public static String Inversor(String texto) {
		if (texto.length() <= 1) {
			return texto;
		}	else {
				return Inversor(texto.substring(1)) + texto.charAt(0);
			}
	}

	public static void main(String[] args) {
		System.out.println(Inversor("Hola buenas tardes."));
	}
}