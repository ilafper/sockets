import java.io.*;
import java.net.*;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

//a
/**
 * Cliente que se conecta al servidor Echo
 */
public class EchoClient {
    private static final String HOST = "localhost";
    private static final int PUERTO = 8080;
    private static final AtomicInteger clientesConectados = new AtomicInteger(0);
    EchoServerMultihilo contador= new EchoServerMultihilo();
    public static void main(String[] args) {
        try (
                Socket socket = new Socket(HOST, PUERTO);
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                );
                PrintWriter salida = new PrintWriter(
                        socket.getOutputStream(), true
                );
                Scanner scanner = new Scanner(System.in)
        ) {
            //String mensajeBienvenida= entrada.readLine();
            System.out.println("✅ Conectado al servidor");
            //String mensajeaaa = entrada.readLine();
            //System.out.println(mensajeaaa);
            System.out.println("Escribe mensajes (o 'salir' para terminar):");


            String mensaje;
            while (true) {
                System.out.print(">> ");
                mensaje = scanner.nextLine();

                // Enviar mensaje
                salida.println(mensaje);

                // Recibir respuesta
                String respuesta = entrada.readLine();
                System.out.println("<< " + respuesta);

                if (mensaje.equalsIgnoreCase("salir")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
    }
}