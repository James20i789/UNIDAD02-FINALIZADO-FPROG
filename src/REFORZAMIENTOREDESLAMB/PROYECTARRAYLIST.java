/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class PROYECTARRAYLIST {
 static  ArrayList<String> NombreProducto = new ArrayList<>();
    static  ArrayList<String> DescripcionProducto = new ArrayList<>();
    static  ArrayList<Integer> Stock = new ArrayList<>();
    static  ArrayList<Double> Precio = new ArrayList<>();
    static Scanner leer = new Scanner (System.in);
    public static void RegistrarProducto(){
        System.out.println("Agregar nombre de producto");
        String prod=leer.nextLine();
        System.out.println("Agregar nombre de producto");
        String descripcion=leer.nextLine();
        System.out.println("Agregar nombre de producto");
        double precio=leer.nextDouble();
        System.out.println("Agregar nombre de producto");
        int stock=leer.nextInt();
        NombreProducto.add(prod);
        DescripcionProducto.add(descripcion);
        Precio.add(precio);
        Stock.add(stock);
        
    }
    public static void mostrarProducto(){
        System.out.println("");
        System.out.println("Mostrar productos");
        for (int i = 0; i < NombreProducto.size(); i++) {
            System.out.println(i+"."+NombreProducto.get(i)
                    +"|Descripcion"+DescripcionProducto.get(i)+" "
                    +"|Stock: "+Stock.get(i)+"|Precio: S/."
                    + Precio.get(i)); 
            
        }
    }
    public static void inicioS() throws InterruptedException{
        do {            
            System.out.println("MENU DE OPCIONES");  
            System.out.println("1.Registrar producto");
            System.out.println("2.Realiza venta");
            System.out.println("3.Calcular costo de un producto");
            System.out.println("4.Salir");
            int op=Integer.parseInt(leer.nextLine());
            switch (op) {
                case 1:
                 RegistrarProducto();   
                 mostrarProducto();
                    break;
                case 2:
                    
                    break;
                case 3:
                    
                    break;
                case 4:
                    System.out.println("Saliendo del programa.....esperar 5 segundos");
                    Thread.sleep(1000);
                    System.out.println("Saliendo del programa.....esperar 4 segundos");
                    Thread.sleep(1000);
                    System.out.println("Saliendo del programa.....esperar 3 segundos");
                    Thread.sleep(1000);
                    System.out.println("Saliendo del programa.....esperar 2 segundos");
                    Thread.sleep(1000);
                    System.out.println("Saliendo del programa.....esperar 1 segundos");
                    Thread.sleep(1000);
                    System.out.println("Adios");
                    return;
                default:
                    throw new AssertionError();
            }
        } while (true);
    }
    public static void main(String[] args) throws InterruptedException {
        boolean regresar=false;
        while (!regresar) {            
            System.out.println("Ingrese su usuario: ");
            String usuario=leer.nextLine();
            System.out.println("Ingrese su clave");
            String pass = leer.nextLine();
            if (usuario.equals("James") && pass.equals("61126141")) {
                System.out.println("WELCOME"); 
                inicioS();
                break;
            } else {
                System.out.println("contraseño o usuario incorrecto(s)");
            }
        }
   
    }
    
}