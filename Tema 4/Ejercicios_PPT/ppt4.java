/*
Programa que divida una palabra desde la primera A que encuentre.
*/

package Tema_4.Ejercicios_PPT;


import java.util.Scanner;

public class ppt4 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir una palabra
        System.out.print("Introduzca una palabra: ");
        String palabra = teclado.nextLine();

        // Buscar la primera A, sea mayúscula o minúscula
        int posicion = palabra.toUpperCase().indexOf('A');

        // Comprobar si existe la letra A
        if (posicion != -1) {

            // Dividir la palabra en dos partes
            String parte1 = palabra.substring(0, posicion);
            String parte2 = palabra.substring(posicion);

            // Mostrar las dos partes
            System.out.println("Primera parte: " + parte1);
            System.out.println("Segunda parte: " + parte2);

        } else {
            System.out.println("La palabra no contiene la letra A.");
        }

        teclado.close();
    }
}
