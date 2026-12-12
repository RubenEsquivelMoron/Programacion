/*
Realiza un programa que pinte por pantalla una línea con 5 caracteres. El carácter 
con el que se pinta esa línea se elige de forma aleatoria entre uno de 
los siguientes: #,$,€,& 
*/


package Tema_4;


import java.util.Random;


public class Ejercicio4 {
    public static void main(String[] args) {

        Random aleatorio = new Random();

        // Generar un número aleatorio entre 1 y 4
        int numero = aleatorio.nextInt(4) + 1;

        char caracter = ' ';

        // Elegir el carácter aleatorio
        switch (numero) {
            case 1:
                caracter = '#';
                break;
            case 2:
                caracter = '$';
                break;
            case 3:
                caracter = '€';
                break;
            case 4:
                caracter = '&';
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
