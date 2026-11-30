package Tareas_Ud2y3.Practica_Solo.Recursiva;

public class TodosLosNumeros {
	public static int SumaDigitos(int numero) {
		if (numero < 10) {
			return numero;
		}	else {
				return (numero % 10) + SumaDigitos(numero / 10);
			}
	}
	public static void main(String[] args) {
		System.out.println(SumaDigitos(111111));
	}
}