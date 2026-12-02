package MODULARIDAD;

import unit2.Entrada;

public class PROGR0090MODU {

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("--interactivo")) {
            process();
        } else {
            message("James Rios");
        }
    }

    public static void message(String texto) {
        System.out.println("Hola, " + texto);
    }

    public static void process() {
        Entrada.ejecutar(entrada -> message(entrada.textoObligatorio("Ingrese un nombre:")));
    }
}
