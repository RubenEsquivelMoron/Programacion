/*
Programa que verifica si un número es divisible por 2 y 3, si un número es divisible por 2 ó 3, y si un número es divisible por 2 ó 3 pero no por ambos 
*/


import java.util.Scanner;

public class ppt3 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir un número al usuario
        System.out.print("Introduce un número entero: ");
        int numero = teclado.nextInt();

        // Comprobar si es divisible por 2 y por 3
        if (numero % 2 == 0 && numero % 3 == 0) {
            System.out.println("El número es divisible por 2 y 3.");
        } else {
            System.out.println("El número no es divisible por 2 y 3 a la vez.");
        }

        // Comprobar si es divisible por 2 o por 3
        if (numero % 2 == 0 || numero % 3 == 0) {
            System.out.println("El número es divisible por 2 o por 3.");
        } else {
            System.out.println("El número no es divisible ni por 2 ni por 3.");
        }

        // Comprobar si es divisible por 2 o por 3, pero no por ambos
        if ((numero % 2 == 0 || numero % 3 == 0)
                && !(numero % 2 == 0 && numero % 3 == 0)) {
            System.out.println("El número es divisible por 2 o por 3, pero no por ambos.");
        } else {
            System.out.println("El número no cumple esta última condición.");
        }

        teclado.close();
    }
}
