package Tareas_Ud2y3.Tarea_2;
import java.util.Scanner;

public class Tarea2_7 {
	public static void main(String[] args) {
		//Variables
		String contrasena = "";
		String adivinarContrasena = "";
		int comparacion;
		
		//Ejercicio
		Scanner sc = new Scanner(System.in);
		System.out.println("JUGADOR 1 - Introduce la contraseña (TODO MINÚSCULA Y SIN TILDE):");
		contrasena = sc.next();	
		System.out.println("JUGADOR 2 - Adivina la contraseña (TODO MINÚSCULA Y SIN TILDE):");
		while (!adivinarContrasena.equals(contrasena)) {
			adivinarContrasena = sc.next();
			comparacion = adivinarContrasena.compareTo(contrasena);
			if (comparacion == 0) {
				System.out.println("¡Acertaste!");
			} 	else if (comparacion < 0) {
					System.out.println("Menor alfabéticamente.");
				} 	else {
						System.out.println("Mayor alfabéticamente.");
					}
		}
		sc.close();
	}
}