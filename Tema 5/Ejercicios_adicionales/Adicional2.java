/*
Programa que lea números reales positivos, mientras no se introduzca un cero y muestre la suma y la media aritmética de los números introducidos.
*/

package Tema_5.Ejercicios_adicionales;


import java.util.Scanner;

public class Adicional2 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer los datos
        Scanner teclado = new Scanner(System.in);

        // Variables para guardar la suma y contar los números
        double suma = 0;
        int contador = 0;

        // Pedimos el primer número
        System.out.print("Introduce un número positivo (0 para terminar): ");
        double numero = teclado.nextDouble();

        // Repetimos mientras el número sea distinto de 0
        while (numero != 0) {

            // Comprobamos que el número sea positivo
            if (numero > 0) {

                // Sumamos el número
                suma = suma + numero;

                // Contamos los números introducidos
                contador++;

            } else {
                System.out.println("Introduce un número positivo.");
            }

            // Pedimos otro número
            System.out.print("Introduce otro número (0 para terminar): ");
            numero = teclado.nextDouble();
        }

        // Comprobamos que se hayan introducido números
        if (contador > 0) {

            // Calculamos la media
            double media = suma / contador;

            // Mostramos los resultados
            System.out.println("La suma es: " + suma);
            System.out.println("La media es: " + media);

        } else {
            System.out.println("No se han introducido números.");
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
