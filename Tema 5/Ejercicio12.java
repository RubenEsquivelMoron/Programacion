/*
Cuadrado numérico. Pide un número N y muestra un cuadrado de N filas y N columnas con números del 1 al N en cada fila.
Para N=4:
1234
1234
1234
1234
*/

package Tema_5;


import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer los datos
        Scanner teclado = new Scanner(System.in);

        // Pedimos el número N al usuario
        System.out.print("Introduce un número: ");
        int n = teclado.nextInt();

        // Bucle externo: controla las filas
        for (int i = 1; i <= n; i++) {

            // Bucle interno: imprime los números del 1 al N
            for (int j = 1; j <= n; j++) {
                System.out.print(j);
            }

            // Saltamos a la siguiente línea
            System.out.println();
        }

        // Cerramos el Scanner
        teclado.close();
    }
}
