/*
Módulo al que se le pasa un número entero y devuelve el número de divisores primos que tiene.
*/

import java.util.Scanner;


public class Ejercicio5 {

    // Método que cuenta los divisores primos de un número
    public static int divisoresPrimos(int num) {

        int contador = 0;

        for (int i = 2; i <= num; i++) {

            // Comprobamos si i es divisor de num
            if (num % i == 0) {

                boolean primo = true;

                // Comprobamos si i es primo
                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        primo = false;
                    }
                }

                if (primo) {
                    contador++;
                }
            }
        }

        return contador;
    }

    // Método principal
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un número entero: ");
        int num = teclado.nextInt();

        int resultado = divisoresPrimos(num);

        System.out.println("Tiene " + resultado + " divisores primos.");

        teclado.close();
    }
}
