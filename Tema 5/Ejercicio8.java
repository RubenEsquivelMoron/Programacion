/*
Escribe un programa que sume números enteros introducidos por el usuario hasta que escriba 0. Muestra la suma final.
*/

package Tema_5;


import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {

        // Creamos el Scanner para leer los datos
        Scanner teclado = new Scanner(System.in);

        // Variable para guardar la suma
        int suma = 0;

        // Pedimos el primer número
        System.out.print("Introduce un número (0 para terminar): ");
        int numero = teclado.nextInt();

        // Repetimos mientras el número sea distinto de 0
        while (numero != 0) {

            // Sumamos el número introducido
            suma = suma + numero;

            // Pedimos otro número
            System.out.print("Introduce otro número (0 para terminar): ");
            numero = teclado.nextInt();
        }

        // Mostramos la suma final
        System.out.println("La suma total es: " + suma);

        // Cerramos el Scanner
        teclado.close();
    }
}
