package MODULARIDAD;

import unit2.Entrada;

public class VIRTUALPROGR002 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int cantidad = entrada.entero("Cantidad de tablas:", 1, Integer.MAX_VALUE);
            mostrarTablas(cantidad);
        });
    }

    public static void mostrarTablas(int cantidad) {
        for (long numero = 1; numero <= cantidad; numero++) {
            for (int factor = 1; factor <= 12; factor++) {
                System.out.println(numero + " x " + factor + " = " + numero * factor);
            }
        }
    }
}
