/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package REFORZAMIENTOREDESLAMB;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ProgrEstructural005 {
    //Calcular la suma de los 100 primeros números. FOR
    public static void main(String[] args) {
       // Mostrar números: 1, 2, 3, 4, ... ,100.
        Scanner sc = new Scanner(System.in);
        int N;
        
        System.out.println("Ingresa un  número");
        N = Integer.parseInt(sc.nextLine());
        for (int i = 1; i <=100; i++) {
            N += i;
            }
            System.out.println(N);
        }        
    }
    
