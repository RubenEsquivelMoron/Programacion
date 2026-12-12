/*
Números pares. Pide un número entero al usuario y muestra todos los números pares comprendidos entre 1 y ese número. 
*/

package Tema_5;


import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer el número
        Scanner teclado = new Scanner(System.in);

        // Pedimos un número al usuario
        System.out.print("Introduce un número entero: ");
        int numero = teclado.nextInt();

        // Recorremos los números desde 1 hasta el número introducido
        for (int i = 1; i <= numero; i++) {

            // Comprobamos si el número es par
            if (i % 2 == 0) {

                // Si es par, lo mostramos
                System.out.println(i);
            }
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
