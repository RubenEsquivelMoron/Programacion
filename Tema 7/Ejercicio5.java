/*
Escribe un programa que rellene un array con los números primos comprendidos
entre 1 y 100 y los muestre en pantalla en orden ascendente. Crea un método que
indique si un número entero es primo o no lo es.
*/

package Tema_7;

public class Ejercicio5 {

    public static boolean esPrimo(int num) {

        if (num <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] primos = new int[100];
        int contador = 0;

        for (int i = 1; i <= 100; i++) {
            if (esPrimo(i)) {
                primos[contador] = i;
                contador++;
            }
        }

        for (int i = 0; i < contador; i++) {
            System.out.println(primos[i]);
        }
    }
}