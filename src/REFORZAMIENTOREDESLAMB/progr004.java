package REFORZAMIENTOREDESLAMB;

import unit2.Entrada;
import unit2.Matematica;

public class progr004 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int numero = entrada.entero("Ingrese un número entero:");
            analizar(numero);
        });
    }

    public static void analizar(int numero) {
        Matematica.mostrarAnalisis(numero);
    }
}
