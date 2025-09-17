/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tiendaexpress;

import java.util.*;
/**
 *
 * @author Mery Luje
 */
public class TiendaExpress {    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el precio del producto a agregar: ");
                    double precio = sc.nextDouble();
                    agregarProducto(carrito, precio);
                    break;
                case 2:
                    pagar(carrito, sc);
                    break;
                case 3:
                    System.out.println("Gracias por visitar Tienda Express. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 3);

        sc.close();
    }

    static void mostrarMenu() {
        System.out.println("\n--- Tienda Express ---");
        System.out.println("1. Agregar producto");
        System.out.println("2. Pagar");
        System.out.println("3. Salir");
        System.out.print("Elija una opción: ");
    }

    static int leerOpcion(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Error: debe ingresar un número.");
            sc.next(); 
        }
        return sc.nextInt();
    }

    static void agregarProducto(List<Double> carrito, double precio) {
        if (precio > 0) {
            carrito.add(precio);
            System.out.println("Producto agregado con éxito.");
        } else {
            System.out.println("El precio debe ser mayor a 0.");
        }
    }

    static double total(double base, double imp) {
        return base + (base * imp);
    }

    static void confirmarCompra(String correo, double total) {
        System.out.println("\n--- Confirmación de compra ---");
        System.out.println("Correo de cliente: " + correo);
        System.out.printf("Total a pagar: $%.2f%n", total);
        System.out.println("¡Gracias por su compra en Tienda Express!");
    }

    static void pagar(List<Double> carrito, Scanner sc) {
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacío. Agregue productos antes de pagar.");
            return;
        }

        double suma = 0;
        for (double p : carrito) {
            suma += p;
        }

        double totalConImpuesto = total(suma, 0.12); 

        sc.nextLine(); 
        String correo;
        do {
            System.out.print("Ingrese su correo electrónico: ");
            correo = sc.nextLine();
        } while (!validarCorreo(correo));

        confirmarCompra(correo, totalConImpuesto);

        carrito.clear(); 
    }

    static boolean validarCorreo(String correo) {
        return correo.contains("@") && correo.contains(".");
    }
}

 
