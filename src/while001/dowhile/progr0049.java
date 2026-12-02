package while001.dowhile;

import unit2.Entrada;

public class progr0049 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Inicio de la secuencia (1 a 100):", 1, 100);
            do {
                System.out.println(numero);
                numero++;
            } while (numero <= 100);
        });
    }
}
