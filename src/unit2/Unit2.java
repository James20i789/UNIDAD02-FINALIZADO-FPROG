package unit2;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

public final class Unit2 {

    private static final List<Ejercicio> EJERCICIOS = List.of(
            new Ejercicio(EVALUACIÓNWHILE.PROGR001EVALUACIÓN.class, "Contar los dígitos de un entero"),
            new Ejercicio(EVALUACIÓNWHILE.PROGR002EVALUACION.class, "Sumar los pares positivos hasta un límite"),
            new Ejercicio(EVALUACIÓNWHILE.PROGR003EVALUACIÓN.class, "Invertir los dígitos de un entero"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr001dowhile.class, "Mostrar del 1 al 100 con do-while"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr001for.class, "Mostrar del 1 al 100 con for"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr002.class, "Repetir un mensaje 100 veces con while"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr003for.class, "Mostrar los pares hasta 100 con for"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr003while.class, "Mostrar los pares hasta 100 con while"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr004for.class, "Mostrar los impares hasta 99 con for"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr004while.class, "Mostrar los impares hasta 99 con while"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr005for.class, "Mostrar los múltiplos de 5 hasta 100 con for"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr005while.class, "Mostrar los múltiplos de 5 hasta 100 con while"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr006fibonacci.class, "Mostrar Fibonacci hasta un límite"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr007for.class, "Mostrar una tabla de multiplicar"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr008.class, "Mostrar secuencias ascendente y descendente"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr0081.class, "Mostrar cuadrados con do-while"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr009.class, "Sumar los enteros del 1 al 100"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr010.class, "Calcular el factorial con do-while"),
            new Ejercicio(LAMBEVIDENCEU2.lambprogr011.class, "Mostrar varias tablas con do-while"),
            new Ejercicio(MODULARIDAD.PROGCALCULATORMULTIPLEMODUL.class, "Calculadora de cuatro operaciones"),
            new Ejercicio(MODULARIDAD.PROGR0088MODUL.class, "Componer una salida con tres métodos"),
            new Ejercicio(MODULARIDAD.PROGR0090MODU.class, "Saludar con un método parametrizado"),
            new Ejercicio(MODULARIDAD.PROGR0091MODUL.class, "Mostrar un saludo ingresado"),
            new Ejercicio(MODULARIDAD.PROGR0092FORLOGICFACTORIAL.class, "Calcular el factorial con un método y for"),
            new Ejercicio(MODULARIDAD.PROGR0093LOGIC.class, "Saludar, calcular la edad del año o verificar si es bisiesto"),
            new Ejercicio(MODULARIDAD.PROGR00941LOG.class, "Convertir a binario con do-while"),
            new Ejercicio(MODULARIDAD.PROGR00942LOG.class, "Convertir a binario con while y for"),
            new Ejercicio(MODULARIDAD.PROGR0094LOG.class, "Clasificar un número por paridad, signo y primalidad"),
            new Ejercicio(MODULARIDAD.PROGR0096LOG.class, "Evaluar si una nota es aprobatoria"),
            new Ejercicio(MODULARIDAD.VIRTUALPROGR001FACTORIALCASE.class, "Devolver el factorial mediante un método"),
            new Ejercicio(MODULARIDAD.VIRTUALPROGR002.class, "Mostrar varias tablas con un método y for"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.PROYECTARRAYLIST.class, "Tienda en consola con inventario en ArrayList"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural001.class, "Identificar el signo de un entero"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural002.class, "Identificar la paridad de un entero"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural003.class, "Saludar, despedirse o cerrar un menú"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural004.class, "Mostrar del 1 al 10 con for"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural005.class, "Sumar los enteros del 1 al 100"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural006.class, "Contar los enteros del 1 al 50"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural007.class, "Leer enteros hasta ingresar cero"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural008.class, "Mostrar una tabla de multiplicar con for"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural009.class, "Verificar la mayoría de edad"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural010.class, "Promediar diez notas"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.ProgrEstructural0101.class, "Promediar una cantidad variable de notas"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.progr001REDESLAMB.class, "Calcular salario y comisiones de un vendedor"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.progr002REDESLAMB.class, "Aplicar descuentos por tipo de cliente"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.progr0031PRODUCTOU2.class, "Tienda en consola"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.progr003PRODUCTOU2.class, "Tienda en consola"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.progr004.class, "Clasificar un número por paridad, signo y primalidad"),
            new Ejercicio(REFORZAMIENTOREDESLAMB.progr005input.class, "Tienda en ventanas Swing"),
            new Ejercicio(ReforzamientoAlgoritms.Progr001MaratónFIA.class, "Validar inscripciones y asignar categorías por edad"),
            new Ejercicio(ReforzamientoAlgoritms.Progr002ControlAsistencias.class, "Contar puntualidades, tardanzas y ausencias"),
            new Ejercicio(cadena.progr001.class, "Explorar operaciones sobre un texto"),
            new Ejercicio(cadena.progr00302.class, "Comparar textos con compareTo"),
            new Ejercicio(cadena.progr003021.class, "Comparar la longitud de dos textos"),
            new Ejercicio(cadena.progr003022.class, "Comparar textos con equals"),
            new Ejercicio(cadena.progr00313.class, "Comparar el orden lexicográfico de dos textos"),
            new Ejercicio(cadena.progr00324.class, "Mostrar del 1 al 10 con while"),
            new Ejercicio(cadena.progr003242.class, "Mostrar los pares hasta un límite"),
            new Ejercicio(cadena.progr003243.class, "Sumar los enteros positivos hasta un límite"),
            new Ejercicio(cadena.progr00381.class, "Mostrar impares en un intervalo inclusivo"),
            new Ejercicio(cadena.progr00411.class, "Mostrar Fibonacci hasta un límite"),
            new Ejercicio(fort.progr0067.class, "Mostrar una tabla de multiplicar con for"),
            new Ejercicio(fort.progr0068.class, "Mostrar los pares hasta 100 con for"),
            new Ejercicio(fort.progr0069.class, "Mostrar múltiplos de 15 hasta un límite"),
            new Ejercicio(fort.progr0070.class, "Contar y sumar los dígitos escritos"),
            new Ejercicio(while001.progr0042.class, "Mostrar una tabla de multiplicar con while"),
            new Ejercicio(while001.progr00422calculator.class, "Mostrar varias tablas con do-while"),
            new Ejercicio(while001.progr00423factorial47.class, "Calcular el factorial con while"),
            new Ejercicio(while001.whileprogr0048.class, "Mostrar varias tablas con while"),
            new Ejercicio(while001.dowhile.progr0049.class, "Mostrar desde el inicio elegido hasta 100"),
            new Ejercicio(while001.dowhile.whileprogr00482.class, "Mostrar cuadrados con do-while")
    );

