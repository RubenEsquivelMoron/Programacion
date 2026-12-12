/*
Que lea 5 números por teclado, los copie a otro array multiplicados por 2 y los
muestre todos ordenados usando un tercer array.
*/

package Tema_7;

import java.util.Scanner;
import java.util.Arrays;

public class Ejercicio13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] array1 = new int[5];
        int[] array2 = new int[5];
        int[] array3 = new int[5];

        // Leer los 5 números
        for (int i = 0; i < 5; i++) {
            System.out.print("Introduce un número: ");
            array1[i] = teclado.nextInt();
        }

        // Copiar los números multiplicados por 2
        for (int i = 0; i < 5; i++) {
            array2[i] = array1[i] * 2;
        }

        // Copiar el segundo array en el tercero
        for (int i = 0; i < 5; i++) {
            array3[i] = array2[i];
        }

        // Ordenar el tercer array de menor a mayor
        Arrays.sort(array3);

        // Mostrar el resultado
        System.out.println("Números ordenados y multiplicados por 2:");

        for (int i = 0; i < 5; i++) {
            System.out.print(array3[i] + " ");
        }

        teclado.close();
    }
}