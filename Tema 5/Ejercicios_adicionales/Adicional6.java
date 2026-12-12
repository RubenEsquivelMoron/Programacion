/*
Calcula los números primos entre M y N. Siendo M y N  números introducidos por el usuario.
Un número P es primo si sus únicos divisores son el propio número P y 1, es decir, la suma de sus divisores son P+1.
*/

package Tema_5.Ejercicios_adicionales;


import java.util.Scanner;

public class Adicional6 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer los datos
        Scanner teclado = new Scanner(System.in);

        // Pedimos los dos números
        System.out.print("Introduce el número M: ");
        int m = teclado.nextInt();

        System.out.print("Introduce el número N: ");
        int n = teclado.nextInt();

        // Comprobamos que M sea menor o igual que N
        if (m > n) {
            System.out.println("M debe ser menor o igual que N.");
        } else {

            // Recorremos todos los números entre M y N
            for (int i = m; i <= n; i++) {

                // Suponemos que el número es primo
                boolean primo = true;

                // Los números menores que 2 no son primos
                if (i < 2) {
                    primo = false;
                }

                // Comprobamos si tiene algún divisor
                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        primo = false;
                        break;
                    }
                }

                // Si es primo, lo mostramos
                if (primo) {
                    System.out.println(i);
                }
            }
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
