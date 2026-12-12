/*
Realiza un programa que acepte tres números desde teclado y los muestre ordenados de menor a mayor. 
*/


package Ejercicios_diapositiva_14;


import java.util.Scanner;

public class ej4 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir los tres números
        System.out.print("Introduce el primer número: ");
        int numero1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int numero2 = teclado.nextInt();

        System.out.print("Introduce el tercer número: ");
        int numero3 = teclado.nextInt();

        // Ordenar los números de menor a mayor
        int menor, medio, mayor;

        if (numero1 <= numero2 && numero1 <= numero3) {
            menor = numero1;

            if (numero2 <= numero3) {
                medio = numero2;
                mayor = numero3;
            } else {
                medio = numero3;
                mayor = numero2;
            }

        } else if (numero2 <= numero1 && numero2 <= numero3) {
            menor = numero2;

            if (numero1 <= numero3) {
                medio = numero1;
                mayor = numero3;
            } else {
                medio = numero3;
                mayor = numero1;
            }

        } else {
            menor = numero3;

            if (numero1 <= numero2) {
                medio = numero1;
                mayor = numero2;
            } else {
                medio = numero2;
                mayor = numero1;
            }
        }

        // Mostrar los números ordenados
        System.out.println("Números ordenados de menor a mayor:");
        System.out.println(menor + " - " + medio + " - " + mayor);

        teclado.close();
    }
}

