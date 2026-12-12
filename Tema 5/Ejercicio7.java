/*
Escribe un programa que imprima todos los números primos del 1 al 50, cada uno en su línea.
*/

package Tema_5;


public class Ejercicio7 {
    public static void main(String[] args) {

        // Bucle externo: recorre los números del 2 al 50
        for (int i = 2; i <= 50; i++) {

            // Suponemos que el número es primo
            boolean primo = true;

            // Comprueba si tiene algún divisor
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    primo = false;
                    break;
                }
            }

            // Si es primo, lo imprime
            if (primo) {
                System.out.println(i);
            }
        }
    }
}
