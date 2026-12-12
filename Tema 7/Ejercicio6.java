/*
Escribe un programa que lea 10 números por teclado, los almacene en un array y
muestre los números insertados en orden inverso.
*/

package Tema_7;


import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creamos un array de 10 posiciones
        int[] numeros = new int[10];

        // Leemos los 10 números
        for (int i = 0; i < 10; i++) {

            System.out.print("Introduce el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        // Mostramos los números en orden inverso
        System.out.println("Números en orden inverso:");

        for (int i = 9; i >= 0; i--) {

            System.out.println(numeros[i]);
        }

        teclado.close();
    }
}
