/*
Realizar una función que calcule (muestre en pantalla) volumen de un cilindro. 
Además hemos de pasarle a la función el radio y la altura.
*/


import java.util.Scanner;

public class Ejercicio4 {

    // Método que calcula y muestra el volumen del cilindro
    public static void volumenCilindro(double radio, double altura) {

        double volumen = Math.PI * radio * radio * altura;

        System.out.println("El volumen del cilindro es: " + volumen);
    }

    // Método principal
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Pedimos el radio y la altura
        System.out.print("Introduce el radio del cilindro: ");
        double radio = teclado.nextDouble();

        System.out.print("Introduce la altura del cilindro: ");
        double altura = teclado.nextDouble();

        // Llamamos al método
        volumenCilindro(radio, altura);

        teclado.close();
    }
}
