/*
Que lea 10 números por teclado, los almacene en un array y muestre la suma, resta,
multiplicación y división de todos.
*/

package Tema_7;


import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creamos un array de 10 posiciones
        double[] numeros = new double[10];

        // Leemos los 10 números
        for (int i = 0; i < 10; i++) {

            System.out.print("Introduce el número " + (i + 1) + ": ");
            numeros[i] = teclado.nextDouble();
        }

        // Inicializamos las operaciones con el primer número
        double suma = numeros[0];
        double resta = numeros[0];
        double multiplicacion = numeros[0];
        double division = numeros[0];

        // Realizamos las operaciones con el resto de números
        for (int i = 1; i < 10; i++) {

            suma = suma + numeros[i];

            resta = resta - numeros[i];

            multiplicacion = multiplicacion * numeros[i];

            if (numeros[i] != 0) {
                division = division / numeros[i];
            } else {
                System.out.println("No se puede dividir entre cero.");
            }
        }

        // Mostramos los resultados
        System.out.println("La suma es: " + suma);
        System.out.println("La resta es: " + resta);
        System.out.println("La multiplicación es: " + multiplicacion);
        System.out.println("La división es: " + division);

        teclado.close();
    }
}
