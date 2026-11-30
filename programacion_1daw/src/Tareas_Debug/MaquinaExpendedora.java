package Tareas_Debug;
import java.util.Scanner;



public class MaquinaExpendedora {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Precio del producto: ");
        double precio = teclado.nextDouble();

        double totalIntroducido = 0;
        int ctdMoneda = 0;

        while (totalIntroducido < precio) {

            System.out.print("Introduce una moneda: ");
            double moneda = teclado.nextDouble();

            ctdMoneda++;

            totalIntroducido = moneda + totalIntroducido;

            if (moneda > 0) {
                System.out.println("Moneda aceptada");
            }
        }

        double cambio = totalIntroducido - precio;

        if (cambio > 0)
        {
            System.out.println("Cambio a devolver: " + cambio);
        }

        System.out.println("Número de monedas: " + ctdMoneda);

        teclado.close();
    }
}