package EVALUACIÓNWHILE;

import unit2.Entrada;

public class PROGR003EVALUACIÓN {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int restante = entrada.entero("Ingrese un número entero:");
            long invertido = 0;
            while (restante != 0) {
                invertido = invertido * 10 + restante % 10;
                restante /= 10;
            }
            System.out.println("El número invertido es: " + invertido);
        });
    }
}
