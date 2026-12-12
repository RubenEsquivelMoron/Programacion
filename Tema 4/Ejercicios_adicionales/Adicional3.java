/*
Escribe un programa que lea el nombre y dos apellidos y nos almacene en cadenas separadas el nombre, el primer apellido y el segundo apellido. 
*/


package Tema_4.Ejercicios_adicionales;


import java.util.Scanner;

public class Adicional3 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir el nombre y los dos apellidos
        System.out.print("Introduce tu nombre y tus dos apellidos: ");
        String datos = teclado.nextLine();

        // Buscar los espacios
        int espacio1 = datos.indexOf(" ");
        int espacio2 = datos.indexOf(" ", espacio1 + 1);

        // Separar el nombre y los apellidos
        String nombre = datos.substring(0, espacio1);
        String apellido1 = datos.substring(espacio1 + 1, espacio2);
        String apellido2 = datos.substring(espacio2 + 1);

        // Mostrar los resultados
        System.out.println("Nombre: " + nombre);
        System.out.println("Primer apellido: " + apellido1);
        System.out.println("Segundo apellido: " + apellido2);

        teclado.close();
    }
}
