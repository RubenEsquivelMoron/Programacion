/*
Realizar un programa que lea fechas validas por teclado y calcule el día de la semana que corresponde a esa fecha. Para ello creará las siguientes funciones:
 ·     int LeeDiaValido(int a, int m): Lee por teclado una día válido (dado un año y un mes)
.     int LeeMesValido(): Lee por teclado una mes válidoo
.     int LeeAñoValido(): Lee por teclado una año válido (desde 1583 en adelante)
·     int DiaSemana(d, m, a): Devuelve el  día de la semana que corresponde a la fecha. Será un valor entre 1 y 7
·     String DiaEnLetra(nDia): Devuelve la cadena que corresponde al nombre de un día que viene identificado por un número calculado con la función anterior.
Para solucionar el problema se tendrá en cuenta que la expresión que devuelve el día de la semana es:
   n = (700 + (26 * a -2) / 10 + dia + b + b / 4 + c / 4 - 2 * c) % 7

 Siendo:     

Para enero y febrero
a = mes + 10
b = (año - 1) % 100
c = (año - 1) / 100

Para el resto de los meses
a = mes – 2
b = año % 100
c = año / 100

El valor de n indicará 0 para domingo, 1 para lunes, 2 para martes,…
*/


import java.util.Scanner;

public class Ejercicio7 {

    static Scanner teclado = new Scanner(System.in);

    // Método que comprueba si un año es bisiesto
    public static boolean esBisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0)
                || (anio % 400 == 0);
    }

    // Método que devuelve los días que tiene un mes
    public static int diasMes(int mes, int anio) {

        if (mes == 2) {
            if (esBisiesto(anio)) {
                return 29;
            } else {
                return 28;
            }
        }

        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
            return 30;
        }

        return 31;
    }

    // Lee un año válido desde 1583
    public static int LeeAnioValido() {

        int anio;

        do {
            System.out.print("Introduce el año (desde 1583): ");
            anio = teclado.nextInt();

            if (anio < 1583) {
                System.out.println("El año debe ser 1583 o posterior.");
            }

        } while (anio < 1583);

        return anio;
    }

    // Lee un mes válido entre 1 y 12
    public static int LeeMesValido() {

        int mes;

        do {
            System.out.print("Introduce el mes (1-12): ");
            mes = teclado.nextInt();

            if (mes < 1 || mes > 12) {
                System.out.println("El mes no es válido.");
            }

        } while (mes < 1 || mes > 12);

        return mes;
    }

    // Lee un día válido teniendo en cuenta el mes y el año
    public static int LeeDiaValido(int anio, int mes) {

        int dia;
        int maximo = diasMes(mes, anio);

        do {
            System.out.print("Introduce el día (1-" + maximo + "): ");
            dia = teclado.nextInt();

            if (dia < 1 || dia > maximo) {
                System.out.println("El día no es válido.");
            }

        } while (dia < 1 || dia > maximo);

        return dia;
    }

    // Calcula el día de la semana
    public static int DiaSemana(int d, int m, int anio) {

        int a, b, c;

        if (m == 1 || m == 2) {
            a = m + 10;
            b = (anio - 1) % 100;
            c = (anio - 1) / 100;
        } else {
            a = m - 2;
            b = anio % 100;
            c = anio / 100;
        }

        int n = (700 + (26 * a - 2) / 10 + d
                + b + b / 4 + c / 4 - 2 * c) % 7;

        return n;
    }

    // Devuelve el nombre del día
    public static String DiaEnLetra(int nDia) {

        switch (nDia) {

            case 0:
                return "Domingo";

            case 1:
                return "Lunes";

            case 2:
                return "Martes";

            case 3:
                return "Miércoles";

            case 4:
                return "Jueves";

            case 5:
                return "Viernes";

            case 6:
                return "Sábado";

            default:
                return "Día no válido";
        }
    }

    // Método principal
    public static void main(String[] args) {

        // Leemos la fecha
        int anio = LeeAnioValido();
        int mes = LeeMesValido();
        int dia = LeeDiaValido(anio, mes);

        // Calculamos el día de la semana
        int numeroDia = DiaSemana(dia, mes, anio);

        // Mostramos el resultado
        System.out.println("La fecha es: " + dia + "/" + mes + "/" + anio);
        System.out.println("El día de la semana es: "
                + DiaEnLetra(numeroDia));

        teclado.close();
    }
}
