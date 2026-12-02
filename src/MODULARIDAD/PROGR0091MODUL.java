package MODULARIDAD;

import unit2.Entrada;

public class PROGR0091MODUL {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            String texto = entrada.textoObligatorio("Ingrese un saludo:");
            saludar(texto);
        });
    }

    public static void saludar(String texto) {
        System.out.println("Saludo: " + texto);
    }
}
