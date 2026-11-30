package Tareas_Ud2y3.Practica_Solo.Recursiva;

public class Exponente {
	public static int CalcularExponente(int base, int exponente) {
		if (exponente == 0) {
			return 1;
		}	else {
				return base * CalcularExponente(base, exponente -1);
			}
	}
	
	public static void main(String[] args) {
		System.out.println(CalcularExponente(10, 3));
	}
}