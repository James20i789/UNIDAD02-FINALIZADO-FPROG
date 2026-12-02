package LAMBEVIDENCEU2;

import unit2.Entrada;

public class lambprogr007for {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Número de la tabla de multiplicar:");
            for (int factor = 1; factor <= 12; factor++) {
                System.out.println(numero + " x " + factor + " = " + (long) numero * factor);
            }
        });
    }
}
