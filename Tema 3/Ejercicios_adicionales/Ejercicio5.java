/*
Calcula la nota de un trimestre de la asignatura Programación. El programa pedirá las dos notas que ha sacado el 
alumno en los dos primeros controles. Si la media de los dos controles da un número 
mayor o igual a 5, el alumno está aprobado y se mostrará la media. En caso de que la media sea 
un número menor que 5, el alumno habrá tenido que hacer el examen de recuperación que se 
califica como apto o no apto, por tanto se debe preguntar al usuario ¿Cuál ha sido el 
resultado de la recuperación? (apto/no apto). Si el resultado de la recuperación es apto, 
la nota será un 5; en caso contrario, se mantiene la nota media anterior.
*/

package Ejercicios_adicionales;


import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double nota1, nota2, media;
        String recuperacion;

        // Pedir las notas de los dos controles
        System.out.print("Introduce la nota del primer control: ");
        nota1 = teclado.nextDouble();

        System.out.print("Introduce la nota del segundo control: ");
        nota2 = teclado.nextDouble();

        // Calcular la media
        media = (nota1 + nota2) / 2;

        // Comprobar si está aprobado
        if (media >= 5) {

            System.out.println("Estás aprobado.");
            System.out.println("Tu nota es: " + media);

        } else {

            System.out.print("¿Cuál ha sido el resultado de la recuperación? (apto/no apto): ");
            recuperacion = teclado.next();

            if (recuperacion.equalsIgnoreCase("apto")) {

                System.out.println("Has aprobado la recuperación.");
                System.out.println("Tu nota final es: 5");

            } else if (recuperacion.equalsIgnoreCase("no apto")) {

                System.out.println("No has aprobado la recuperación.");
                System.out.println("Tu nota final es: " + media);

            } else {

                System.out.println("Resultado de recuperación no válido.");

            }
        }

        teclado.close();
    }
}

