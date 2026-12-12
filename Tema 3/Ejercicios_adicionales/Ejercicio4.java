/*
Realiza un programa que diga si un número entero positivo introducido por teclado es capicúa. 
Se permiten números de hasta 5 cifras.
PD: se sugiere usar un bucle while para extraer los dígitos. Si un número entero lo dividimos 
entre 10, obtendremos un número sin el último dígito ( 175 / 10 == 17). Por otro lado, si 
calculamos el resto de la división entera de un número, obtenemos el último dígito ( 175 % 10 == 5)

*/

package Ejercicios_adicionales;


import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir un número entero positivo
        System.out.print("Introduce un número entero positivo de hasta 5 cifras: ");
        int numero = teclado.nextInt();

        int original = numero;
        int invertido = 0;
        int digito;

        // Comprobar que el número es positivo y tiene hasta 5 cifras
        if (numero > 0 && numero <= 99999) {

            // Invertir el número
            while (numero > 0) {

                digito = numero % 10;
                invertido = invertido * 10 + digito;
                numero = numero / 10;

            }

            // Comprobar si es capicúa
            if (original == invertido) {
                System.out.println("El número " + original + " es capicúa.");
            } else {
                System.out.println("El número " + original + " no es capicúa.");
            }

        } else {
            System.out.println("El número introducido no es válido.");
        }

        teclado.close();
    }
}
