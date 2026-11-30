package Tareas_Ud2y3.Tarea_2;
import java.util.Scanner;

public class Tarea2_3 {
    public static void main(String[] args) {
    	//Variables
    	String frase;
    	int posicionCentral;
    	char centro;
    	
    	//Ejercicio
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una frase: ");
        frase = sc.nextLine();
        posicionCentral = frase.length() / 2;
        centro = frase.charAt(posicionCentral);
        if (centro == ' ') {
            System.out.println("El carácter de la posición central (" + posicionCentral + ") es un espacio.");
        } else {
            System.out.println("El carácter de la posición central (" + posicionCentral + ") es es un espacio. Es: '" + centro + "'");
        }
        sc.close();
    }
}