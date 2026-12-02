# Unidad 02 · Fundamentos de Programación

Colección académica de **71 ejercicios ejecutables en Java** sobre estructuras de control, ciclos, cadenas y modularidad. Cada ejercicio conserva su clase de entrada y se puede ejecutar por separado. El JAR incluye un catálogo que muestra el nombre y el objetivo de cada programa.

## Ejecutar

Instala Java 21 o posterior y descarga `unit2.jar` de [GitHub Releases](https://github.com/James20i789/UNIDAD02-FINALIZADO-FPROG/releases/latest). Abre una terminal en la carpeta del archivo para usar los siguientes comandos.

```sh
java -jar unit2.jar --list
java -jar unit2.jar LAMBEVIDENCEU2.lambprogr006fibonacci
java -jar unit2.jar REFORZAMIENTOREDESLAMB.PROYECTARRAYLIST
```

Usa el nombre completo del catálogo con las mayúsculas y los acentos que aparecen allí. Cada programa solicita sus datos en la terminal. Los números consecutivos pueden ingresarse en una línea o en líneas separadas. Escribe nombres y textos en su propia línea. Los campos decimales admiten punto o coma. Las opciones inválidas se vuelven a solicitar y el cierre de la entrada termina el ejercicio.

El catálogo también se abre al ejecutar el JAR sin argumentos. Para la tienda Swing, usa `java -jar unit2.jar REFORZAMIENTOREDESLAMB.progr005input` en una sesión de escritorio.

## Contenido

| Paquete | Ejercicios | Temas |
| --- | ---: | --- |
| [`EVALUACIÓNWHILE`](src/EVALUACI%C3%93NWHILE) | 3 | Conteo e inversión de dígitos y suma de pares hasta un límite. |
| [`LAMBEVIDENCEU2`](src/LAMBEVIDENCEU2) | 16 | Secuencias ascendentes y descendentes, pares e impares, múltiplos de cinco, Fibonacci, cuadrados, sumatorias, factorial y tablas de multiplicar. Incluye variantes de un mismo ejercicio con distintos ciclos. |
| [`MODULARIDAD`](src/MODULARIDAD) | 12 | Métodos con parámetros y valores de retorno, saludos, calculadora, edad por año de nacimiento, años bisiestos, conversión binaria, primalidad, notas y tablas. |
| [`REFORZAMIENTOREDESLAMB`](src/REFORZAMIENTOREDESLAMB) | 18 | Signo, paridad, mayoría de edad, menús, conteos, promedios, comisiones, descuentos y una tienda con inventario y venta en consola o Swing. |
| [`ReforzamientoAlgoritms`](src/ReforzamientoAlgoritms) | 2 | Inscripciones por categoría de edad en la Maratón FIA y control de asistencia de diez estudiantes. |
| [`cadena`](src/cadena) | 10 | Operaciones sobre texto, comparación por igualdad, longitud u orden lexicográfico, intervalos, sumatorias y Fibonacci. |
| [`fort`](src/fort) | 4 | Tablas de multiplicar, pares, múltiplos de quince y suma de dígitos. |
| [`while001`](src/while001) y [`while001.dowhile`](src/while001/dowhile) | 6 | Tablas, factorial, cuadrados y secuencias con `while` o `do-while`. |

[`src/unit2`](src/unit2) contiene el catálogo, la validación de entradas y los cálculos compartidos. [`nbproject`](nbproject) y [`build.xml`](build.xml) configuran el proyecto Java de NetBeans y Ant. [`test/verificar.py`](test/verificar.py) prueba el JAR empaquetado.

## Reglas de los ejercicios

- Las tablas de multiplicar van del factor 1 al 12. Fibonacci empieza en `0, 1, 1` y termina en el último valor menor o igual al límite.
- El conteo de dígitos considera que cero tiene un dígito e ignora el signo. Los factoriales aceptan valores de 0 a 1000 y se calculan con enteros de precisión arbitraria.
- Las notas van de 0 a 20. La calificación es aprobatoria desde 13, incluido el 13. La edad calculada a partir del año de nacimiento es la que se cumple durante el año en curso.
- Los descuentos son del 20 % para estudiantes, 30 % para jubilados y 10 % para público general. El salario del vendedor suma el básico, S/ 50 por moto y el 5 % del importe vendido. Los importes se calculan con aritmética decimal y los porcentajes se redondean a céntimos.
- La Maratón FIA admite participantes de seis años en adelante y un registro por DNI durante la sesión. El DNI se lee como texto para conservar los ceros iniciales. Ingresa DNI `0` y nombre `FINISH` para finalizar.

## Tienda de ejemplo

La tienda usa un `ArrayList` de productos dentro de cada sesión. Registra un nombre único, una descripción opcional, el stock inicial y el precio unitario en soles. La venta toma el precio del inventario, verifica las unidades disponibles y actualiza el stock después de completar los datos del cliente. Cada venta emite una boleta de ejemplo con fecha, número correlativo, total y saldo de stock. La cotización muestra el importe proyectado para la cantidad indicada.

Las tres clases históricas de consola (`PROYECTARRAYLIST`, `progr0031PRODUCTOU2` y `progr003PRODUCTOU2`) y la variante Swing ejecutan este mismo flujo. Cada sesión comienza con inventario vacío y numeración de ventas en 1. El inventario y los datos introducidos viven en memoria durante la ejecución. Usa datos ficticios para practicar.

## Compilar y verificar

Para trabajar con el código fuente necesitas **JDK 21**, **Apache Ant 1.10.x** y, para las pruebas, **Python 3.9 o posterior**. El proyecto usa la biblioteca estándar de Java.

```sh
git clone https://github.com/James20i789/UNIDAD02-FINALIZADO-FPROG.git
cd UNIDAD02-FINALIZADO-FPROG
ant clean jar
python3 test/verificar.py
java -jar dist/unit2.jar --list
```

En NetBeans, abre la carpeta como proyecto Java con Ant. **Run Project** abre el catálogo. **Run File** ejecuta el ejercicio seleccionado. También puedes llamar a la clase directamente, por ejemplo `java -cp dist/unit2.jar fort.progr0070`.

Las pruebas comprueban el catálogo y ejecutan los 71 puntos de entrada. Cubren entradas inválidas y fin de entrada, desbordamientos, conversiones, límites de notas y categorías, descuentos y los efectos de ventas y cotizaciones en el stock. Para Swing, esta suite comprueba el mensaje de salida en un entorno sin pantalla.

El paquete distribuible es `dist/unit2.jar`. Para comprobar el archivo descargado en Linux, descarga también `SHA256SUMS` de la misma publicación y ejecuta `sha256sum -c SHA256SUMS` desde esa carpeta.

[GitHub Actions](https://github.com/James20i789/UNIDAD02-FINALIZADO-FPROG/actions) compila el proyecto, ejecuta la suite y conserva el JAR y su checksum como artefactos. Al subir una etiqueta de versión con prefijo `v`, el flujo publica esos mismos archivos en GitHub Releases después de pasar las pruebas.
