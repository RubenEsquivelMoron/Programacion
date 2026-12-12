/*
Matriz de números. Pide el número de filas y columnas y muestra una matriz en la que cada posición contenga el número de su fila 
multiplicado por el número de su columna. 
*/

package Tema_5;


import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer los datos
        Scanner teclado = new Scanner(System.in);

        // Pedimos el número de filas
        System.out.print("Introduce el número de filas: ");
        int filas = teclado.nextInt();

        // Pedimos el número de columnas
        System.out.print("Introduce el número de columnas: ");
        int columnas = teclado.nextInt();

        // Bucle externo: recorre las filas
        for (int i = 1; i <= filas; i++) {

            // Bucle interno: recorre las columnas
            for (int j = 1; j <= columnas; j++) {

                // Multiplicamos la fila por la columna
                System.out.print((i * j) + "\t");
            }

            // Saltamos a la siguiente fila
            System.out.println();
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
