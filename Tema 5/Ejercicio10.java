/*
Contar cifras. Pide un número entero positivo y calcula cuántas cifras tiene sin convertirlo a texto. 
*/

package Tema_5;


import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer el número
        Scanner teclado = new Scanner(System.in);

        // Pedimos un número entero positivo
        System.out.print("Introduce un número entero positivo: ");
        int numero = teclado.nextInt();

        // Variable para contar las cifras
        int cifras = 0;

        // Comprobamos que el número sea positivo
        if (numero > 0) {

            // Dividimos entre 10 hasta que el número sea 0
            while (numero > 0) {
                numero = numero / 10;
                cifras++;
            }

            // Mostramos el resultado
            System.out.println("El número tiene " + cifras + " cifras.");

        } else {
            System.out.println("El número debe ser positivo.");
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
