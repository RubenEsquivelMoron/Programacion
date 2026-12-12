/*
Que lea 5 números por teclado, los copie a otro array multiplicados por 2 y muestre
el segundo array.
*/

package Tema_7;


import java.util.Scanner;

public class Ejercicio12 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creamos los dos arrays de 5 posiciones
        int[] array1 = new int[5];
        int[] array2 = new int[5];

        // Leemos los 5 números por teclado
        for (int i = 0; i < 5; i++) {

            System.out.print("Introduce el número " + (i + 1) + ": ");
            array1[i] = teclado.nextInt();
        }

        // Copiamos los números multiplicados por 2
        for (int i = 0; i < 5; i++) {

            array2[i] = array1[i] * 2;
        }

        // Mostramos el segundo array
        System.out.println("Segundo array (números multiplicados por 2):");

        for (int i = 0; i < 5; i++) {

            System.out.print(array2[i] + " ");
        }

        teclado.close();
    }
}
