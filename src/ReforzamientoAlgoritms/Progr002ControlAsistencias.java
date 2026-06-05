/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ReforzamientoAlgoritms;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Progr002ControlAsistencias {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Contadores para cada tipo de asistencia
        int aTiempo = 0;
        int tarde = 0;
        int faltaron = 0;

        System.out.println("\n============================================================");
        System.out.println("            REGISTRO DE ASISTENCIA PARA 10 ESTUDIANTES      ");
        System.out.println("==============================================================");
        System.out.println("1 → -- ASISTIÓ A TIEMPO --");
        System.out.println("2 → -- ASISTIÓ TARDE --");
        System.out.println("3 → -- FALTÓ --");
        System.out.println("----------------------------------");

        // Usamos FOR para recorrer los 10 estudiantes
        for (int i = 1; i <= 10; i++) {
            System.out.println("DATOS DE ENTRADA: ");
            System.out.print(" --- Ingrese el estado del estudiante " + i + ": ---");
            int estado = sc.nextInt();

            // Usamos modalidad Switch para registrar el tipo de asistencia
            switch (estado) {
                case 1:
                    aTiempo++;
                    System.out.println("DATOS DE SALIDA: ");
                    System.out.println("Estudiante " + i + ": PUNTUAL");
                    break;
                case 2:
                    tarde++;
                    System.out.println("DATOS DE SALIDA: ");
                    System.out.println("Estudiante " + i + ": TARDANZA");
                    break;
                case 3:
                    faltaron++;
                    System.out.println("DATOS DE SALIDA: ");
                    System.out.println("Estudiante " + i + ": Faltó");
                    break;
                default:
                    System.out.println("DATOS DE SALIDA: ");
                    System.out.println("Opción no válida. Intente nuevamente.");
                    i--;
                    break;
            }
        }

        // RESULTADOS FINALES
        System.out.println("\nRESUMEN DE ASISTENCIA:");
        System.out.println("Estudiantes que llegaron a tiempo: " + aTiempo);
        System.out.println("Estudiantes que llegaron tarde: " + tarde);
        System.out.println("Estudiantes que faltaron: " + faltaron);

        sc.close();
    }
}
