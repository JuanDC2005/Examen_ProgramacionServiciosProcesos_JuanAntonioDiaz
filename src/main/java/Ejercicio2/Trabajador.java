package Ejercicio2;

public class Trabajador implements Runnable {

    private static final int TOTAL_DOCUMENTOS = 2;

    private Impresora impresora;
    private String nombre;

    public Trabajador(Impresora impresora, String nombre) {
        this.impresora = impresora;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= TOTAL_DOCUMENTOS; i++) {
                impresora.imprimirDocumento(nombre, "Documento " + i);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
