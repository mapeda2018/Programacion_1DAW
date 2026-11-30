package Tareas_Ud2y3.Tarea_2;
import java.util.Scanner;

public class Tarea2_6 {
	public static void main(String[] args) {
		//Variables
		String contrasena = "";
		String adivinarContrasena = "";
		int cantidadLetras;
		int pistas = 0;
		
		//Ejercicio
		Scanner sc = new Scanner(System.in);
		System.out.println("JUGADOR 1 - Introduce la contraseña (TODO MINÚSCULA Y SIN TILDE):");
		contrasena = sc.next();
		System.out.println("JUGADOR 2 - Adivina la contraseña (TODO MINÚSCULA Y SIN TILDE):");
		cantidadLetras = contrasena.length();
		while (pistas != 3) {
			adivinarContrasena = sc.next();
			if (adivinarContrasena == contrasena) {
				System.out.println("!Has adivinado la contraseña¡");
				break;
			}	else {
					pistas++;
					if (pistas == 1) {
						System.out.println("Contraseña incorrecta - PISTA 1 - La contraseña son " + cantidadLetras + " letras.");
					}
					if (pistas == 2) {
						System.out.println("Contraseña incorrecta - PISTA 2 - La contraseña empieza por '" + contrasena.charAt(0) + "' y termina por '" + contrasena.charAt(cantidadLetras - 1) + "'.");
					}
					System.out.println("Vuelve a intentarlo:");
					if (pistas == 3) {
						System.out.println("Contraseña incorrecta. Te has quedado sin intentos. La contraseña era '" + contrasena + "'.");
					}
				}
		}
		sc.close();
	}
}