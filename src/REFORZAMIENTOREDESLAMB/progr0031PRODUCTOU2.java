/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class progr0031PRODUCTOU2 {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        saludo();
        while (true) {
            inicio();
        }
    }

    public static void saludo() {
        System.out.println("\n=============================================");
        System.out.println("        BIENVENIDOS A ALFREDO´S STORE       ");
        System.out.println("=============================================");
    }

    public static void inicio() {
        int op;
        System.out.println("\n========================================");
        System.out.println("             MENU PRINCIPAL             ");
        System.out.println("========================================");
        System.out.println("1. Registrar un producto");
        System.out.println("2. Realizar una venta");
        System.out.println("3. Calcular costo de un producto");
        System.out.println("4. Salir");
        System.out.print("Seleccionar una opción |1-4|: ");

        try {
            op = Integer.parseInt(sc.nextLine());
            menu(op);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. Intente de nuevo.");
        }
    }

    public static void menu(int op) {
        switch (op) {
            case 1:
                registrar();
                break;
            case 2:
                realizar();
                break;
            case 3:
                calcular();
                break;
            case 4:
                System.out.println("¡Gracias por su visita!");
                System.exit(0);
            default:
                System.out.println("OPCIÓN INVÁLIDA. Por favor, intente de nuevo.");
        }
    }

    public static void registrar() {
        System.out.print("Ingrese el nombre del Producto: ");
        String nombre = sc.nextLine().toUpperCase();

        System.out.print("Ingrese la cantidad del producto: ");
        int cant = Integer.parseInt(sc.nextLine());

        System.out.print("Ingrese el costo del producto: ");
        double costo = Double.parseDouble(sc.nextLine());

        LocalDate fechaVenta = LocalDate.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fechaFormateada = fechaVenta.atStartOfDay().format(format);

        System.out.println("Producto registrado exitosamente el " + fechaFormateada);
    }

    public static void realizar() {
        int cantidadProducto;
        double precioProducto, totalVenta;
        String nombreCliente, direccionCliente;
        int dniCliente;

        LocalDate fechaVenta = LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        int numeroVenta = (int) (Math.random() * 1000); // Número de venta aleatorio para demo

        System.out.println("\n*********NUEVA VENTA REGISTRADA*********");
        System.out.println("Número de Venta: " + numeroVenta);
        System.out.println("Fecha de Venta: " + fechaVenta.format(formato));

        System.out.print("Ingrese el nombre del cliente: ");
        nombreCliente = sc.nextLine();
        System.out.print("Ingrese el DNI del cliente: ");
        dniCliente = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese la dirección del cliente: ");
        direccionCliente = sc.nextLine();
        System.out.print("Ingrese la cantidad del producto vendido: ");
        cantidadProducto = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese el precio unitario del producto: ");
        precioProducto = Double.parseDouble(sc.nextLine());

        totalVenta = cantidadProducto * precioProducto;

        System.out.println("\n********* BOLETA DE VENTA *********");
        System.out.println("---------- ALFREDO´S STORE ----------");
        System.out.println("Número de Venta: " + numeroVenta);
        System.out.println("Fecha: " + fechaVenta.format(formato));
        System.out.println("-------------------------");
        System.out.println("Cliente: " + nombreCliente.toUpperCase());
        System.out.println("DNI: " + dniCliente);
        System.out.println("Dirección: " + direccionCliente.toUpperCase());
        System.out.println("Cantidad: " + cantidadProducto + " x Precio: " + precioProducto);
        System.out.printf("TOTAL A PAGAR: S/. %.2f\n", totalVenta);
        System.out.println("¡FELICIDADES: Venta realizada con éxito!");
    }

    public static void calcular() {
        System.out.print("¿Cuánto cuesta tu producto? ");
        double precio = Double.parseDouble(sc.nextLine());

        System.out.print("Cantidad de producto: ");
        int cant = Integer.parseInt(sc.nextLine());

        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        System.out.print("DNI: ");
        int dni = Integer.parseInt(sc.nextLine());

        System.out.print("Dirección: ");
        String direccion = sc.nextLine();

        double total = precio * cant;
        LocalDate fechaVenta = LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        System.out.println("\n********* BOLETA DE FACTURA *********");
        System.out.println("---------- ALFREDO´S STORE ----------");
        System.out.println("Fecha: " + fechaVenta.format(formato));
        System.out.println("Usuario: " + nombre.toUpperCase());
        System.out.println("DNI: " + dni);
        System.out.println("Dirección: " + direccion.toUpperCase());
        System.out.println("TOTAL A PAGAR: S/. %.2f\n" + total);
    }
}