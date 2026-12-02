package ReforzamientoAlgoritms;

import unit2.Entrada;

public class Progr002ControlAsistencias {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int puntuales = 0;
            int tardanzas = 0;
            int ausentes = 0;
            System.out.println("Asistencia de 10 estudiantes");
            System.out.println("1. Puntual | 2. Tardanza | 3. Ausente");

            for (int estudiante = 1; estudiante <= 10; estudiante++) {
                int estado = entrada.entero("Estado del estudiante " + estudiante + ":", 1, 3);
                switch (estado) {
                    case 1 -> puntuales++;
                    case 2 -> tardanzas++;
                    case 3 -> ausentes++;
                }
            }

            System.out.println("Puntuales: " + puntuales);
            System.out.println("Tardanzas: " + tardanzas);
            System.out.println("Ausentes: " + ausentes);
        });
    }
}
