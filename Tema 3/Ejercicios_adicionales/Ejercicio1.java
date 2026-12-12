/*
Escribe un programa que pida por teclado un día de la semana y que diga qué asignatura toca a primera hora ese día.
*/


package Ejercicios_adicionales;


import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir el día de la semana
        System.out.print("Introduce un día de la semana: ");
        String dia = teclado.nextLine().toLowerCase();

        // Comprobar el día y mostrar la asignatura
        if (dia.equals("lunes")) {
            System.out.println("A primera hora toca Lenguaje.");

        } else if (dia.equals("martes")) {
            System.out.println("A primera hora toca Base de Datos.");

        } else if (dia.equals("miercoles") || dia.equals("miércoles")) {
            System.out.println("A primera hora toca Sistemas.");

        } else if (dia.equals("jueves")) {
            System.out.println("A primera hora toca Programación.");

        } else if (dia.equals("viernes")) {
            System.out.println("A primera hora toca Entornos.");

        } else {
            System.out.println("El día introducido no es válido.");
        }

        teclado.close();
    }
}
