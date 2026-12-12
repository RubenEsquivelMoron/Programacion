/*
Escribe un programa que pida un número entero positivo por teclado y que muestre los números desde el 1 al número introducido junto con su factorial.
*/

package Tema_5.Ejercicios_adicionales;


import java.util.Scanner;

public class Adicional5 {
    public static void main(String[] args) {

        // Creamos el Scanner
        Scanner teclado = new Scanner(System.in);

        // Pedimos un número al usuario
        System.out.print("Introduce un número entero positivo: ");
        int numero = teclado.nextInt();

        // Comprobamos que el número sea positivo
        if (numero > 0) {

            // Inicializamos el factorial a 1
            long factorial = 1;

            // Recorremos los números desde 1 hasta el número introducido
            for (int i = 1; i <= numero; i++) {

                // Calculamos el factorial
                factorial = factorial * i;

                // Mostramos el número y su factorial
                System.out.println(i + "! = " + factorial);
            }

        } else {
            // Si el número no es positivo, mostramos un mensaje
            System.out.println("El número debe ser positivo.");
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
