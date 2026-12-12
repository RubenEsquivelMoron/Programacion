/*
Escriba una función que decida si dos números enteros positivos son amigos. Dos números son amigos, si la 
suma de sus divisores (distintos de ellos mismos) son iguales.
*/


import java.util.Scanner;

public class Ejercicio6 {

    // Método que suma los divisores propios de un número
    public static int sumaDivisores(int num) {

        int suma = 0;

        for (int i = 1; i < num; i++) {

            if (num % i == 0) {
                suma = suma + i;
            }
        }

        return suma;
    }

    // Método que comprueba si dos números son amigos
    public static boolean sonAmigos(int num1, int num2) {

        return sumaDivisores(num1) == num2
                && sumaDivisores(num2) == num1;
    }

    // Método principal
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        int num1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int num2 = teclado.nextInt();

        if (num1 > 0 && num2 > 0) {

            if (sonAmigos(num1, num2)) {
                System.out.println("Los números son amigos.");
            } else {
                System.out.println("Los números no son amigos.");
            }

        } else {
            System.out.println("Los números deben ser positivos.");
        }

        teclado.close();
    }
}
