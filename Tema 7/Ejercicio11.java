/*
Que lea 10 números por teclado, 5 para un array y 5 para otro array distinto. Crea un
tercer array donde se almacenen los dos array anteriores y muestras 10 números en
pantalla mediante este último array.
*/

package Tema_7;


import java.util.Scanner;

public class Ejercicio11 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creamos los tres arrays
        int[] array1 = new int[5];
        int[] array2 = new int[5];
        int[] array3 = new int[10];

        // Leemos los 5 números del primer array
        System.out.println("Introduce los 5 números del primer array:");

        for (int i = 0; i < 5; i++) {

            System.out.print("Número " + (i + 1) + ": ");
            array1[i] = teclado.nextInt();
        }

        // Leemos los 5 números del segundo array
        System.out.println("Introduce los 5 números del segundo array:");

        for (int i = 0; i < 5; i++) {

            System.out.print("Número " + (i + 1) + ": ");
            array2[i] = teclado.nextInt();
        }

        // Copiamos el primer array en el tercero
        for (int i = 0; i < 5; i++) {

            array3[i] = array1[i];
        }

        // Copiamos el segundo array en el tercero
        for (int i = 0; i < 5; i++) {

            array3[i + 5] = array2[i];
        }

        // Mostramos los 10 números del tercer array
        System.out.println("Los números del tercer array son:");

        for (int i = 0; i < 10; i++) {

            System.out.print(array3[i] + " ");
        }

        teclado.close();
    }
}
