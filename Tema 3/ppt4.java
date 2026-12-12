/*
Programa solicita primero al usuario que introduzca un año como un valor int y compruebe si es un año bisiesto.
*/


import java.util.Scanner;

public class ppt4 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir el año al usuario
        System.out.print("Introduce un año: ");
        int anio = teclado.nextInt();

        // Comprobar si el año es bisiesto
        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
            System.out.println("El año " + anio + " es bisiesto.");
        } else {
            System.out.println("El año " + anio + " no es bisiesto.");
        }

        teclado.close();
    }
}
