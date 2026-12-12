/*
Que gestione los datos de stock de una tienda de comestibles, la información a
recoger será: nombre del producto, precio, cantidad en stock. La tienda dispone de
10 productos distintos. El programa debe ser capaz de: (Puedes utilizar 3 arrays,
para nombre, stock y precio).
a. Dar de alta un producto nuevo.
b. Buscar un producto por su nombre.
c. Modificar el stock y precio de un producto dado.
*/

package Tema_7;


import java.util.Scanner;

public class Ejercicio23 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String[] nombres = new String[10];
        double[] precios = new double[10];
        int[] stock = new int[10];

        int opcion;
        int posicion;
        int productos = 0;
        String nombre;

        do {
            System.out.println("\n--- MENU TIENDA ---");
            System.out.println("1. Dar de alta un producto");
            System.out.println("2. Buscar un producto");
            System.out.println("3. Modificar stock y precio");
            System.out.println("4. Salir");

            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    // Dar de alta un producto

                    if (productos < 10) {

                        System.out.print("Nombre del producto: ");
                        nombre = teclado.nextLine();

                        // Comprobar si ya existe
                        posicion = buscar(nombres, productos, nombre);

                        if (posicion == -1) {

                            nombres[productos] = nombre;

                            System.out.print("Precio: ");
                            precios[productos] = teclado.nextDouble();

                            System.out.print("Cantidad en stock: ");
                            stock[productos] = teclado.nextInt();

                            productos++;

                            System.out.println("Producto añadido correctamente.");

                        } else {
                            System.out.println("Ese producto ya existe.");
                        }

                    } else {
                        System.out.println("La tienda está llena.");
                    }

                    break;

                case 2:
                    // Buscar un producto

                    teclado.nextLine();

                    System.out.print("Introduce el nombre del producto: ");
                    nombre = teclado.nextLine();

                    posicion = buscar(nombres, productos, nombre);

                    if (posicion != -1) {

                        System.out.println("Producto encontrado:");
                        System.out.println("Nombre: " + nombres[posicion]);
                        System.out.println("Precio: " + precios[posicion] + " euros");
                        System.out.println("Stock: " + stock[posicion]);

                    } else {
                        System.out.println("Producto no encontrado.");
                    }

                    break;

                case 3:
                    // Modificar stock y precio

                    teclado.nextLine();

                    System.out.print("Introduce el nombre del producto: ");
                    nombre = teclado.nextLine();

                    posicion = buscar(nombres, productos, nombre);

                    if (posicion != -1) {

                        System.out.print("Nuevo precio: ");
                        precios[posicion] = teclado.nextDouble();

                        System.out.print("Nuevo stock: ");
                        stock[posicion] = teclado.nextInt();

                        System.out.println("Producto modificado correctamente.");

                    } else {
                        System.out.println("Producto no encontrado.");
                    }

                    break;

                case 4:
                    System.out.println("Saliendo del programa.");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
            }

        } while (opcion != 4);

        teclado.close();
    }

    // Método para buscar un producto por su nombre
    public static int buscar(String[] nombres, int cantidad, String nombre) {

        for (int i = 0; i < cantidad; i++) {

            if (nombres[i].equalsIgnoreCase(nombre)) {
                return i;
            }
        }

        return -1;
    }
}
