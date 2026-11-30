package Tareas_Ud2y3.Tarea_2;
import java.util.Scanner;

public class Tarea2_5 {
	public static void main(String[] args) {
		//Variables
		String nombre;
		String nombreSinVocales;	

		//Ejercicio
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduzca su nombre completo:");
		nombre = sc.nextLine();
		nombreSinVocales = nombre.toLowerCase().replaceAll("[aeiouáéíóú]","");
		System.out.println("Nombre con vocales: " + nombre);
		System.out.println("Nombre sin vocales: " + nombreSinVocales);
		sc.close();
	}
}