package Tareas_Ud2y3.Tarea_2;

public class Tarea2_9 {
	public static void main(String[] args) {
		//Ejercicio
		//Apartado a)
		StringBuilder sbuilder = new StringBuilder("Alabí Alixar.");
		System.out.println(sbuilder);
		//Apartado b)
		System.out.println("Capacidad: " + sbuilder.capacity() + ".");
		System.out.println("Longitud: " + sbuilder.length() + ".");
		//Apartado c)
		System.out.println(sbuilder.replace(0, sbuilder.length(), "Chicharrones de Chiclana."));
		//Apartado d)
		int chicharrones = 5000;
		System.out.println(sbuilder.replace(0, sbuilder.length(), "Hay " + chicharrones + " chicharrones"));
		//Apartado e)
		System.out.println(sbuilder.append(" en Chiclana."));
		//Apartado f)
		System.out.println(sbuilder.substring(sbuilder.length() - 4));
		//Apartado g)
		System.out.println("Capacidad: " + sbuilder.capacity() + ".");
		System.out.println("Longitud: " + sbuilder.length() + ".");
	}
}
