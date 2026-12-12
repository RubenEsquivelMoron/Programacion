/*
Que gestiona las notas de una clase de 20 alumnos de los cuales sabemos el
nombre y la nota. El programa debe ser capaz de:
a. Buscar un alumno.
b. Modificar su nota.
c. Realizar la media de todas las notas.
d. Realizar la media de las notas menores de 5.
e. Mostrar el alumno que mejores notas ha sacado.
f. Mostrar el alumno que peores notas ha sacado.
*/

package Tema_7;


import java.util.Scanner;

public class Ejercicio24 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] nombres = new String[20];
        double[] notas = new double[20];

        int opcion;
        int posicion;
        String nombre;

        // Introducir los datos de los 20 alumnos
        for (int i = 0; i < 20; i++) {

            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            nombres[i] = teclado.nextLine();

            System.out.print("Nota: ");
            notas[i] = teclado.nextDouble();
            teclado.nextLine();
        }

        do {

            System.out.println("\n--- MENU DE NOTAS ---");
            System.out.println("1. Buscar un alumno");
            System.out.println("2. Modificar su nota");
            System.out.println("3. Media de todas las notas");
            System.out.println("4. Media de las notas menores de 5");
            System.out.println("5. Alumno con mejor nota");
            System.out.println("6. Alumno con peor nota");
            System.out.println("7. Salir");

            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    // Buscar un alumno

                    System.out.print("Introduce el nombre: ");
                    nombre = teclado.nextLine();

                    posicion = buscar(nombres, nombre);

                    if (posicion != -1) {
                        System.out.println("Alumno: " + nombres[posicion]);
                        System.out.println("Nota: " + notas[posicion]);
                    } else {
                        System.out.println("Alumno no encontrado.");
                    }

                    break;

                case 2:
                    // Modificar la nota

                    System.out.print("Introduce el nombre: ");
                    nombre = teclado.nextLine();

                    posicion = buscar(nombres, nombre);

                    if (posicion != -1) {

                        System.out.print("Introduce la nueva nota: ");
                        notas[posicion] = teclado.nextDouble();
                        teclado.nextLine();

                        System.out.println("Nota modificada correctamente.");

                    } else {
                        System.out.println("Alumno no encontrado.");
                    }

                    break;

                case 3:
                    // Media de todas las notas

                    double suma = 0;

                    for (int i = 0; i < 20; i++) {
                        suma = suma + notas[i];
                    }

                    System.out.println("La media de la clase es: " + (suma / 20));

                    break;

                case 4:
                    // Media de las notas menores de 5

                    double sumaSuspensos = 0;
                    int contador = 0;

                    for (int i = 0; i < 20; i++) {

                        if (notas[i] < 5) {
                            sumaSuspensos = sumaSuspensos + notas[i];
                            contador++;
                        }
                    }

                    if (contador > 0) {
                        System.out.println("La media de los suspensos es: "
                                + (sumaSuspensos / contador));
                    } else {
                        System.out.println("No hay alumnos suspensos.");
                    }

                    break;

                case 5:
                    // Alumno con mejor nota

                    int mejor = 0;

                    for (int i = 1; i < 20; i++) {

                        if (notas[i] > notas[mejor]) {
                            mejor = i;
                        }
                    }

                    System.out.println("El alumno con mejor nota es: "
                            + nombres[mejor]);
                    System.out.println("Nota: " + notas[mejor]);

                    break;

                case 6:
                    // Alumno con peor nota

                    int peor = 0;

                    for (int i = 1; i < 20; i++) {

                        if (notas[i] < notas[peor]) {
                            peor = i;
                        }
                    }

                    System.out.println("El alumno con peor nota es: "
                            + nombres[peor]);
                    System.out.println("Nota: " + notas[peor]);

                    break;

                case 7:
                    System.out.println("Saliendo del programa.");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 7);

        teclado.close();
    }

    // Método para buscar un alumno
    public static int buscar(String[] nombres, String nombre) {

        for (int i = 0; i < 20; i++) {

            if (nombres[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }

        return -1;
    }
}
