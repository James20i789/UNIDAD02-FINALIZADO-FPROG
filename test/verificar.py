"""Pruebas del JAR ejecutable de Unidad 02 (solo biblioteca estándar)."""

import math
import subprocess
import sys
import unittest
from datetime import date
from pathlib import Path


RAIZ = Path(__file__).resolve().parents[1]
JAR = Path(sys.argv.pop(1)).resolve() if len(sys.argv) > 1 else RAIZ / "dist" / "unit2.jar"
EVAL = "EVALUACIÓNWHILE."
LAMB = "LAMBEVIDENCEU2."
MOD = "MODULARIDAD."
REDES = "REFORZAMIENTOREDESLAMB."
ALGORITMOS = "ReforzamientoAlgoritms."
TIENDAS = ("PROYECTARRAYLIST", "progr0031PRODUCTOU2", "progr003PRODUCTOU2")

CASOS = {
    EVAL + "PROGR001EVALUACIÓN": ("-42", "tiene 2 dígitos"),
    EVAL + "PROGR002EVALUACION": ("10", "es: 30"),
    EVAL + "PROGR003EVALUACIÓN": ("-120", "es: -21"),
    LAMB + "lambprogr001dowhile": ("", "100\n"),
    LAMB + "lambprogr001for": ("", "100\n"),
    LAMB + "lambprogr002": ("", "Conflicto Final\n"),
    LAMB + "lambprogr003for": ("", "100\n"),
    LAMB + "lambprogr003while": ("", "100\n"),
    LAMB + "lambprogr004for": ("", "99\n"),
    LAMB + "lambprogr004while": ("", "99\n"),
    LAMB + "lambprogr005for": ("", "100\n"),
    LAMB + "lambprogr005while": ("", "100\n"),
    LAMB + "lambprogr006fibonacci": ("13", "0 1 1 2 3 5 8 13"),
    LAMB + "lambprogr007for": ("5", "5 x 12 = 60"),
    LAMB + "lambprogr008": ("3", "3\t1\n2\t2\n1\t3"),
    LAMB + "lambprogr0081": ("3", "Cuadrado de 3 = 9"),
    LAMB + "lambprogr009": ("", "5050"),
    LAMB + "lambprogr010": ("4", "4! = 24"),
    LAMB + "lambprogr011": ("2", "2 x 12 = 24"),
    MOD + "PROGCALCULATORMULTIPLEMODUL": ("1,25 2.5 1", "Suma: 3.75"),
    MOD + "PROGR0088MODUL": ("", "Fundamentos de Programación"),
    MOD + "PROGR0090MODU": ("", "Hola, James Rios"),
    MOD + "PROGR0091MODUL": ("Hola al curso", "Saludo: Hola al curso"),
    MOD + "PROGR0092FORLOGICFACTORIAL": ("4", "4! = 24"),
    MOD + "PROGR0093LOGIC": ("3 2000 4", "Es un año bisiesto."),
    MOD + "PROGR00941LOG": ("13", "Binario (do-while): 1101"),
    MOD + "PROGR00942LOG": ("13", "Binario (for): 1101"),
    MOD + "PROGR0094LOG": ("5", "Impar\nPositivo\nPrimo"),
    MOD + "PROGR0096LOG": ("13", "true"),
    MOD + "VIRTUALPROGR001FACTORIALCASE": ("4", "4! = 24"),
    MOD + "VIRTUALPROGR002": ("2", "2 x 12 = 24"),
    REDES + "ProgrEstructural001": ("-3", "-3 es negativo"),
    REDES + "ProgrEstructural002": ("-3", "-3 es impar"),
    REDES + "ProgrEstructural003": ("1 2 3", "Hola a todos."),
    REDES + "ProgrEstructural004": ("", "1\n2\n3\n4\n5\n6\n7\n8\n9\n10"),
    REDES + "ProgrEstructural005": ("", "5050"),
    REDES + "ProgrEstructural006": ("", "inclusive: 50"),
    REDES + "ProgrEstructural007": ("10 -3 0", "antes del 0: 2"),
    REDES + "ProgrEstructural008": ("5", "5 x 12 = 60"),
    REDES + "ProgrEstructural009": ("18", "Mayor de edad"),
    REDES + "ProgrEstructural010": ("13 " * 10, "Aprobado. Promedio: 13\n"),
    REDES + "ProgrEstructural0101": ("3 12 13 14", "Aprobado. Promedio: 13\n"),
    REDES + "progr001REDESLAMB": ("Vendedor\n2 100.00 1000.00", "Salario total: S/ 300.00"),
    REDES + "progr002REDESLAMB": ("100 1 2 3 4", "Descuento (30 %): S/ 30.00"),
    REDES + "progr004": ("9", "Impar\nPositivo\nNo es primo"),
    REDES + "progr005input": ("", "Este ejercicio requiere una sesión gráfica"),
    ALGORITMOS + "Progr001MaratónFIA": (
        "01234567\nParticipante\n18\n0\nFINISH", "Categoría: Juveniles"
    ),
    ALGORITMOS + "Progr002ControlAsistencias": (
        "1 1 1 1 1 2 2 2 3 3", "Puntuales: 5\nTardanzas: 3\nAusentes: 2"
    ),
    "cadena.progr001": ("á", "Último carácter: á"),
    "cadena.progr00302": ("uno\nuno", "Son iguales"),
    "cadena.progr003021": ("uno\ndos", "Tienen la misma longitud"),
    "cadena.progr003022": ("uno\nUNO", "Son diferentes"),
    "cadena.progr00313": ("uno\ndos", "uno va después que dos"),
    "cadena.progr00324": ("", "1\n2\n3\n4\n5\n6\n7\n8\n9\n10"),
    "cadena.progr003242": ("5", "2\n4\n"),
    "cadena.progr003243": ("5", "Suma: 15"),
    "cadena.progr00381": ("-1 -4", "-3\n-1\n"),
    "cadena.progr00411": ("13", "0 1 1 2 3 5 8 13"),
    "fort.progr0067": ("5", "5 x 12 = 60"),
    "fort.progr0068": ("", "100\n"),
    "fort.progr0069": ("44", "15\n30\n"),
    "fort.progr0070": ("-0123", "Cantidad de dígitos: 4\nSuma de dígitos: 6"),
    "while001.progr0042": ("5", "5 x 12 = 60"),
    "while001.progr00422calculator": ("2", "2 x 12 = 24"),
    "while001.progr00423factorial47": ("4", "4! = 24"),
    "while001.whileprogr0048": ("2", "2 x 12 = 24"),
    "while001.dowhile.progr0049": ("99", "99\n100\n"),
    "while001.dowhile.whileprogr00482": ("14", "Cuadrado de 14 = 196"),
    **{REDES + tienda: ("4", "Gracias por su visita.") for tienda in TIENDAS},
}


