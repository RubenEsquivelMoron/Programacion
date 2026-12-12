/*
Que rellene un array con 20 números y luego busque un número concreto.
*/

package Tema_7;

import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[20];
        int buscar;
        boolean encontrado = false;

        // Rellenar el array con 20 números
        for (int i = 0; i < 20; i++) {
            System.out.print("Introduce un número: ");
            numeros[i] = teclado.nextInt();
        }

        // Pedir el número que queremos buscar
        System.out.print("¿Qué número quieres buscar? ");
        buscar = teclado.nextInt();

        // Buscar el número en el array
        for (int i = 0; i < 20; i++) {
            if (numeros[i] == buscar) {
                encontrado = true;
            }
        }

        // Mostrar el resultado
        if (encontrado) {
            System.out.println("El número " + buscar + " está en el array.");
        } else {
            System.out.println("El número " + buscar + " no está en el array.");
        }

        teclado.close();
    }
}