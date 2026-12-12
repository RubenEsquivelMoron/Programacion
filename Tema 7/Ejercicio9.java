/*
Que lea 10 números por teclado, los almacene en un array y muestre la media.
*/

package Tema_7;


import java.util.Scanner;

public class Ejercicio9 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creamos un array de 10 posiciones
        double[] numeros = new double[10];

        double suma = 0;

        // Leemos los 10 números y calculamos la suma
        for (int i = 0; i < 10; i++) {

            System.out.print("Introduce el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextDouble();

            suma = suma + numeros[i];
        }

        // Calculamos la media
        double media = suma / 10;

        // Mostramos el resultado
        System.out.println("La media es: " + media);

        teclado.close();
    }
}
