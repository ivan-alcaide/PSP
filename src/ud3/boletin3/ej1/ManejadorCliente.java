
package ud3.boletin3.ej1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ManejadorCliente implements Runnable {

    private Socket socket;

    public ManejadorCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try (Socket cliente = socket) {

            BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));

            PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);

            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {

                System.out.println(Thread.currentThread().getName() + ": " + mensaje);

                // Separar el comando de sus parámetros
                String[] partes = mensaje.trim().split("\\s+", 2);
                String comando = partes[0].toUpperCase();

                switch (comando) {

                    case "HOLA":
                        salida.println("Hola, cliente");
                        break;

                    case "SUMA":

                        try {

                            String[] numeros = partes[1].split("\\s+");

                            int n1 = Integer.parseInt(numeros[0]);
                            int n2 = Integer.parseInt(numeros[1]);

                            salida.println(n1 + n2);

                        } catch (Exception e) {

                            salida.println("ERROR: Introduce dos números enteros");
                        }

                        break;

                    case "MAYUS":

                        if (partes.length > 1) {
                            salida.println(partes[1].toUpperCase());
                        } else {
                            salida.println("ERROR: Falta el texto");
                        }

                        break;

                    case "FIN":
                        salida.println("Conexión finalizada");
                        break;

                    default:
                        salida.println("ERROR: Comando no reconocido");
                }

                // Finalizar únicamente este cliente
                if (comando.equals("FIN")) {
                    break;
                }
            }

        } catch (Exception e) {

            System.out.println("Error en el cliente: " + e.getMessage());

        } finally {

            System.out.println(Thread.currentThread().getName() + " desconectado");
        }
    }
}
