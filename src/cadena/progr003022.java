package cadena;

import unit2.Entrada;

public class progr003022 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            String primero = entrada.texto("Primer texto:");
            String segundo = entrada.texto("Segundo texto:");
            System.out.println(primero.equals(segundo) ? "Son iguales" : "Son diferentes");
        });
    }
}
