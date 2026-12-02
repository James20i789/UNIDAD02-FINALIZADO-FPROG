package fort;

import unit2.Entrada;

public class progr0069 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int limite = entrada.entero("Límite de los múltiplos de 15:", 0, Integer.MAX_VALUE);
            for (long multiplo = 15; multiplo <= limite; multiplo += 15) {
                System.out.println(multiplo);
            }
        });
    }
}