    private Unit2() {
    }

    public static void main(String[] args) {
        if (args.length == 0 || args[0].equals("--list")) {
            mostrarCatalogo();
            return;
        }
        if (args[0].equals("--help")) {
            mostrarUso();
            return;
        }

        for (Ejercicio ejercicio : EJERCICIOS) {
            if (ejercicio.clase().getName().equals(args[0])) {
                ejercicio.ejecutar(Arrays.copyOfRange(args, 1, args.length));
                return;
            }
        }

        System.err.println("Ejercicio desconocido: " + args[0] + ". Consulte --list.");
        System.exit(2);
    }

    private static void mostrarUso() {
        System.out.println("Uso: java -jar unit2.jar [--list | --help | <clase> [argumentos]]");
    }

    private static void mostrarCatalogo() {
        mostrarUso();
        for (Ejercicio ejercicio : EJERCICIOS) {
            System.out.println(ejercicio.clase().getName() + " — " + ejercicio.descripcion());
        }
    }

    private record Ejercicio(Class<?> clase, String descripcion) {

        private void ejecutar(String[] args) {
            try {
                clase.getMethod("main", String[].class).invoke(null, (Object) args);
            } catch (InvocationTargetException e) {
                if (e.getCause() instanceof RuntimeException error) {
                    throw error;
                }
                if (e.getCause() instanceof Error error) {
                    throw error;
                }
                throw new IllegalStateException("El ejercicio no pudo completarse.", e.getCause());
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException("No se pudo iniciar " + clase.getName(), e);
            }
        }
    }
}
