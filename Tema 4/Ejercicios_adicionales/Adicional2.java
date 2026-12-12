/*
Escribe un programa que lea un número por teclado con un mínimo de 2 dígitos y un máximo de 7. 
Se introducirá dicho número en una cadena (String). 
Debemos asegurarnos que el número está compuesto exclusivamente por dígitos y que la longitud esté comprendida entre 2 y 7.
*/

package Tema_4.Ejercicios_adicionales;


import java.util.Scanner;

public class Adicional2 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir un número por teclado
        System.out.print("Introduce un número: ");
        String numero = teclado.nextLine();

        // Comprobar la longitud y que solo tenga dígitos
        if (numero.length() >= 2 && numero.length() <= 7
                && numero.matches("[0-9]+")) {

            System.out.println("El número es correcto.");

        } else {

            System.out.println("El número no es correcto.");

        }

        teclado.close();
    }
}
