
package ud3.boletin3.ej1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) throws Exception {

        Scanner teclado = new Scanner(System.in);

        try (Socket socket = new Socket("localhost", 5000)) {

            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            String mensaje;
            String respuesta;

            do {

                System.out.print("Introduce comando: ");
                mensaje = teclado.nextLine();

                // Enviar petición al servidor
                salida.println(mensaje);

                // Recibir respuesta
                respuesta = entrada.readLine();

                if (respuesta == null) {
                    System.out.println("Servidor desconectado");
                    break;
                }

                System.out.println("Servidor: " + respuesta);

            } while (!mensaje.trim().equalsIgnoreCase("FIN"));
        }

        System.out.println("Cliente finalizado");
    }
}
