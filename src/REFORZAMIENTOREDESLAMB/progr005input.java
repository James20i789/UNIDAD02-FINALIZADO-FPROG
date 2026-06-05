/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author Usuario
 */
public class progr005input {

    public static void main(String[] args) throws InterruptedException {
        int intentosRestantes = 0;
        while (true) {
            String usuario = JOptionPane.showInputDialog("Hello James");
            String contraseña = JOptionPane.showInputDialog("Ingresa la contraseña");
            if (usuario.equals("admin") && contraseña.equals("admin")) {
                Muni();
                break;
            } else {
                System.out.println("Usuario o contraseña incorrectos");
                intentosRestantes++;
                System.out.println("Intentos: " + intentosRestantes + "DE 3");
            }
            int intentosRestante = 0;
            if (intentosRestante == 3) {
                Thread.sleep(5000);

            }
        }
    }

    private static void Muni() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese una opción: ");
        int opcion = sc.nextInt();
        do {
            switch (opcion) {
                case 1:
                    JOptionPane.showMessageDialog(null, "Registro del producto");
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "Realizar una venta");
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Calcular costo de un producto");
                    
                    System.out.println("Ingrese su nombre: ");
                    sc.nextLine();
                    String nombre = sc.nextLine();
                    
                    System.out.println("Ingresa DNI: ");
                    int dni = sc.nextInt();
                    sc.nextLine();
                    LocalDate fechaVenta = LocalDate.now();
                    DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                    String FechaA = fechaVenta.format(formato);
                    System.out.println("Nombre: " + nombre);
                    System.out.println("DNI: " +  dni);
                {
                    String Fecha = null;
                    System.out.println("Fecha actual: " + Fecha);
                }
                    break;

                case 4:

                    break;

                default:
                    throw new AssertionError();
            }
        } while (opcion != 4);
    }
}
