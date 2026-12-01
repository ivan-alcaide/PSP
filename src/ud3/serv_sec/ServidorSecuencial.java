package ud3.serv_sec;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorSecuencial {

    public static void main(String[] args) throws Exception {

        try (ServerSocket servidor = new ServerSocket(5000)) {
            System.out.println("Servidor iniciado");

            while (true) {
                System.out.println("Esperando cliente...");

                try (Socket socket = servidor.accept()) {
                    System.out.println("Cliente conectado");
                    BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

                    String mensaje;
                    while ((mensaje = entrada.readLine()) != null) {
                        if (mensaje.equalsIgnoreCase("FIN")) {
                            salida.println("Conexión finalizada");
                            break;
                        }
                        salida.println(mensaje.toUpperCase());
                    }
                    System.out.println("Cliente desconectado");
                }
            }
        }
    }
}