package Ejercicio1;

import java.util.Scanner;

public class Main {

    public static class CalculadorBit extends Thread {
        private final int numero;
        private final int posicion;
        private final int[] resultado;

        public CalculadorBit(int numero, int posicion, int[] resultado) {
            this.numero = numero;
            this.posicion = posicion;
            this.resultado = resultado;
        }

        @Override
        public void run() {
            int bit = (numero >> posicion) & 1;
            resultado[resultado.length - 1 - posicion] = bit;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduzca el número que desea convertir a binario: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Por favor, introduzca un número entero válido.");
            scanner.close();
            return;
        }

        int numero = scanner.nextInt();

        if (numero < 0) {
            System.out.println("Por favor, introduzca un número positivo o cero.");
            scanner.close();
            return;
        }

        if (numero == 0) {
            System.out.println("El número 0 en binario es 0");
            scanner.close();
            return;
        }

        int numBits = 0;
        int temp = numero;
        while (temp > 0) {
            numBits++;
            temp /= 2;
        }

        int[] resultado = new int[numBits];
        CalculadorBit[] hilos = new CalculadorBit[numBits];

        for (int i = 0; i < numBits; i++) {
            hilos[i] = new CalculadorBit(numero, i, resultado);
            hilos[i].start();
        }

        for (int i = 0; i < numBits; i++) {
            try {
                hilos[i].join();
            } catch (InterruptedException e) {
                System.err.println("El hilo fue interrumpido: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }

        StringBuilder binario = new StringBuilder();
        for (int bit : resultado) {
            binario.append(bit);
        }

        System.out.println("El número " + numero + " en binario es " + binario);
        scanner.close();
    }
}
