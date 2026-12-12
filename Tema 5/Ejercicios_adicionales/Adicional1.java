/*
Algoritmo que lea los caracteres de una cadena de caracteres y nos muestre el número de caracteres leídos que son vocales.
*/

package Tema_5.Ejercicios_adicionales;


import java.util.Scanner;

public class Adicional1 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer la cadena
        Scanner teclado = new Scanner(System.in);

        // Pedimos una cadena de caracteres
        System.out.print("Introduce una frase: ");
        String cadena = teclado.nextLine();

        // Variable para contar las vocales
        int contador = 0;

        // Convertimos la cadena a minúsculas
        cadena = cadena.toLowerCase();

        // Recorremos todos los caracteres de la cadena
        for (int i = 0; i < cadena.length(); i++) {

            // Guardamos el carácter actual
            char letra = cadena.charAt(i);

            // Comprobamos si es una vocal
            if (letra == 'a' || letra == 'e' ||
                letra == 'i' || letra == 'o' ||
                letra == 'u') {

                // Aumentamos el contador
                contador++;
            }
        }

        // Mostramos el número de vocales
        System.out.println("La cadena tiene " + contador + " vocales.");

        // Cerramos el Scanner
        teclado.close();
    }
}
