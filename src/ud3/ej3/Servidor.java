package ud3.ej3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    public static void main(String[] args) throws Exception {

        try (ServerSocket servidor = new ServerSocket(5000)) {

            System.out.println("Servidor iniciado. Esperando cliente...");

            try (Socket socket = servidor.accept()) {

                System.out.println("Cliente conectado");

                BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

                String mensaje;

                while ((mensaje = entrada.readLine()) != null) {

                    System.out.println("Recibido: " + mensaje);

                    // Separar el comando de sus parámetros
                    String[] partes = mensaje.trim().split("\\s+", 2);
                    String comando = partes[0].toUpperCase();

                    switch (comando) {

                        case "HOLA":
                            salida.println("Hola, cliente");
                            break;


                        case "SUMA":
                            if (!(partes.length < 3)) {
                                try {
                                    int n1 = Integer.parseInt(partes[1]);
                                    int n2 = Integer.parseInt(partes[2]);

                                    salida.println(n1+n2);
                                    break;
                                } catch (NumberFormatException e) {
                                    System.out.println("ERROR: Alguno de los parámetros no es entero");
                                }

                            }

                        default:
                            salida.println("ERROR: Comando no reconocido");
                    }

                    // Finalizar si el comando es FIN
                    if (comando.equals("FIN")) {
                        break;
                    }
                }

                System.out.println("Cliente desconectado");
            }
        }

        System.out.println("Servidor finalizado");
    }
}
