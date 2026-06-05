/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MODULARIDAD;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class PROGR00941LOG {
    
    public static void inicio(){
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Ingresa un número: ");
        num = Integer.parseInt(sc.nextLine());
        decimalBinario(num);
        sc.close();
    }
    public static void decimalBinario(int num){
        System.out.println("Número: " + num);
        int residuo = 0, potencia = 0, result = 0;
        do {            
           residuo = num / 2;
           num = num / 2;
           result += residuo * Math.pow(10, potencia);
           potencia ++;
        } while (num>0);
        System.out.println("resultado:"+result);
        
    }
    public static void main(String[] args) {
        inicio();
    }
    
}
