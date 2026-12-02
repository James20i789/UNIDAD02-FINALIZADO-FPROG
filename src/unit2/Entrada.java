package unit2;

import java.awt.GraphicsEnvironment;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.function.Consumer;
import javax.swing.JOptionPane;

/** Lee y valida la entrada de cada ejercicio hasta que se cierra o se cancela. */
public final class Entrada {

    private final Scanner consola;
    private boolean despuesDeDato;

    private Entrada(Scanner consola) {
        this.consola = consola;
    }

    public static void ejecutar(Consumer<Entrada> ejercicio) {
        Entrada entrada = new Entrada(new Scanner(System.in, StandardCharsets.UTF_8));
        try {
            ejercicio.accept(entrada);
        } catch (FinEntrada e) {
            entrada.mostrar("Fin de la entrada.");
        }
    }

    public static void ejecutarEnVentana(Consumer<Entrada> ejercicio) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("Este ejercicio requiere una sesión gráfica. Use REFORZAMIENTOREDESLAMB.PROYECTARRAYLIST para ejecutarlo en consola.");
            return;
        }
        try {
            ejercicio.accept(new Entrada(null));
        } catch (FinEntrada e) {
            // Cancelar o cerrar un diálogo termina la sesión.
        }
    }

    public void mostrar(String mensaje) {
        if (consola == null) {
            JOptionPane.showMessageDialog(null, mensaje);
        } else {
            System.out.println(mensaje);
        }
    }

    public String texto(String pregunta) {
        if (consola == null) {
            return leerVentana(pregunta);
        }
        System.out.println(pregunta);
        if (despuesDeDato) {
            despuesDeDato = false;
            String resto = siguienteLinea();
            if (!resto.isBlank()) {
                return resto.stripLeading();
            }
        }
        return siguienteLinea();
    }

    public String textoObligatorio(String pregunta) {
        while (true) {
            String valor = texto(pregunta).strip();
            if (!valor.isEmpty()) {
                return valor;
            }
            mostrar("Ingrese un texto no vacío.");
        }
    }

    public int entero(String pregunta) {
        return entero(pregunta, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int entero(String pregunta, int minimo, int maximo) {
        while (true) {
            try {
                int valor = Integer.parseInt(dato(pregunta));
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // El valor se vuelve a solicitar con el rango permitido.
            }
            mostrar("Ingrese un entero entre " + minimo + " y " + maximo + ".");
        }
    }

    public double decimal(String pregunta, double minimo, double maximo) {
        while (true) {
            try {
                double valor = Double.parseDouble(dato(pregunta).replace(',', '.'));
                if (Double.isFinite(valor) && valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // El valor se vuelve a solicitar con el rango permitido.
            }
            mostrar("Ingrese un número finito entre " + minimo + " y " + maximo + ".");
        }
    }

    public BigDecimal nota(String pregunta) {
        while (true) {
            String valor = dato(pregunta).replace(',', '.');
            if (valor.matches("[+-]?(?:[0-9]+(?:\\.[0-9]*)?|\\.[0-9]+)")) {
                BigDecimal nota = new BigDecimal(valor);
                if (nota.signum() >= 0 && nota.compareTo(BigDecimal.valueOf(20)) <= 0) {
                    return nota;
                }
            }
            mostrar("Ingrese una nota decimal entre 0 y 20.");
        }
    }

    public BigDecimal dinero(String pregunta) {
        while (true) {
            String valor = dato(pregunta).replace(',', '.');
            if (valor.matches("[+]?[0-9]+(?:\\.[0-9]{1,2})?")) {
                return new BigDecimal(valor).setScale(2, RoundingMode.UNNECESSARY);
            }
            mostrar("Ingrese un importe no negativo con un máximo de dos decimales.");
        }
    }

    public String dni(String pregunta) {
        while (true) {
            String valor = dato(pregunta);
            if (valor.matches("[0-9]{8}") && !valor.equals("00000000")) {
                return valor;
            }
            mostrar("Ingrese un DNI de ocho dígitos distinto de 00000000.");
        }
    }

    private String dato(String pregunta) {
        if (consola == null) {
            return leerVentana(pregunta).strip();
        }
        System.out.println(pregunta);
        if (!consola.hasNext()) {
            throw new FinEntrada();
        }
        despuesDeDato = true;
        return consola.next();
    }

    private String siguienteLinea() {
        if (!consola.hasNextLine()) {
            throw new FinEntrada();
        }
        return consola.nextLine();
    }

    private static String leerVentana(String pregunta) {
        String valor = JOptionPane.showInputDialog(null, pregunta);
        if (valor == null) {
            throw new FinEntrada();
        }
        return valor;
    }

    private static final class FinEntrada extends RuntimeException {
    }
}
