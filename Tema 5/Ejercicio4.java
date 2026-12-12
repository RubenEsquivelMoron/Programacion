/*
Escribe un programa que imprima esta escalera de números (bucles anidados): 
1 
1 2 
1 2 3 
1 2 3 4 
Pista: bucle exterior del 1 al 4 (las filas) y bucle interior que imprime del 1 al número de fila, con print para no saltar de línea y un println() vacío al final de cada fila.
*/

package Tema_5;


public class Ejercicio4 {
    public static void main(String[] args) {

        // Bucle externo: controla las filas de la escalera (del 1 al 4)
        for (int i = 1; i <= 4; i++) {

            // Bucle interno: imprime los números desde 1 hasta el valor de i
            for (int j = 1; j <= i; j++) {

                // Imprime el número en la misma línea, dejando un espacio
                System.out.print(j + " ");
            }

            // Salta a la siguiente línea cuando termina cada fila
            System.out.println();
        }

    }
}
