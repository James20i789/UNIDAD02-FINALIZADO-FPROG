package ReforzamientoAlgoritms;

import java.util.HashSet;
import java.util.Set;
import unit2.Entrada;

public class Progr001MaratónFIA {

    public static void main(String[] args) {
        Entrada.ejecutar(entrada -> {
            Set<String> inscritos = new HashSet<>();
            System.out.println("Inscripciones de la Maratón FIA — Universidad Peruana Unión, sede Tarapoto");
            System.out.println("Para salir, ingrese DNI 0 y nombre FINISH.");
            while (true) {
                String dni = entrada.texto("DNI:").strip();
                String nombre = entrada.textoObligatorio("Nombre:");
                if (dni.equals("0") && nombre.equalsIgnoreCase("FINISH")) {
                    System.out.println("Registro finalizado. Participantes inscritos: " + inscritos.size());
                    return;
                }
                if (!dni.matches("[0-9]{8}") || dni.equals("00000000")) {
                    System.out.println("El DNI debe tener ocho dígitos y ser distinto de 00000000.");
                    continue;
                }
                if (inscritos.contains(dni)) {
                    System.out.println("El DNI ya está inscrito.");
                    continue;
                }

                int edad = entrada.entero("Edad:", 0, Integer.MAX_VALUE);
                if (edad < 6) {
                    System.out.println("La edad mínima para inscribirse es 6 años.");
                    continue;
                }

                inscritos.add(dni);
                System.out.println("DNI: " + dni);
                System.out.println("Nombre: " + nombre);
                System.out.println("Edad: " + edad);
                System.out.println("Categoría: " + categoria(edad));
            }
        });
    }

    private static String categoria(int edad) {
        if (edad <= 10) {
            return "Menores — sección A";
        }
        if (edad <= 17) {
            return "Menores — sección B";
        }
        if (edad <= 30) {
            return "Juveniles";
        }
        if (edad <= 50) {
            return "Adultos";
        }
        return "Adultos mayores";
    }
}
