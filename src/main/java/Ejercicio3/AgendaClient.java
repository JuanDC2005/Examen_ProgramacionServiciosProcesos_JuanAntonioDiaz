package Ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class AgendaClient {

    private static final String HOST = "127.0.0.1";
    private static final int PUERTO = 5150;

    public static void main(String[] args) {

        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader entradaServidor = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter salidaServidor = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
             BufferedReader teclado = new BufferedReader(
                     new InputStreamReader(System.in, StandardCharsets.UTF_8))) {

            boolean continuar = true;
            while (continuar) {
                mostrarMenu();
                String opcion = teclado.readLine();

                if (opcion == null) {
                    break;
                }

                opcion = opcion.trim();

                switch (opcion) {
                    case "1": // Añadir / Actualizar contacto
                        System.out.print("Introduce el nombre del contacto: ");
                        String nombreAdd = teclado.readLine();
                        if (nombreAdd == null) break;
                        nombreAdd = nombreAdd.trim();

                        System.out.print("Introduce el teléfono: ");
                        String telefono = teclado.readLine();
                        if (telefono == null) break;
                        telefono = telefono.trim();

                        if (nombreAdd.isEmpty() || telefono.isEmpty()) {
                            System.out.println("Aviso: El nombre y el teléfono no pueden estar vacíos.");
                            break;
                        }

                        String comandoAdd = "ADD " + nombreAdd + " " + telefono;
                        salidaServidor.println(comandoAdd);
                        String respuestaAdd = entradaServidor.readLine();
                        System.out.println("Servidor -> " + respuestaAdd);
                        break;

                    case "2": // Buscar contacto
                        System.out.print("Introduce el nombre a buscar: ");
                        String nombreSearch = teclado.readLine();
                        if (nombreSearch == null) break;
                        nombreSearch = nombreSearch.trim();

                        if (nombreSearch.isEmpty()) {
                            System.out.println("Aviso: El nombre a buscar no puede estar vacío.");
                            break;
                        }

                        String comandoSearch = "SEARCH " + nombreSearch;
                        salidaServidor.println(comandoSearch);
                        String respuestaSearch = entradaServidor.readLine();
                        System.out.println("Servidor -> " + respuestaSearch);
                        break;

                    case "3": // Listar contactos
                        salidaServidor.println("LIST");
                        String respuestaList = entradaServidor.readLine();
                        System.out.println("Servidor -> :");
                        if (respuestaList != null && !respuestaList.equals("AGENDA_VACIA") && !respuestaList.startsWith("ERROR")) {
                            String[] contactos = respuestaList.split(";");
                            for (String contacto : contactos) {
                                System.out.println("  • " + contacto.trim());
                            }
                        } else {
                            System.out.println("  " + respuestaList);
                        }
                        break;

                    case "4": // Salir
                    case "EXIT":
                    case "exit":
                        salidaServidor.println("EXIT");
                        String respuestaExit = entradaServidor.readLine();
                        System.out.println("Servidor: " + respuestaExit);
                        System.out.println("Cerrando cliente de agenda. ¡Hasta pronto!");
                        continuar = false;
                        break;

                    default:
                        // Si el usuario escribe un comando directo como ADD, SEARCH, LIST
                        if (opcion.toUpperCase().startsWith("ADD ") ||
                                opcion.toUpperCase().startsWith("SEARCH ") ||
                                opcion.equalsIgnoreCase("LIST")) {
                            salidaServidor.println(opcion);
                            String resp = entradaServidor.readLine();
                            System.out.println("Servidor -> " + resp);
                        } else {
                            System.out.println("Opción no válida. Por favor, seleccione un número del 1 al 4.");
                        }
                        break;
                }
                System.out.println();
            }

        } catch (IOException e) {
            System.err.println("Error en la conexión con el servidor: " + e.getMessage());
        }
    }

    private static void mostrarMenu() {
        System.out.println("Comandos: ADD <nombre> <telefono> | SEARCH <nombre> | LIST | EXIT");
    }
}


