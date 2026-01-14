import java.io.*;
import java.net.*;

/**
 * Servidor Echo simple que devuelve lo que recibe.
 * Versión monohilo - solo atiende un cliente a la vez.
 */
public class EchoServer {
    private static final int PUERTO = 8080;

    public static void main(String[] args) {
        System.out.println("Servidor Echo iniciado en puerto " + PUERTO);

        // ServerSocket escucha en un puerto
        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {

            while (true) {
                // accept() bloquea hasta que llega un cliente
                System.out.println("⏳ Esperando cliente...");
                Socket clienteSocket = serverSocket.accept();
                System.out.println("✅ Cliente conectado desde: " +
                        clienteSocket.getInetAddress());

                // Streams para comunicación
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(clienteSocket.getInputStream())
                );

                PrintWriter salida = new PrintWriter(
                        clienteSocket.getOutputStream(), true
                );

                // Leer y responder
                String mensaje;
                while ((mensaje = entrada.readLine()) != null) {
                    System.out.println("📨 Recibido: " + mensaje);

                    if (mensaje.equalsIgnoreCase("salir")) {
                        salida.println("Adiós!");
                        break;
                    }

                    // Echo: devolver el mismo mensaje
                    salida.println("ECHO: " + mensaje);
                }

                clienteSocket.close();
                System.out.println("👋 Cliente desconectado");
            }

        } catch (IOException e) {
            System.err.println("Error en servidor: " + e.getMessage());
        }
    }
}