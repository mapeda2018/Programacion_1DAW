package Tareas_Ud2y3.Array.Tareas_En_Clase;

import java.util.Scanner;

public class Ahorcado {
    public static void main(String[] args) {
        // Constantes
        final String PALABRA_SECRETA = "Asterisco";
        final int MAX_INTENTOS = 5;
        // Variables
        char[] letrasSecretas = PALABRA_SECRETA.toUpperCase().toCharArray();
        char[] progreso = new char[letrasSecretas.length];     
        char letra;
        int intentos = 0;
        int i;
        boolean acertado = false;
        boolean letraEncontrada = false;

        //Código
        Scanner sc = new Scanner(System.in);
        for (i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
        System.out.println("--- AVERIGUA LA PALABRA ---");
        while (intentos < MAX_INTENTOS && !acertado) {
            System.out.print("\nPalabra: ");
            for (i = 0; i < progreso.length; i++) {
                System.out.print(progreso[i] + " ");
            }
            System.out.println("\nIntentos restantes: " + (MAX_INTENTOS - intentos));
            System.out.print("Introduce una letra (IGNORA ACENTUACIÓN): ");
            letra = Character.toUpperCase(sc.next().charAt(0));
            for (i = 0; i < letrasSecretas.length; i++) {
                if (letrasSecretas[i] == letra) {
                    progreso[i] = letra;
                    letraEncontrada = true;
                }
            }
            if (!letraEncontrada) {
                intentos++;
                System.out.println("¡Fallaste! Esa letra no está.");
            }	 else {
                	System.out.println("¡Bien! Has acertado una letra.");
            	 }
            acertado = true;
            for (i = 0; i < progreso.length; i++) {
                if (progreso[i] == '_') {
                    acertado = false;
                    break;
                }
            }
        }
        if (acertado) {
            System.out.println("\n¡ENHORABUENA! Has adivinado la palabra: " + PALABRA_SECRETA);
        }	else {
        		System.out.println("\n¡PERDISTE! Te quedaste sin intentos. La palabra era: " + PALABRA_SECRETA);
        	}
        sc.close();
    }
}