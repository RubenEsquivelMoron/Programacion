/*
Crear un programa que permita almacenar las notas de un alumno en diferentes asignaturas mediante un array. 
Debe permitir introducir las notas, calcular la media, mostrar la nota máxima y mínima e indicar si el alumno ha aprobado.
*/

package Proyecto;


import java.util.Scanner;

public class Proyecto_Ruben {

    // Creamos el Scanner
    static Scanner sc = new Scanner(System.in);

    // Creamos el array para guardar las 5 notas
    static double[] notas = new double[5];

    // Variable para comprobar si se han introducido las notas
    static boolean notasIntroducidas = false;


    // Introducir las notas
    public static void introducirNotas() {

        for (int i = 0; i < notas.length; i++) {

            System.out.print("Introduce la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();

        }

        notasIntroducidas = true;

        System.out.println("Notas guardadas correctamente.");
    }


    // Calcular la media
    public static void calcularMedia() {

        if (notasIntroducidas) {

            double suma = 0;

            for (int i = 0; i < notas.length; i++) {
                suma = suma + notas[i];
            }

            double media = suma / notas.length;

            System.out.println("La media es: " + media);

        } else {

            System.out.println("ERROR: Primero debes introducir las notas.");

        }
    }


    // Mostrar la nota maxima
    public static void mostrarMaxima() {

        if (notasIntroducidas) {

            double maxima = notas[0];

            for (int i = 1; i < notas.length; i++) {

                if (notas[i] > maxima) {
                    maxima = notas[i];
                }

            }

            System.out.println("La nota maxima es: " + maxima);

        } else {

            System.out.println("ERROR: Primero debes introducir las notas.");

        }
    }


    // Mostrar la nota minima
    public static void mostrarMinima() {

        if (notasIntroducidas) {

            double minima = notas[0];

            for (int i = 1; i < notas.length; i++) {

                if (notas[i] < minima) {
                    minima = notas[i];
                }

            }

            System.out.println("La nota minima es: " + minima);

        } else {

            System.out.println("ERROR: Primero debes introducir las notas.");

        }
    }


    // Comprobar si el alumno ha aprobado
    public static void comprobarAprobado() {

        if (notasIntroducidas) {

            double suma = 0;

            for (int i = 0; i < notas.length; i++) {
                suma = suma + notas[i];
            }

            double media = suma / notas.length;

            if (media >= 5) {

                System.out.println("El alumno ha aprobado.");

            } else {

                System.out.println("El alumno ha suspendido.");

            }

        } else {

            System.out.println("ERROR: Primero debes introducir las notas.");

        }
    }


    // Mostrar todas las notas
    public static void mostrarNotas() {

        if (notasIntroducidas) {

            System.out.println("\nNotas del alumno:");

            for (int i = 0; i < notas.length; i++) {

                System.out.println("Asignatura " + (i + 1) + ": " + notas[i]);

            }

        } else {

            System.out.println("ERROR: Primero debes introducir las notas.");

        }
    }


    // Metodo principal
    public static void main(String[] args) {

        int opcion;

        // Repetimos el menu hasta elegir salir
        do {

            System.out.println("\n===== MENU DE NOTAS =====");
            System.out.println("1. Introducir notas");
            System.out.println("2. Calcular media");
            System.out.println("3. Mostrar nota maxima");
            System.out.println("4. Mostrar nota minima");
            System.out.println("5. Comprobar si ha aprobado");
            System.out.println("6. Mostrar todas las notas");
            System.out.println("7. Salir");

            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            // Segun la opcion llamamos a un metodo
            switch (opcion) {

                case 1:
                    introducirNotas();
                    break;

                case 2:
                    calcularMedia();
                    break;

                case 3:
                    mostrarMaxima();
                    break;

                case 4:
                    mostrarMinima();
                    break;

                case 5:
                    comprobarAprobado();
                    break;

                case 6:
                    mostrarNotas();
                    break;

                case 7:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (opcion != 7);

        // Cerramos el Scanner
        sc.close();
    }
}
