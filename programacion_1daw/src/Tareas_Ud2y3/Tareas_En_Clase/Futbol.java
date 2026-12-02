package Tareas_Ud2y3.Tareas_En_Clase;
import java.util.Scanner;

public class Futbol {
	public static String pichichi(String [] jugadores, int [] goles) {
		int mayor = 0;
		int i;
		
		for (i = 1; i < goles.length; i++) {
			if (goles[i] > goles[mayor]) {
				mayor = i;
			}
		}
		return "El pichichi es " + jugadores[mayor] + ".";
	}
	
	
	
	public static void main(String[] args) {
		//Constante
		final int MAX_JUGADORES = 3;
		//Variables
		String [] jugadores;
		int [] goles;
		int i;
		double numeros [] = new double[3];
		
		//Código
		Scanner sc = new Scanner(System.in);
		jugadores = new String[MAX_JUGADORES];
		goles = new int[MAX_JUGADORES];
		for (i = 0; i < jugadores.length; i++) {
			System.out.println("Jugador:");
			jugadores[i] = sc.next();
			System.out.println("Goles:");
			goles[i] = sc.nextInt();
		}
		for (i = 0; i < jugadores.length; i++) {
			System.out.printf("Jugador: %s goles: %d%n", jugadores[i], goles[i]);
		}
		System.out.println(pichichi(jugadores, goles));
		System.out.println("\nArray introducido:");
		for (i = 0; i < numeros.length; i++) {
			System.out.println(numeros[i]);
		}
		System.out.println("\nAlternativa:");
		for (double elemento: numeros) {
			System.out.println(elemento);
		}
		sc.close();
	}
}
