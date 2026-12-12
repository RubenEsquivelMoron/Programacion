/*
Si disponemos de los 2 vectores del ejercicio anterior, calcula y muestra por pantalla
el empleado que más gana y el que menos gana.
*/

package Tema_7;

import java.util.Scanner;

public class Ejercicio22 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] nombres = new String[30];
        int[] horas = new int[30];

        // Introducir los datos de los empleados
        for (int i = 0; i < 30; i++) {

            System.out.print("Introduce el nombre del empleado " + (i + 1) + ": ");
            nombres[i] = teclado.nextLine();

            System.out.print("Introduce las horas trabajadas: ");
            horas[i] = teclado.nextInt();
            teclado.nextLine();
        }

        // Suponer que el primer empleado es el que más y menos gana
        int mayor = 0;
        int menor = 0;

        // Buscar el empleado que más y menos gana
        for (int i = 1; i < 30; i++) {

            if (horas[i] > horas[mayor]) {
                mayor = i;
            }

            if (horas[i] < horas[menor]) {
                menor = i;
            }
        }

        // Mostrar los resultados
        System.out.println("\nEMPLEADO QUE MÁS GANA:");
        System.out.println("Nombre: " + nombres[mayor]);
        System.out.println("Sueldo: " + (horas[mayor] * 20) + " euros");

        System.out.println("\nEMPLEADO QUE MENOS GANA:");
        System.out.println("Nombre: " + nombres[menor]);
        System.out.println("Sueldo: " + (horas[menor] * 20) + " euros");

        teclado.close();
    }
}