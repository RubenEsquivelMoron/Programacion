/*
Realiza el ejercicio de la diapositiva 7 de la presentación del tema: Este ejemplo crea un programa 
para que realice una suma de primer grado. 
El programa genera aleatoriamente dos números enteros de un dígito número1 y número2 y muestra una pregunta como "¿Qué es 7 + 9?" Al estudiante.  
Después de que el estudiante escribe la respuesta, el programa muestra un mensaje para indicar si la respuesta es verdadera o falsa. 

*/

import java.util.Scanner;
import java.util.Random;

public class ppt1 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Random aleatorio = new Random();

        // Generar dos números aleatorios de un dígito
        int numero1 = aleatorio.nextInt(10);
        int numero2 = aleatorio.nextInt(10);

        // Mostrar la pregunta
        System.out.print("¿Cuánto es " + numero1 + " + " + numero2 + "? ");

        // Leer la respuesta del estudiante
        int respuesta = teclado.nextInt();

        // Comprobar si la respuesta es correcta
        if (respuesta == numero1 + numero2) {
            System.out.println("¡Correcto!");
        } else {
            System.out.println("Incorrecto. La respuesta correcta es "
                    + (numero1 + numero2));
        }

        teclado.close();
    }
}