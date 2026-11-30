package Tareas_Ud2y3.Tareas_En_Casa;
import java.util.Scanner;

public class Ahorcado {
    public static void main(String[] args) {
    	//Variables
        final String SECRETA = "hola";
        final int MAX_INTENTOS = 10;

        boolean acertado = false;
        int i;
        int pos;
        int intentos = 0;
        char letra;
        int cuantasSinAcertar;
        
        //Ejercicio
        // Cadena de puntos con la misma longitud que la palabra secreta
        Scanner sc = new Scanner(System.in);
        String palabra = "_ ".repeat(SECRETA.length());
        while (intentos < MAX_INTENTOS && !acertado) {
            System.out.print("\nDime letra (IGNORA ACENTUACIÓN): ");
            letra = Character.toLowerCase(sc.next().charAt(0));
            cuantasSinAcertar = 0;
            for (i = 0; i < SECRETA.length(); i++) {
            	pos = i * 2;
            	if (Character.toLowerCase(SECRETA.charAt(i)) == letra) {
            		palabra = palabra.substring(0, pos) + letra + palabra.substring(pos + 1);
            	}
            	if (palabra.charAt(pos) == '_') {
            		cuantasSinAcertar++;
                }
            }
            if (cuantasSinAcertar == 0) {
                acertado = true;
            } else {
                intentos++;
                System.out.println("Te quedan " + (MAX_INTENTOS - intentos) + " intentos");
            }
            System.out.println(palabra);
        }   
        if (intentos == MAX_INTENTOS) {
        	System.out.println("\nPerdiste. La palabra era " + SECRETA);
        }        
        if (acertado) {
            System.out.println("¡Acertaste!");
        }
        sc.close();
    }
}