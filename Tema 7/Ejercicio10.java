/*
Que lea 10 números por teclado, los almacene en un array y los ordene de forma
ascendente.
*/


package Tema_7;


import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creamos un array de 10 posiciones
        int[] numeros = new int[10];

        // Leemos los 10 números
        for (int i = 0; i < 10; i++) {

            System.out.print("Introduce el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        // Ordenamos el array de menor a mayor
        for (int i = 0; i < 10; i++) {

            for (int j = i + 1; j < 10; j++) {

                if (numeros[i] > numeros[j]) {

                    // Intercambiamos los números
                    int aux = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j] = aux;
                }
            }
        }

        // Mostramos el array ordenado
        System.out.println("Números ordenados de forma ascendente:");

        for (int i = 0; i < 10; i++) {
            System.out.println(numeros[i] + " ");
        }

        teclado.close();
    }
}

