/*
Realiza un programa que indique si el usuario es mayor de edad o no. (El usuario debe indicar su edad).  
*/

package Ejercicios_diapositiva_14;


import java.util.Scanner;

public class ej1 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir la edad al usuario
        System.out.print("Introduce tu edad: ");
        int edad = teclado.nextInt();

        // Comprobar si es mayor de edad
        if (edad >= 18) {
            System.out.println("Eres mayor de edad.");
        } else {
            System.out.println("Eres menor de edad.");
        }

        teclado.close();
    }
}
