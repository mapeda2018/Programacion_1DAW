package Tareas_Ud2y3.Tarea_2;
import java.util.Scanner;

public class Tarea2_2 {
    public static void main(String[] args) {
    	//Variables
        String frase = "";
        String palabra;
        
        //Ejercicio
    	Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la frase palabra a palabra (escribe 'fin' para terminar):");
        while (true) {
            System.out.print("Palabra: ");
            palabra = sc.next();
            if (palabra.equalsIgnoreCase("fin")) {
                break;
            }
            if (frase.isEmpty()) {
                frase = palabra;
            } 	else {
                	frase = frase + " " + palabra;
            	}
        }
        System.out.println("\nFrase completa: " + frase);
        sc.close();
    }
}