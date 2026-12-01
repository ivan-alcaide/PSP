
package ud3.boletin3.ej1;

import java.net.ServerSocket;
import java.net.Socket;

public class ServidorMultihilo {

    public static void main(String[] args) throws Exception {

        int contadorClientes = 1;

        try (ServerSocket servidor = new ServerSocket(5000)) {

            System.out.println("Servidor iniciado. Esperando clientes...");

            while (true) {

                Socket socket = servidor.accept();

                String nombre = "Cliente-" + contadorClientes++;

                System.out.println(nombre + " conectado");

                // Crear manejador para el cliente
                ManejadorCliente manejador = new ManejadorCliente(socket);

                // Crear e iniciar hilo independiente
                Thread hilo = new Thread(manejador, nombre);

                hilo.start();
            }
        }
    }
}
