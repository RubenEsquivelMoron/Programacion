/*
Escribe un programa que permita partir un número introducido por teclado en dos partes. 
Las posiciones se cuentan de izquierda a derecha empezando por el 1. Suponemos que el usuario introduce 
correctamente los datos, es decir, el número introducido tiene dos dígitos como 
mínimo y la posición en la que se parte el número está entre 2 y la longitud del número. 
*/

package Tema_4.Ejercicios_PPT;

import java.util.Scanner;


public class ppt1 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Por favor, introduzca un número entero positivo: ");
        int numero = teclado.nextInt();

        System.out.print("Introduzca la posición a partir de la cual quiere partir el número: ");
        int posicion = teclado.nextInt();

        // Convertir el número a String
        String numeroTexto = String.valueOf(numero);

        // Separar las dos partes
        String parte1 = numeroTexto.substring(0, posicion - 1);
        String parte2 = numeroTexto.substring(posicion - 1);

        // Mostrar el resultado
        System.out.println("Los números partidos son el "
                + parte1 + " y el " + parte2);

        teclado.close();
    }
}

