/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cadena;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class progr003243 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int num = 1, N, valortotal = 0;
        
        System.out.println("Datos de entrada");
        System.out.println("Ingresar el número limite solicitado");
        N = Integer.parseInt(sc.nextLine());
        
        while (num<=N) {            
            valortotal = valortotal + num;
            // Valortotal;
            num++;
        }
        System.out.println("Datos de Salida");
        System.out.println("valortotal: " + valortotal);
        }
    
    }

