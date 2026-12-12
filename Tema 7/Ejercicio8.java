/*
Que rellene un array con los 100 primeros números pares y muestre su suma.
*/

package Tema_7;


public class Ejercicio8 {

    public static void main(String[] args) {

        // Creamos un array de 100 posiciones
        int[] numeros = new int[100];

        int suma = 0;

        // Rellenamos el array con los 100 primeros números pares
        for (int i = 0; i < 100; i++) {

            numeros[i] = (i + 1) * 2;

            // Sumamos cada número
            suma = suma + numeros[i];
        }

        // Mostramos los números del array
        System.out.println("Los 100 primeros números pares son:");

        for (int i = 0; i < 100; i++) {
            System.out.println(numeros[i] + " ");
        }

        // Mostramos la suma
        System.out.println("\nLa suma de los números pares es: " + suma);
    }
}
