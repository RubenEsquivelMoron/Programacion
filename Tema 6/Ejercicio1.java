/*
Crea una biblioteca de funciones matemáticas que contenga las siguientes
funciones. Recuerda que puedes usar unas dentro de otras si es necesario. 
Se deberá realizar un menú para poder ejecutarlas.

- esCapicua: Devuelve verdadero si el número que se pasa 
  como parámetro es capicúa y falso en caso contrario.
- potencia: Dada una base y un exponente devuelve la potencia.
- digitos: Cuenta el número de dígitos de un número entero.
- voltea: Le da la vuelta a un número.
- quitaPorDetras: Le quita a un número n dígitos por detrás (por la derecha).
- pegaPorDelante: Añade un dígito a un número por delante.
*/


import java.util.Scanner;

public class Ejercicio1 {

    // Método 1: Comprueba si un número es capicúa
    public static boolean esCapicua(int num) {
        return num == voltea(num);
    }

    // Método 2: Calcula una potencia
    public static int potencia(int base, int exponente) {
        int resultado = 1;

        for (int i = 0; i < exponente; i++) {
            resultado = resultado * base;
        }

        return resultado;
    }

    // Método 3: Cuenta los dígitos de un número
    public static int digitos(int num) {
        num = Math.abs(num);
        int contador = 0;

        if (num == 0) {
            return 1;
        }

        while (num > 0) {
            num = num / 10;
            contador++;
        }

        return contador;
    }

    // Método 4: Da la vuelta a un número
    public static int voltea(int num) {
        int resultado = 0;
        int signo = 1;

        if (num < 0) {
            signo = -1;
            num = -num;
        }

        while (num > 0) {
            resultado = resultado * 10 + num % 10;
            num = num / 10;
        }

        return resultado * signo;
    }

    // Método 5: Quita n dígitos por detrás
    public static int quitaPorDetras(int num, int n) {
        for (int i = 0; i < n; i++) {
            num = num / 10;
        }

        return num;
    }

    // Método 6: Pega un dígito por delante
    public static int pegaPorDelante(int num, int digito) {
        return digito * potencia(10, digitos(num)) + num;
    }

    // Método principal
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== BIBLIOTECA MATEMÁTICA =====");
            System.out.println("1. Comprobar si es capicúa");
            System.out.println("2. Calcular una potencia");
            System.out.println("3. Contar dígitos");
            System.out.println("4. Voltear un número");
            System.out.println("5. Quitar dígitos por detrás");
            System.out.println("6. Pegar un dígito por delante");
            System.out.println("0. Salir");

            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Introduce un número: ");
                    int num1 = teclado.nextInt();

                    System.out.println("¿Es capicúa? " + esCapicua(num1));
                    break;

                case 2:
                    System.out.print("Introduce la base: ");
                    int base = teclado.nextInt();

                    System.out.print("Introduce el exponente: ");
                    int exponente = teclado.nextInt();

                    if (exponente >= 0) {
                        System.out.println("Resultado: " + potencia(base, exponente));
                    } else {
                        System.out.println("El exponente debe ser positivo o cero.");
                    }
                    break;

                case 3:
                    System.out.print("Introduce un número: ");
                    int num2 = teclado.nextInt();

                    System.out.println("Número de dígitos: " + digitos(num2));
                    break;

                case 4:
                    System.out.print("Introduce un número: ");
                    int num3 = teclado.nextInt();

                    System.out.println("Número al revés: " + voltea(num3));
                    break;

                case 5:
                    System.out.print("Introduce un número: ");
                    int num4 = teclado.nextInt();

                    System.out.print("¿Cuántos dígitos quieres quitar?: ");
                    int n = teclado.nextInt();

                    if (n >= 0) {
                        System.out.println("Resultado: " + quitaPorDetras(num4, n));
                    } else {
                        System.out.println("La cantidad no puede ser negativa.");
                    }
                    break;

                case 6:
                    System.out.print("Introduce un número: ");
                    int num5 = teclado.nextInt();

                    System.out.print("Introduce el dígito que quieres pegar: ");
                    int digito = teclado.nextInt();

                    if (digito >= 0 && digito <= 9) {
                        System.out.println("Resultado: " + pegaPorDelante(num5, digito));
                    } else {
                        System.out.println("Debes introducir un dígito entre 0 y 9.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 0);

        teclado.close();
    }
}
