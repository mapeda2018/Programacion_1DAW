package Tareas_Ud2y3.Practica_Solo.Recursiva;

public class CuentaPares {
	public static int NumerosPares (int numero) {
		if (numero == 0) {
			return 0;
		}	else if ((numero % 10) % 2 == 0) {
				return 1 + NumerosPares(numero / 10);
			}	else {
					return NumerosPares(numero / 10);
				}
	}
	
	public static void main(String[] args) {
		System.out.println(NumerosPares(222222));
	}
}