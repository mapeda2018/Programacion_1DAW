package Tareas_Ud2y3.Array.Tarea_1;
import java.util.Scanner;

public class Tarea1_1 {
	public static void main(String[] args) {
		//Variables
		double [] decimales;
		int i;
		
		//Código
		Scanner sc = new Scanner(System.in);
		decimales = new double[5];
		for (i = 0; i < 5; i++) {
			System.out.println("Decimal:");
			decimales[i] = sc.nextDouble();
		}
		for (i = 0; i < 3; i++) {
			System.out.printf("Decimales: %.2f%n", decimales[i]);
		}
		sc.close();
	}
}
