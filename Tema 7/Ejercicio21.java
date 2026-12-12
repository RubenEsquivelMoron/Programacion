/*
Un vector de 30 elementos contiene los nombres de 30 empleados y otro de
similares características las horas trabajadas por cada uno de ellos. Si la hora se
paga a 20 €., calcular e imprimir lo que cobrará cada uno de ellos.
*/

package Tema_7;

import java.util.Scanner;

public class Ejercicio21 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] nombres = new String[30];
        int[] horas = new int[30];

        double sueldo;

        // Introducir los datos de los 30 empleados
        for (int i = 0; i < 30; i++) {

            System.out.print("Introduce el nombre del empleado " + (i + 1) + ": ");
            nombres[i] = teclado.nextLine();

            System.out.print("Introduce las horas trabajadas: ");
            horas[i] = teclado.nextInt();

            teclado.nextLine();
        }

        // Calcular e imprimir los sueldos
        System.out.println("\nSUELDO DE LOS EMPLEADOS");

        for (int i = 0; i < 30; i++) {

            sueldo = horas[i] * 20;

            System.out.println(nombres[i] + " cobrará " + sueldo + " euros.");
        }

        teclado.close();
    }
}