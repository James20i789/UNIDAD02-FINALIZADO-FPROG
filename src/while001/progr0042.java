package while001;

import unit2.Entrada;

public class progr0042 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Número de la tabla de multiplicar:");
            int factor = 1;
            while (factor <= 12) {
                System.out.println(numero + " x " + factor + " = " + (long) numero * factor);
                factor++;
            }
        });
    }
}
