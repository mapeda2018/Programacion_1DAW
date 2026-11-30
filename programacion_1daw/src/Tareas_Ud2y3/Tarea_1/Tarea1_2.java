package Tareas_Ud2y3.Tarea_1;

public class Tarea1_2 {
	public static void main(String[] args) {
		mostrarComprendidos(5, 12);
	}
	public static void mostrarComprendidos(int num1, int num2) {
		//Variables
		int menor;
		int mayor;
		
		//Ejercicio
		menor = Math.min(num1, num2);
		mayor =	Math.max(num1, num2);
		for (int i = menor + 1; i < mayor; i++) {
			System.out.print(i + ", ");
		}
	}
}