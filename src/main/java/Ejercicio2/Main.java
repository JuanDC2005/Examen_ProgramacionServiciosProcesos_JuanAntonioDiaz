package Ejercicio2;

public class Main {

    private static final int TOTAL_TRABAJADORES = 5;

    public static void main(String[] args) throws InterruptedException {
        Impresora impresora = new Impresora();

        Thread[] hilos = new Thread[TOTAL_TRABAJADORES];
        for (int i = 0; i < hilos.length; i++) {
            hilos[i] = new Thread(new Trabajador(impresora, "Empleado-" + (i + 1)));
        }

        for (Thread hilo : hilos) {
            hilo.start();
        }
        for (Thread hilo : hilos) {
            hilo.join();
        }

        System.out.println("Todos los trabajos de impresión han finalizado.");
    }
}
