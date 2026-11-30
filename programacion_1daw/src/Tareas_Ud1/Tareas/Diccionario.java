package Tareas_Ud1.Tareas;
import java.util.Scanner;

public class Diccionario {
	public static String traducir(String idioma, String palabra1, String palabra2, String palabra3) {
		switch (idioma.toLowerCase()) {
			case "inglés":
			case "ingles":
				palabra1 = "hello";
				palabra2 = "bye";
				palabra3 = "kaleidoscope";
				break;
			case "alemán":
			case "aleman":
				palabra1 = "hallo";
				palabra2 = "tschüss";
				palabra3 = "Kaleidoskop";
				break;
			case "japonés":
			case "japones":
				palabra1 = "こんにちは (konnichiwa)";
				palabra2 = "さようなら (sayounara)";
				palabra3 = "万華鏡 (mangekyō)";
				break;
			default:
				 throw new IllegalArgumentException("Idioma no válido.");
		}
		return "Traducción (" + idioma + "): " + palabra1 + " | " + palabra2 + " | " + palabra3;
	}
    public static void main(String[] args) {
    	//Variables
    	String palabra1 = "hola";
    	String palabra2 = "adiós";
    	String palabra3 = "caleidoscopio";	
    	String idioma;
    	
    	//Ejercicio
        Scanner sc = new Scanner(System.in);
        System.out.println("Palabras disponibles: " + palabra1 + " | " + palabra2 + " | " + palabra3);
        System.out.println("Elige el idioma a traducir (inglés, alemán o japonés):");
        idioma = sc.next();
        sc.close();
        try {
            System.out.println(traducir(idioma, palabra1, palabra2, palabra3));
        }	catch (IllegalArgumentException e) {
            	System.out.println(e.getMessage());
        	}
    }
}