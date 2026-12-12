/*
Escribe un programa llamado Cohete que cuente desde 5 hasta 0 con un while y luego muestre “¡Despegue! 🚀”. Muestra un número por línea.
*/

package Tema_5;


public class Ejercicio1 {
    public static void main(String[] args) {
        int cuenta = 5;

        while (cuenta >= 0) {
            System.out.println(cuenta);
            cuenta--;
        }

        System.out.println("¡Despegue!");
    }
}
