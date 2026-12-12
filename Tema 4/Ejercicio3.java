/*
Realiza un programa que escriba por pantalla una palabra formada por 5 caracteres 
alfabéticos aleatorios en mayúsculas y esos mismos en minúsculas. 
*/


package Tema_4;


import java.util.Random;

public class Ejercicio3 {
    public static void main(String[] args) {

        Random aleatorio = new Random();

        // Generar cinco letras aleatorias
        char letra1 = (char) (aleatorio.nextInt(26) + 'A');
        char letra2 = (char) (aleatorio.nextInt(26) + 'A');
        char letra3 = (char) (aleatorio.nextInt(26) + 'A');
        char letra4 = (char) (aleatorio.nextInt(26) + 'A');
        char letra5 = (char) (aleatorio.nextInt(26) + 'A');

        // Formar la palabra en mayúsculas
        String mayusculas = "" + letra1 + letra2 + letra3 + letra4 + letra5;

        // Formar la palabra en minúsculas
        String minusculas = mayusculas.toLowerCase();

        // Mostrar las palabras
        System.out.println("Palabra en mayúsculas: " + mayusculas);
        System.out.println("Palabra en minúsculas: " + minusculas);

    }
}
