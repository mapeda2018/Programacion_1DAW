package Tareas_Ud1.Practica_Solo;
public class LetraX {
	public static void main(String[] args) {
		int i;
		int j;
		
		for (i = 1; i <= 7; i++) {
			for (j = 1; j <= 7; j++) {
				if (i == j || i + j == 8)  {
					System.out.print("*");
				}	else {
						System.out.print(" ");
					}
			}
			System.out.println("");
		}
	}
}