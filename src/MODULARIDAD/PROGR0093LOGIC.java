package MODULARIDAD;

import java.time.Year;
import unit2.Entrada;

public class PROGR0093LOGIC {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            while (true) {
                int opcion = entrada.entero("1. Saludar | 2. Calcular edad | 3. Año bisiesto | 4. Salir", 1, 4);
                switch (opcion) {
                    case 1 -> saludar(entrada);
                    case 2 -> calcularEdad(entrada);
                    case 3 -> verificarBisiesto(entrada);
                    case 4 -> {
                        entrada.mostrar("Hasta luego.");
                        return;
                    }
                }
            }
        });
    }

    private static void saludar(Entrada entrada) {
        String mensaje = entrada.textoObligatorio("Ingrese un saludo:");
        entrada.mostrar("Mensaje: " + mensaje);
    }

    private static void calcularEdad(Entrada entrada) {
        int anioActual = Year.now().getValue();
        int anioNacimiento = entrada.entero("Año de nacimiento:", 1, anioActual);
        entrada.mostrar("Edad que cumple este año: " + (anioActual - anioNacimiento));
    }

    private static void verificarBisiesto(Entrada entrada) {
        int anio = entrada.entero("Ingrese un año:", 1, Year.MAX_VALUE);
        entrada.mostrar(Year.isLeap(anio) ? "Es un año bisiesto." : "No es un año bisiesto.");
    }
}
