/*
Introduce 5 notas desde teclado y muestra para cada nota, la nota redondeada 
con un decimal al alza, a la baja, la nota truncada en las unidades y al final muestra 
la media e indica el máximo y mínimo.
*/


package Tema_4.Ejercicios_adicionales;


import java.util.Scanner;

public class Adicional1 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double nota1, nota2, nota3, nota4, nota5;
        double suma, media;
        double maximo, minimo;

        // Introducir las cinco notas
        System.out.print("Introduce la primera nota: ");
        nota1 = teclado.nextDouble();

        System.out.print("Introduce la segunda nota: ");
        nota2 = teclado.nextDouble();

        System.out.print("Introduce la tercera nota: ");
        nota3 = teclado.nextDouble();

        System.out.print("Introduce la cuarta nota: ");
        nota4 = teclado.nextDouble();

        System.out.print("Introduce la quinta nota: ");
        nota5 = teclado.nextDouble();

        // Mostrar los resultados de la primera nota
        System.out.println("Primera nota:");
        System.out.println("Al alza: " + Math.ceil(nota1 * 10) / 10);
        System.out.println("A la baja: " + Math.floor(nota1 * 10) / 10);
        System.out.println("Truncada: " + (int) nota1);

        // Mostrar los resultados de la segunda nota
        System.out.println("Segunda nota:");
        System.out.println("Al alza: " + Math.ceil(nota2 * 10) / 10);
        System.out.println("A la baja: " + Math.floor(nota2 * 10) / 10);
        System.out.println("Truncada: " + (int) nota2);

        // Mostrar los resultados de la tercera nota
        System.out.println("Tercera nota:");
        System.out.println("Al alza: " + Math.ceil(nota3 * 10) / 10);
        System.out.println("A la baja: " + Math.floor(nota3 * 10) / 10);
        System.out.println("Truncada: " + (int) nota3);

        // Mostrar los resultados de la cuarta nota
        System.out.println("Cuarta nota:");
        System.out.println("Al alza: " + Math.ceil(nota4 * 10) / 10);
        System.out.println("A la baja: " + Math.floor(nota4 * 10) / 10);
        System.out.println("Truncada: " + (int) nota4);

        // Mostrar los resultados de la quinta nota
        System.out.println("Quinta nota:");
        System.out.println("Al alza: " + Math.ceil(nota5 * 10) / 10);
        System.out.println("A la baja: " + Math.floor(nota5 * 10) / 10);
        System.out.println("Truncada: " + (int) nota5);

        // Calcular la media
        suma = nota1 + nota2 + nota3 + nota4 + nota5;
        media = suma / 5;

        // Calcular la nota máxima
        maximo = Math.max(nota1, Math.max(nota2,
                 Math.max(nota3, Math.max(nota4, nota5))));

        // Calcular la nota mínima
        minimo = Math.min(nota1, Math.min(nota2,
                 Math.min(nota3, Math.min(nota4, nota5))));

        // Mostrar resultados finales
        System.out.println("----------------------");
        System.out.println("La media es: " + media);
        System.out.println("La nota máxima es: " + maximo);
        System.out.println("La nota mínima es: " + minimo);

        teclado.close();
    }
}
