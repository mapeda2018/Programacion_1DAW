package Tareas_En_Clase;
@SuppressWarnings("serial")

class misexcepciones extends Exception {
		public misexcepciones(String mensaje) {
			super(mensaje);
		}
}
public class Excepciones {
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		//Variables
		int a = 1;
		int b = 2;
		int c = 0;
		
		//Código
		try {
			c = a / b;
		}	catch (ArithmeticException e) {
				System.out.println("No se puede dividir por cero.");
			}
    }
}