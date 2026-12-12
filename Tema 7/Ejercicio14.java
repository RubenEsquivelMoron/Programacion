/*
Que mediante un array almacene números tanto positivos como negativos y los
muestre ordenados.
*/

package Tema_7;

import java.util.Scanner;
import java.util.Arrays;

public class Ejercicio14 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[10];

        // Leer los 10 números
        for (int i = 0; i < 10; i++) {
            System.out.print("Introduce un número: ");
            numeros[i] = teclado.nextInt();
        }

        // Ordenar el array
        Arrays.sort(numeros);

        // Mostrar los números ordenados
        System.out.println("Números ordenados:");

        for (int i = 0; i < 10; i++) {
            System.out.print(numeros[i] + " ");
        }

        teclado.close();
    }
}