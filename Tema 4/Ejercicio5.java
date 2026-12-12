/*
Realiza el programa anterior con los siguientes caracteres:*, -, =, ., |, @.
*/

package Tema_4;


import java.util.Random;


public class Ejercicio5 {
    public static void main(String[] args) {

        Random aleatorio = new Random();

        // Generar un número aleatorio entre 1 y 6
        int numero = aleatorio.nextInt(6) + 1;

        char caracter = ' ';

        // Elegir el carácter aleatorio
        switch (numero) {
            case 1:
                caracter = '*';
                break;
            case 2:
                caracter = '-';
                break;
            case 3:
                caracter = '=';
                break;
            case 4:
                caracter = '.';
                break;
            case 5:
                caracter = '|';
                break;
            case 6:
                caracter = '@';
                break;
        }

        // Pintar una línea de 5 caracteres
        System.out.print(caracter);
        System.out.print(caracter);
        System.out.print(caracter);
        System.out.print(caracter);
        System.out.print(caracter);

        System.out.println();
    }
}
