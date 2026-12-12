/*
.Escribe un programa que imprima esta escalera de números (bucles anidados): 
    1
   21
  321
 4321
*/

package Tema_5;


public class Ejercicio5 {
    public static void main(String[] args) {

        // Bucle externo: controla las 4 filas
        for (int i = 1; i <= 4; i++) {

            // Imprime los espacios antes de los números
            for (int espacios = 4; espacios > i; espacios--) {
                System.out.print(" ");
            }

            // Imprime los números en orden descendente
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }

            // Salta a la siguiente línea
            System.out.println();
        }
    }
}
