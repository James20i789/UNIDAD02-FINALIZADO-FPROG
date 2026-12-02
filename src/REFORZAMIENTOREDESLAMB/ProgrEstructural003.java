package REFORZAMIENTOREDESLAMB;

import unit2.Entrada;

public class ProgrEstructural003 {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            int opcion;
            do {
                opcion = entrada.entero("1. Saludar | 2. Despedirse | 3. Salir", 1, 3);
                if (opcion == 1) {
                    System.out.println("Hola a todos.");
                } else if (opcion == 2) {
                    System.out.println("Hasta luego.");
                }
            } while (opcion != 3);
            System.out.println("Menú cerrado.");
        });
    }
}
