/*
Programa que inserte “<>” justo en la mitad de una cadena de caracteres desde teclado. 
*/

package Tema_4.Ejercicios_PPT;


import java.util.Scanner;

public class ppt3 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir una cadena de caracteres
        System.out.print("Introduzca una cadena de caracteres: ");
        String cadena = teclado.nextLine();

        // Calcular la mitad de la cadena
        int mitad = cadena.length() / 2;

        // Dividir la cadena en dos partes
        String parte1 = cadena.substring(0, mitad);
        String parte2 = cadena.substring(mitad);

        // Insertar los caracteres <>
        String resultado = parte1 + "<>" + parte2;

        // Mostrar el resultado
        System.out.println("La cadena resultante es: " + resultado);

        teclado.close();
    }
}
