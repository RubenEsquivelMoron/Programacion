/*
Rectángulo de asteriscos. Pide al usuario el número de filas y columnas y dibuja un rectángulo de asteriscos. Por ejemplo, para 3 filas y 5 columnas:
*****
*****
*****
*/

package Tema_5;


import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer los datos
        Scanner teclado = new Scanner(System.in);

        // Pedimos el número de filas
        System.out.print("Introduce el número de filas: ");
        int filas = teclado.nextInt();

        // Pedimos el número de columnas
        System.out.print("Introduce el número de columnas: ");
        int columnas = teclado.nextInt();

        // Bucle externo: controla las filas
        for (int i = 1; i <= filas; i++) {

            // Bucle interno: imprime los asteriscos de cada fila
            for (int j = 1; j <= columnas; j++) {
                System.out.print("*");
            }

            // Saltamos a la siguiente línea
            System.out.println();
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
