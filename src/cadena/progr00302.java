package cadena;

import unit2.Entrada;

public class progr00302 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            String primero = entrada.texto("Primer texto:");
            String segundo = entrada.texto("Segundo texto:");
            System.out.println(primero.compareTo(segundo) == 0 ? "Son iguales" : "Son diferentes");
        });
    }
}
