# Impresora compartida con monitores

## Descripción breve
Programa Java que simula una impresora compartida entre varios hilos. Cada hilo representa 
un proceso que desea imprimir un documento. La impresión dura 700ms y la impresora solo puede imprimir un documento a la vez.

## Instrucciones de modificación
- En el archivo `Impresora.java`, se puede cambiar el tiempo de impresión modificando la constante `TIEMPO_IMPRESION`.
- En el archivo `Trabajador.java`, se puede cambiar el número de documentos que envía cada trabajador modificando la constante `TOTAL_DOCUMENTOS`.
- En el archivo `Main.java`, se puede cambiar el número de trabajadores que existen modificando la constante `NUM_TRABAJADORES`.

## Instrucciones de ejecución
1. Ejecutar la clase `Main.java`.
2. Observar en la consola cómo los trabajadores envían documentos a la impresora y cómo se imprimen uno a uno.
3. Se puede modificar el número de trabajadores, el número de documentos por trabajador y el tiempo de impresión para ver cómo afecta al comportamiento del programa.
4. Se puede ejecutar varias veces para ver cómo cambia el orden de impresión debido a la concurrencia.
