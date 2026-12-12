/*
Calcula el factorial de un número entero positivo N leído desde teclado.
Ejemplos:
el factorial de 5 es igual a 1*2*3*4*5
el factorial de 0 es igual a 1
el factorial de 8 es igual a 1*2*3*4*5*6*7*8
el factorial de 1 es igual a 1
*/

package Tema_5.Ejercicios_adicionales;


import java.util.Scanner;

public class Adicional4 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer el número
        Scanner teclado = new Scanner(System.in);

        // Pedimos un número entero positivo
        System.out.print("Introduce un número: ");
        int numero = teclado.nextInt();

        // Variable para guardar el factorial
        long factorial = 1;

        // Comprobamos que el número no sea negativo
        if (numero >= 0) {

            // Calculamos el factorial
            for (int i = 1; i <= numero; i++) {
                factorial = factorial * i;
            }

            // Mostramos el resultado
            System.out.println("El factorial de " + numero + " es: " + factorial);

        } else {
            System.out.println("El número no puede ser negativo.");
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
