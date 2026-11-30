package Tareas_Ud2y3.Tarea_1;

public class Tarea1_3 {
	public static void main(String[] args) {
		calcularCilindro(1, 3.5, 10.0);
		calcularCilindro(2, 3.5, 10.0);
	}
	public static void calcularCilindro(int opcion, double radio, double altura) {
		if (opcion == 1) {
			double area = 2 * Math.PI * radio * (altura + radio);
			System.out.println("Área total: " + area);
		} 	else if (opcion == 2) {
				double volumen = Math.PI * Math.pow(radio, 2) * altura;
				System.out.println("Volumen: " + volumen);
			} 	else {
					System.out.println("Opción inválida. Usa 1 para área o 2 para volumen.");
				}
	}
}