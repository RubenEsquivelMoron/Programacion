/*
Escribe un programa que convierta una nota numérica (double nota) en su calificación textual usando if/else if: 
>= 9 → “Sobresaliente” 
>= 7 → “Notable” 
== 6 → “Bien” 
>= 5 → “Aprobado” 
>= 0 → “Suspenso” 

Cualquier otro valor (negativo o mayor que 10) → “Nota inválida”

*/

package Tema_5;


import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce tu nota: ");
        double nota = teclado.nextDouble();

        if (nota >= 9) {
            System.out.println("Sobresaliente");
        } else if (nota >= 7) {
            System.out.println("Notable");
        } else if (nota == 6) {
            System.out.println("Bien");
        } else if (nota >= 5) {
            System.out.println("Aprobado");
        } else if (nota >= 0) {
            System.out.println("Suspenso");
        } else {
            System.out.println("Nota no válida");
        }

        teclado.close();
    }
}
