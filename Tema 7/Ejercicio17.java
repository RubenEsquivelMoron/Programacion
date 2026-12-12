/*
Que lea una cadena y diga cuantas vocales hay.
*/

package Tema_7;

import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String cadena;
        int contador = 0;

        // Leer la cadena
        System.out.print("Introduce una frase: ");
        cadena = teclado.nextLine();

        // Recorrer la cadena
        for (int i = 0; i < cadena.length(); i++) {
            char letra = Character.toLowerCase(cadena.charAt(i));

            if (letra == 'a' || letra == 'e' || letra == 'i' ||
                letra == 'o' || letra == 'u') {
                contador++;
            }
        }

        // Mostrar el resultado
        System.out.println("La cadena tiene " + contador + " vocales.");

        teclado.close();
    }
}