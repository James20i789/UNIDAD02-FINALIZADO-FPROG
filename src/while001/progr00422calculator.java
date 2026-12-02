package while001;

import unit2.Entrada;

public class progr00422calculator {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int limite = entrada.entero("Cantidad de tablas:", 1, Integer.MAX_VALUE);
            long numero = 1;
            do {
                int factor = 1;
                do {
                    System.out.println(numero + " x " + factor + " = " + numero * factor);
                    factor++;
                } while (factor <= 12);
                numero++;
            } while (numero <= limite);
        });
    }
}
