/*
El cifrado del cesar: Lea una cadena y la encripte sumando 3 al código ASCII de
cada carácter. Mostrar por pantalla. Crea un método para encriptar y otro para
desencriptar.
*/

package Tema_7;

import java.util.Scanner;

public class Ejercicio19 {

    // Método para encriptar
    public static String encriptar(String cadena) {
        String resultado = "";

        for (int i = 0; i < cadena.length(); i++) {
            char letra = cadena.charAt(i);
            letra = (char) (letra + 3);
            resultado = resultado + letra;
        }

        return resultado;
    }

    // Método para desencriptar
    public static String desencriptar(String cadena) {
        String resultado = "";

        for (int i = 0; i < cadena.length(); i++) {
            char letra = cadena.charAt(i);
            letra = (char) (letra - 3);
            resultado = resultado + letra;
        }

        return resultado;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String texto;
        String textoEncriptado;
        String textoDesencriptado;

        // Leer la cadena
        System.out.print("Introduce una frase: ");
        texto = teclado.nextLine();

        // Encriptar
        textoEncriptado = encriptar(texto);
        System.out.println("Texto encriptado: " + textoEncriptado);

        // Desencriptar
        textoDesencriptado = desencriptar(textoEncriptado);
        System.out.println("Texto desencriptado: " + textoDesencriptado);

        teclado.close();
    }
}