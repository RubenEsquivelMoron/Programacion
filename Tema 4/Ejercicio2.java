/*
Realiza un programa para rellenar una quiniela al azar, el programa muestra un 1, una X o un 2 
pero, haciendo que la probabilidad de que salga un 1 sea de 50%, la probabilidad de que salga X sea de 30% y 
la probabilidad de que salga 2 sea de 20%.
*/

package Tema_4;


import java.util.Random;

public class Ejercicio2 {
    public static void main(String[] args) {

        Random aleatorio = new Random();

        // Generar un número aleatorio entre 1 y 100
        int numero = aleatorio.nextInt(100) + 1;

        // Comprobar el resultado según la probabilidad
        if (numero <= 50) {
            System.out.println("Resultado: 1");
        } else if (numero <= 80) {
            System.out.println("Resultado: X");
        } else {
            System.out.println("Resultado: 2");
        }

    }
}
