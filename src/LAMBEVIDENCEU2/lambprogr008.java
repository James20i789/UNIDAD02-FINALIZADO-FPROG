package LAMBEVIDENCEU2;

import unit2.Entrada;

public class lambprogr008 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int limite = entrada.entero("Límite de las secuencias:", 1, Integer.MAX_VALUE);
            for (int descendente = limite; descendente >= 1; descendente--) {
                System.out.println(descendente + "\t" + (limite - descendente + 1));
            }
        });
    }
}
