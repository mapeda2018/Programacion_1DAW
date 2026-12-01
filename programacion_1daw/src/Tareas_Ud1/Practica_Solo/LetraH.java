package Tareas_Ud1.Practica_Solo;

public class LetraH {
	public static void main(String[] args) {
		//VARIABLES
		int i;
		int j;
		
		//EJERCICIO
		for (i = 1; i <= 7; i++) {
			for (j = 1; j <= 7; j++) {
				if (i == 4 || j == 1 || j == 7)  {
					System.out.print("*");
				}	else {
						System.out.print(" ");
					}
			}
			System.out.println("");
		}
	}
}