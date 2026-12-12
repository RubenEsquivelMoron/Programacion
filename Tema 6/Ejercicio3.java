/*
Ídem una versión que calcule el máximo de 3 números.
*/

import java.util.Scanner;




public class Ejercicio3 {

    // Método que calcula el máximo de tres números
    public static int maximo(int num1, int num2, int num3) {

        if (num1 > num2 && num1 > num3) {
            return num1;
        } else if (num2 > num3) {
            return num2;
        } else {
            return num3;
        }
    }

    // Método principal
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedimos los tres números
        System.out.print("Introduce el primer número: ");
        int num1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int num2 = teclado.nextInt();

        System.out.print("Introduce el tercer número: ");
        int num3 = teclado.nextInt();

        // Llamamos al método maximo
        int resultado = maximo(num1, num2, num3);

        // Mostramos el resultado
        System.out.println("El número máximo es: " + resultado);

        teclado.close();
    }
}
