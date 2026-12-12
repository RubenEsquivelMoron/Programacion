/*
Escribe un programa que sea capaz de insertar un dígito dentro de un número 
indicando la posición. El nuevo dígito se colocará en la posición indicada y el resto de dígitos se desplazará hacia la derecha. 
Las posiciones se cuentan de izquierda a derecha empezando por el 1. Suponemos que el 
usuario introduce correctamente los datos. Se recomienda usar long en lugar de int ya que el primero admite números más largos. 
*/

package Tema_4.Ejercicios_PPT;


import java.util.Scanner;

public class ppt2 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedir el número
        System.out.print("Por favor, introduzca un número entero positivo: ");
        long numero = teclado.nextLong();

        // Pedir la posición
        System.out.print("Introduzca la posición donde quiere insertar: ");
        int posicion = teclado.nextInt();

        // Pedir el dígito
        System.out.print("Introduzca el dígito que quiere insertar: ");
        int digito = teclado.nextInt();

        // Convertir el número a texto
        String numeroTexto = String.valueOf(numero);

        // Separar el número en dos partes
        String parte1 = numeroTexto.substring(0, posicion - 1);
        String parte2 = numeroTexto.substring(posicion - 1);

        // Insertar el dígito
        String resultado = parte1 + digito + parte2;

        // Mostrar el resultado
        System.out.println("El número resultante es " + resultado);

        teclado.close();
    }
}
