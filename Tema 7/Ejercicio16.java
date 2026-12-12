/*
Que lea una cadena y la muestre al revés.
*/

package Tema_7;

import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String cadena;

        // Leer la cadena
        System.out.print("Introduce una frase: ");
        cadena = teclado.nextLine();

        // Mostrar la cadena al revés
        System.out.println("La cadena al revés es:");

        for (int i = cadena.length() - 1; i >= 0; i--) {
            System.out.print(cadena.charAt(i));
        }

        teclado.close();
    }
}