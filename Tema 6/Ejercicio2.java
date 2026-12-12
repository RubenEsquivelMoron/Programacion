/*
Diseñar una función que tenga como parámetros dos números, y que calcule el máximo.
*/


import java.util.Scanner;

public class Ejercicio2 {

    // Método que calcula el máximo de dos números
    public static int maximo(int num1, int num2) {

        if (num1 > num2) {
            return num1;
        } else {
            return num2;
        }
    }

    // Método principal
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedimos los dos números
        System.out.print("Introduce el primer número: ");
        int num1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int num2 = teclado.nextInt();

        // Llamamos al método maximo
        int resultado = maximo(num1, num2);

        // Mostramos el resultado
        System.out.println("El número máximo es: " + resultado);

        teclado.close();
    }
}
