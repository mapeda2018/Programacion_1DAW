package Tareas_Ud2y3.Practica_Solo.Recursiva;

public class CuentaLetrasA {
	public static int CuentaLetrasB(String texto) {
		if (texto.isEmpty()) {
			return 0;
		}	else if (texto.charAt(0) == 'a') {
				return 1 + CuentaLetrasB(texto.substring(1));
			}	else {
					return CuentaLetrasB(texto.substring(1));
				}
	}
	
	public static void main(String[] args) {
		System.out.println(CuentaLetrasB("calabaza")); // Debería imprimir 4
	}
}