/*
Realiza un programa que acepte tres números desde teclado e indique cuál de los números es el más pequeño.
*/

package Ejercicios_diapositiva_14;
import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir los tres números
        System.out.print("Introduce el primer número: ");
        int numero1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int numero2 = teclado.nextInt();

        System.out.print("Introduce el tercer número: ");
        int numero3 = teclado.nextInt();

        // Comprobar cuál es el número más pequeño
        if (numero1 <= numero2 && numero1 <= numero3) {
            System.out.println("El número más pequeño es: " + numero1);
        } else if (numero2 <= numero1 && numero2 <= numero3) {
            System.out.println("El número más pequeño es: " + numero2);
        } else {
            System.out.println("El número más pequeño es: " + numero3);
        }

        teclado.close();
    }
}
