package while001;

import unit2.Entrada;

public class whileprogr0048 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int limite = entrada.entero("Cantidad de tablas:", 1, Integer.MAX_VALUE);
            long numero = 1;
            while (numero <= limite) {
                int factor = 1;
                while (factor <= 12) {
                    System.out.println(numero + " x " + factor + " = " + numero * factor);
                    factor++;
                }
                numero++;
            }
        });
    }
}
