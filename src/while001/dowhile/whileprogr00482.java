package while001.dowhile;

import unit2.Entrada;

public class whileprogr00482 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int limite = entrada.entero("Límite de los cuadrados:", 1, Integer.MAX_VALUE);
            long numero = 1;
            do {
                System.out.println("Cuadrado de " + numero + " = " + numero * numero);
                numero++;
            } while (numero <= limite);
        });
    }
}
