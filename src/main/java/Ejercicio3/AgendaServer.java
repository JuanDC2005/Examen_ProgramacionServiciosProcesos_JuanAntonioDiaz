package Ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class AgendaServer {

    private static final int PUERTO = 5150;
    private static final ConcurrentHashMap<String, String> agenda = new ConcurrentHashMap<>();

    public static void main(String[] args) {
        precargarContactos();

        System.out.println("AgendaServer TCP escuchando en puerto" + PUERTO);

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            while (true) {
                Socket clienteSocket = serverSocket.accept();
                System.out.println("[+] Cliente conectado desde " + clienteSocket.getRemoteSocketAddress());
                new Thread(() -> manejarCliente(clienteSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
        }
    }

    private static void precargarContactos() {
        agenda.put("Juan", "676767676");
        agenda.put("Maria", "123456789");
        agenda.put("Pedro", "000000000");
        agenda.put("Mariana", "9981515619");
        System.out.println("Contactos precargados en memoria: " + agenda.size());
    }

    private static void manejarCliente(Socket socket) {
        try (socket;
             BufferedReader entrada = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)) {

            String linea;
            while ((linea = entrada.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty()) {
                    continue;
                }

                System.out.println("[" + socket.getRemoteSocketAddress() + "] Recibido: " + linea);

                if (linea.equalsIgnoreCase("EXIT")) {
                    salida.println("ADIOS");
                    System.out.println("[-] Cliente solicitó EXIT (" + socket.getRemoteSocketAddress() + ")");
                    break;
                }

                String respuesta = procesarComando(linea);
                salida.println(respuesta);
                System.out.println("[" + socket.getRemoteSocketAddress() + "] Enviado: " + respuesta);
            }
        } catch (IOException e) {
            System.out.println("[!] Conexión finalizada con " + socket.getRemoteSocketAddress() + ": " + e.getMessage());
        } finally {
            System.out.println("[-] Desconectado: " + socket.getRemoteSocketAddress());
        }
    }

    private static String procesarComando(String linea) {
        String comandoUpper = linea.toUpperCase();

        if (comandoUpper.startsWith("ADD ")) {
            String resto = linea.substring(4).trim();
            int ultimoEspacio = resto.lastIndexOf(' ');
            if (ultimoEspacio != -1) {
                String nombre = resto.substring(0, ultimoEspacio).trim();
                String telefono = resto.substring(ultimoEspacio + 1).trim();
                if (!nombre.isEmpty() && !telefono.isEmpty()) {
                    agenda.put(nombre, telefono);
                    return "OK_GUARDADO";
                }
            }
            return "ERROR: FORMATO_ADD_INVALIDO (Uso: ADD <nombre> <telefono>)";
        } else if (comandoUpper.equals("ADD")) {
            return "ERROR: FALTAN_PARAMETROS (Uso: ADD <nombre> <telefono>)";
        }

        if (comandoUpper.startsWith("SEARCH ")) {
            String nombre = linea.substring(7).trim();
            if (nombre.isEmpty()) {
                return "ERROR: NOMBRE_VACIO";
            }
            String telefono = agenda.get(nombre);
            if (telefono == null) {
                for (Map.Entry<String, String> entry : agenda.entrySet()) {
                    if (entry.getKey().equalsIgnoreCase(nombre)) {
                        telefono = entry.getValue();
                        break;
                    }
                }
            }

            if (telefono != null) {
                return "TELEFONO: " + telefono;
            } else {
                return "NO_ENCONTRADO";
            }
        } else if (comandoUpper.equals("SEARCH")) {
            return "ERROR: FALTAN_PARAMETROS (Uso: SEARCH <nombre>)";
        }

        if (comandoUpper.equals("LIST")) {
            if (agenda.isEmpty()) {
                return "AGENDA_VACIA";
            }
            return agenda.entrySet().stream()
                    .map(e -> e.getKey() + ": " + e.getValue())
                    .collect(Collectors.joining("; "));
        }

        return "ERROR: COMANDO_DESCONOCIDO";
    }
}