def ejecutar(*args, datos="", por_clase=False):
    inicio = ["-cp", str(JAR)] if por_clase else ["-jar", str(JAR)]
    return subprocess.run(
        ["java", "-Djava.awt.headless=true", *inicio, *args],
        input=datos + "\n" if datos else "",
        capture_output=True,
        encoding="utf-8",
        timeout=15,
    )


class Unidad02(unittest.TestCase):
    def salida(self, clase, datos="", *args, por_clase=False):
        proceso = ejecutar(clase, *args, datos=datos, por_clase=por_clase)
        self.assertEqual(proceso.returncode, 0, proceso.stderr)
        self.assertEqual(proceso.stderr, "")
        return proceso.stdout

    def test_catalogo(self):
        catalogo = self.salida("--list")
        self.assertEqual(ejecutar().stdout, catalogo)
        self.assertIn("Uso:", self.salida("--help"))
        nombres = [linea.split(" — ", 1)[0] for linea in catalogo.splitlines()[1:]]
        self.assertEqual(len(nombres), len(set(nombres)))
        self.assertEqual(set(nombres), set(CASOS))
        fuentes = RAIZ / "src"
        clases = {
            ".".join(ruta.relative_to(fuentes).with_suffix("").parts)
            for ruta in fuentes.rglob("*.java")
            if ruta.name != "Unit2.java"
            and "public static void main(" in ruta.read_text(encoding="utf-8")
        }
        self.assertEqual(clases, set(CASOS))
        proceso = ejecutar("no.existe")
        self.assertEqual(proceso.returncode, 2)
        self.assertIn("Ejercicio desconocido", proceso.stderr)

    def test_todos_los_ejercicios(self):
        for clase, (datos, esperado) in CASOS.items():
            with self.subTest(clase=clase):
                self.assertIn(esperado, self.salida(clase, datos))

    def test_entrada_y_salida_directa(self):
        self.assertIn("Fin de la entrada.", self.salida(MOD + "PROGR0093LOGIC"))
        salida = self.salida(MOD + "PROGR0090MODU", "Ada Lovelace", "--interactivo")
        self.assertIn("Hola, Ada Lovelace", salida)
        salida = self.salida(EVAL + "PROGR001EVALUACIÓN", "hola 0", por_clase=True)
        self.assertIn("Ingrese un entero", salida)
        self.assertIn("0 tiene 1 dígito.", salida)
        salida = self.salida(ALGORITMOS + "Progr002ControlAsistencias", "1 texto 9 2 3 1 1 1 1 1 1 1")
        self.assertIn("Puntuales: 8\nTardanzas: 1\nAusentes: 1", salida)
        self.assertEqual(salida.count("Ingrese un entero entre 1 y 3."), 2)
        self.assertIn("Longitud: 0", self.salida("cadena.progr001", "\n"))

    def test_variantes_de_ciclos(self):
        for ejercicio, inicio, fin, salto in [(1, 1, 100, 1), (3, 2, 100, 2),
                                               (4, 1, 99, 2), (5, 5, 100, 5)]:
            prefijo = LAMB + f"lambprogr{ejercicio:03}"
            esperado = [str(i) for i in range(inicio, fin + 1, salto)]
            with self.subTest(ejercicio=ejercicio):
                variante = "dowhile" if ejercicio == 1 else "while"
                self.assertEqual(self.salida(prefijo + "for").splitlines(), esperado)
                self.assertEqual(self.salida(prefijo + variante).splitlines(), esperado)
        self.assertEqual(self.salida(LAMB + "lambprogr002").count("Conflicto Final"), 100)
        self.assertIn("2147483647 x 12 = 25769803764", self.salida("while001.progr0042", "2147483647"))
        self.assertIn("2147483647\n", self.salida("cadena.progr00381", "2147483647 2147483647"))

    def test_limites_numericos(self):
        self.assertIn("tiene 10 dígitos", self.salida(EVAL + "PROGR001EVALUACIÓN", "-2147483648"))
        self.assertIn("es: -8463847412", self.salida(EVAL + "PROGR003EVALUACIÓN", "-2147483648"))
        self.assertIn("2500050000", self.salida(EVAL + "PROGR002EVALUACION", "100000"))
        self.assertIn("2147516416", self.salida("cadena.progr003243", "65536"))
        for clase in [LAMB + "lambprogr006fibonacci", "cadena.progr00411"]:
            salida = self.salida(clase, "2147483647").splitlines()[-1]
            self.assertTrue(salida.endswith("1836311903"))
            self.assertNotIn("-", salida)
        for clase in [LAMB + "lambprogr010", MOD + "PROGR0092FORLOGICFACTORIAL",
                      MOD + "VIRTUALPROGR001FACTORIALCASE", "while001.progr00423factorial47"]:
            with self.subTest(clase=clase):
                self.assertIn("0! = 1", self.salida(clase, "-1 1001 0"))
                self.assertIn(f"1000! = {math.factorial(1000)}", self.salida(clase, "1000"))
        for clase, versiones in [(MOD + "PROGR00941LOG", ("do-while",)),
                                (MOD + "PROGR00942LOG", ("while", "for"))]:
            for version in versiones:
                self.assertIn(f"Binario ({version}): 0", self.salida(clase, "0"))
                self.assertIn(f"Binario ({version}): {'1' * 31}", self.salida(clase, "2147483647"))
        self.assertIn("Neutro\nNo es primo", self.salida(MOD + "PROGR0094LOG", "0"))
        self.assertIn("Positivo\nNo es primo", self.salida(MOD + "PROGR0094LOG", "1"))
        self.assertIn("Negativo\nNo es primo", self.salida(REDES + "progr004", "-7"))
        self.assertIn("Positivo\nPrimo", self.salida(REDES + "progr004", "2147483647"))

    def test_calculadora_notas_y_edad(self):
        calculadora = MOD + "PROGCALCULATORMULTIPLEMODUL"
        self.assertIn("No se puede dividir entre cero", self.salida(calculadora, "3 -0.0 4"))
        self.assertIn("fuera del rango", self.salida(calculadora, "1e308 1e308 3"))
        self.assertIn("Suma: 5.0", self.salida(calculadora, "NaN 2 Infinity 3 6 1"))
        anio = date.today().year
        salida = self.salida(MOD + "PROGR0093LOGIC", f"2 {anio + 1} {anio - 20} 3 1900 3 2000 4")
        self.assertIn("Edad que cumple este año: 20", salida)
        self.assertIn("No es un año bisiesto.", salida)
        self.assertIn("\nEs un año bisiesto.", salida)
        salida = self.salida(REDES + "ProgrEstructural0101", "0 2 21 12,5 13.5")
        self.assertIn("Aprobado. Promedio: 13\n", salida)
        self.assertIn("Desaprobado", self.salida(REDES + "ProgrEstructural0101", "2 12.99 13"))
        self.assertIn("false", self.salida(MOD + "PROGR0096LOG", "12.9999999999999999"))

    def test_descuentos(self):
        salida = self.salida(REDES + "progr002REDESLAMB", "9,99 texto 1 2 3 4")
        for porcentaje, descuento, total in [(20, "2.00", "7.99"),
                                             (30, "3.00", "6.99"), (10, "1.00", "8.99")]:
            self.assertIn(f"Descuento ({porcentaje} %): S/ {descuento}\nTotal a pagar: S/ {total}", salida)
        self.assertTrue(salida.endswith("Hasta luego.\n"))

    def test_tienda(self):
        datos = "\n".join([
            "2",
            "1", "Cuaderno", "Papel", "4", "-1", "1,25",
            "1", "CUADERNO",
            "3", "1", "10",
            "2", "1", "5",
            "2", "0", "1", "2", "Cliente de prueba", "abc", "01234567", "Dirección de prueba",
            "2", "1", "2", "Otro cliente", "02345678", "Otra dirección",
            "2", "1",
            "4",
        ])
        for tienda in TIENDAS:
            with self.subTest(tienda=tienda):
                salida = self.salida(REDES + tienda, datos)
                self.assertIn("Registre al menos un producto.", salida)
                self.assertIn("Ya existe un producto", salida)
                self.assertIn("Cotización para 10 × Cuaderno: S/ 12.50", salida)
                self.assertIn("Stock insuficiente. Unidades disponibles: 4.", salida)
                self.assertIn("Total a pagar: S/ 2.50\nStock restante: 2", salida)
                self.assertIn("Total a pagar: S/ 2.50\nStock restante: 0", salida)
                self.assertIn("DNI: 01234567", salida)
                self.assertRegex(salida, r"Número: 1\nFecha: \d{4}-\d{2}-\d{2} \d{2}:\d{2}:\d{2}")
                self.assertIn("Número: 2", salida)
                self.assertEqual(salida.count("BOLETA DE VENTA"), 2)
                self.assertIn("El producto está agotado.", salida)
                self.assertTrue(salida.endswith("Gracias por su visita.\n"))
        incompleta = "1\nPapel\n\n4\n1\n2\n1\n1\nCliente\n01234567"
        salida = self.salida(REDES + "PROYECTARRAYLIST", incompleta)
        self.assertNotIn("BOLETA DE VENTA", salida)
        self.assertTrue(salida.endswith("Fin de la entrada.\n"))

    def test_maraton(self):
        lineas = ["01234567", "Menor", "5"]
        for indice, edad in enumerate([6, 10, 11, 17, 18, 30, 31, 50, 51], 1):
            lineas.extend([f"{indice:08d}", f"Participante {indice}", str(edad)])
        lineas.extend(["00000001", "Duplicado", "0", "finish"])
        salida = self.salida(ALGORITMOS + "Progr001MaratónFIA", "\n".join(lineas))
        self.assertIn("La edad mínima para inscribirse es 6 años.", salida)
        self.assertIn("El DNI ya está inscrito.", salida)
        for categoria in ["Menores — sección A", "Menores — sección B", "Juveniles",
                          "Adultos", "Adultos mayores"]:
            self.assertIn(f"Categoría: {categoria}\n", salida)
        self.assertIn("Participantes inscritos: 9", salida)


if __name__ == "__main__":
    unittest.main()
