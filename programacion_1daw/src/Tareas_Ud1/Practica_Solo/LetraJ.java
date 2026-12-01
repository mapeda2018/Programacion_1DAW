package Tareas_Ud1.Practica_Solo;

public class LetraJ {
	public static void main(String[] args) {
		//Variables
		int i;
		int j;
		
		//Ejercicio
		for (i = 1; i <= 7; i++) {
			for (j = 1; j <= 7; j++) {
				if (i == 1 || j == 4 && i < 7 || i == 7 && j >= 5 && j <= 6 || i >= 5 && i < 7 && j == 7) {
					System.out.print("j");
				}	else {
						System.out.print(" ");
					}
			}
			System.out.println(" ");
		}
	}
}