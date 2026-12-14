package Ejercicio2;

public class Impresora {

    private boolean ocupada = false;

    public synchronized void imprimirDocumento(String usuario, String documento) throws InterruptedException {
        while (ocupada) {
            wait();
        }

        ocupada = true;
        System.out.println(usuario + " imprimiendo " + documento + "...");
        Thread.sleep(700);

        ocupada = false;
        notifyAll();
    }
}
