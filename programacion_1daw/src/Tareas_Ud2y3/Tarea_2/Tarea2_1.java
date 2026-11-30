package Tareas_Ud2y3.Tarea_2;
import java.util.Scanner;

public class Tarea2_1 {
	public static void main(String[] args) {
		//Variables
		String palabra1;
		String palabra2;
		
		//Ejercicio
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce la primera palabra:");
		palabra1 = sc.next();
		System.out.println("Introduce la segunda palabra:");
		palabra2 = sc.next();
		if (palabra1.length() > palabra2.length()) {
			System.out.println("La primera palabra es más larga que la segunda.");
		}	else if (palabra1.length() < palabra2.length()) {
				System.out.println("La segunda palabra es más larga que la primera.");
			}	else {
					System.out.println("Las dos palabras son igual de largas.");
				}
		sc.close();
	}
}