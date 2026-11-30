package Tareas_Ud2y3.Tarea_2;
import java.util.Scanner;

public class Tarea2_4 {
    public static void main(String[] args) {
        // Variables
        String frase = "";
        int pussy = 0;
        int espacios = 0;
        char caracter;
        
        // Ejercicio
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la frase:");
        frase = sc.nextLine();
        while (pussy < frase.length()) {
            caracter = frase.charAt(pussy);            
            if (caracter == ' ') {
                espacios++;
            }
            pussy++;
        }
        System.out.println("El número de espacios es: " + espacios);
        sc.close();
    }
}