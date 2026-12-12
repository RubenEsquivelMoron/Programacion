/*
Algoritmo que lea una secuencia de números hasta que se introduzca el número 27 y posteriormente muestre por pantalla si leyó o no el número 14, alguna vez.

*/

package Tema_5.Ejercicios_adicionales;


import java.util.Scanner;

public class Adicional3 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer los números
        Scanner teclado = new Scanner(System.in);

        // Variable para saber si se ha introducido el 14
        boolean encontrado = false;

        // Pedimos el primer número
        System.out.print("Introduce un número (27 para terminar): ");
        int numero = teclado.nextInt();

        // Repetimos mientras el número sea distinto de 27
        while (numero != 27) {

            // Comprobamos si el número es 14
            if (numero == 14) {
                encontrado = true;
            }

            // Pedimos otro número
            System.out.print("Introduce otro número (27 para terminar): ");
            numero = teclado.nextInt();
        }

        // Comprobamos si se ha leído el número 14
        if (encontrado) {
            System.out.println("Sí se ha introducido el número 14.");
        } else {
            System.out.println("No se ha introducido el número 14.");
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
