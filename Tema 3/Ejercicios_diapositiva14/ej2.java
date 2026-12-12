/*
Realiza un programa que acepte dos números desde teclado e indique cuál de los números es mayor.  
*/

package Ejercicios_diapositiva_14;


import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir los dos números
        System.out.print("Introduce el primer número: ");
        int numero1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int numero2 = teclado.nextInt();

        // Comparar los dos números
        if (numero1 > numero2) {
            System.out.println("El número mayor es: " + numero1);
        } else if (numero2 > numero1) {
            System.out.println("El número mayor es: " + numero2);
        } else {
            System.out.println("Los dos números son iguales.");
        }

        teclado.close();
    }
}

