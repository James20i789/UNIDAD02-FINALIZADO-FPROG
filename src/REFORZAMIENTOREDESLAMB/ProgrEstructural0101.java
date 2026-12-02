package REFORZAMIENTOREDESLAMB;

import unit2.Entrada;
import unit2.Matematica;

public class ProgrEstructural0101 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int cantidad = entrada.entero("Cantidad de notas:", 1, Integer.MAX_VALUE);
            Matematica.mostrarPromedio(entrada, cantidad);
        });
    }
}
