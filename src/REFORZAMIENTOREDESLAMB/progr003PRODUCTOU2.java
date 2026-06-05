/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class progr003PRODUCTOU2 {

    private static Scanner sc = new Scanner(System.in);
    public static void saludo() {
        System.out.println("\n=============================================\"");
        System.out.println("        BIENVENIDOS A ALFREDO´S STORE       ");
        System.out.println("=============================================");
    }

    public static void inicio() {
        int op;
        System.out.println("\n========================================");
        System.out.println("             MENU PRINCIPAL               ");
        System.out.println("=========================================");
        System.out.println("1.Registrar un producto");
        System.out.println("2.Realizar una venta");
        System.out.println("3.Calcular costo de un producto");
        System.out.println("4.Salir");
        System.out.println("Seleccionar una opcion |1-4|: ");
        System.out.println("Por favor se le solicita ingresar la opción que desee realizar: ");
        op = Integer.parseInt(sc.nextLine());
        menu(op);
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
                break;
            default:
                System.out.println("OPCIÓN INVÁLIDA. Por favor, intente de nuevo.");
                inicio();
        }
     
    }
    
    
    public static void registrar() {
        System.out.println("Ingrese el nombre del Producto:  ");
        String nombre = sc.nextLine().toUpperCase();
        System.out.println("Ingrese la cant. de producto: ");
        int cant = Integer.parseInt(sc.nextLine());
        LocalDate fechaVenta = LocalDate.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM- dd HH: mm : ss");
        System.out.println("Ingrese el costo del producto: ");
        Double costo = Double.parseDouble(sc.nextLine());
        System.out.println("Producto registrado exitosamente.");

    }

    public static void realizar() {
        int cantidadProducto;
        double precioProducto, totalVenta;
        String nombreCliente, direccionCliente;
        int dniCliente;
        LocalDate fechaVenta = LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        int numeroVenta = 0, numVentaContador = 0;

        System.out.println("\n***********************************");
        System.out.println("        NUEVA VENTA REGISTRADA      ");
        System.out.println("*************************************");
        System.out.println("Número de Venta: " + numeroVenta);
        System.out.println("Fecha de Venta: " + fechaVenta);

        System.out.println("Ingrese el nombre del cliente: ");
        nombreCliente = sc.nextLine();
        System.out.println("Ingrese el DNI del cliente: ");
        dniCliente = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese la dirección del cliente: ");
        direccionCliente = sc.nextLine();
        System.out.println("Ingrese la cantidad del producto vendido: ");
        cantidadProducto = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el precio unitario del producto: ");
        precioProducto = Double.parseDouble(sc.nextLine());

        totalVenta = cantidadProducto * precioProducto;

        System.out.println("\n*********************************");
        System.out.println("********* BOLETA DE VENTA *********");
        System.out.println("***********************************");
        System.out.println("---------- ALFREDO´S STORE ----------");
        System.out.println("Número de Venta: " + numeroVenta);
        System.out.println("Fecha: " + fechaVenta);
        System.out.println("-------------------------");
        System.out.println("Cliente: " + nombreCliente.toUpperCase());
        System.out.println("DNI: " + dniCliente);
        System.out.println("Dirección: " + direccionCliente.toUpperCase());
        System.out.println("-------------------------");
        System.out.println("Cantidad: " + cantidadProducto + " x Precio: " + precioProducto);
        System.out.println("TOTAL A PAGAR: S/." + String.format("%.2f", totalVenta));
        System.out.println("*************************");
        System.out.println("¡FELICIDADES: Venta realizada con éxito!");
    }

    public static void calcular() {
        int product, cant, dni, fecha;
        double total;
        LocalDate fechaVenta = LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String nombre, direccion;
        
       
        System.out.println("¿Cuánto cuestá tu producto?");
        product = Integer.parseInt(sc.nextLine());
        System.out.println("Cant. de producto: ");
        cant = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese su nombre: ");
        nombre = sc.nextLine();
        System.out.println("DNI: ");
        dni = Integer.parseInt(sc.nextLine());
        System.out.println("FECHA: ");
        fecha = Integer.parseInt(sc.nextLine());
        System.out.println("Direccion: ");
        direccion = sc.nextLine();

        total = product * cant;

        System.out.println("\n***BOLETA DE FACTURA***");
        System.out.println("----ALFREDO´S STORE----");
        System.out.println("FECHA: " + fecha);
        System.out.println("USUARIO: " + nombre);
        System.out.println("DNI: " + dni);
        System.out.println("DIRECCIÓN: " + direccion.toUpperCase());
        System.out.println("TOTAL A PAGAR: " + total);
    }

    public static void main(String[] args) {
        saludo();
        inicio();
    }
}
