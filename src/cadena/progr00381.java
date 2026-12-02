package cadena;

import unit2.Entrada;

public class progr00381 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int primero = entrada.entero("Primer extremo:");
            int segundo = entrada.entero("Segundo extremo:");
            long actual = Math.min(primero, segundo);
            int limite = Math.max(primero, segundo);
            System.out.println("Impares en [" + actual + ", " + limite + "]:");
            while (actual <= limite) {
                if (actual % 2 != 0) {
                    System.out.println(actual);
                }
                actual++;
            }
        });
    }
}
