package ud3.serv_sec;


import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente1 {

    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        try (Socket socket = new Socket("localhost", 5000)) {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            String mensaje;
            String respuesta;
            do {
                System.out.print("Introduce mensaje: ");
                mensaje = teclado.nextLine();

                salida.println(mensaje);
                respuesta = entrada.readLine();
                if (respuesta == null) {
                    break;
                }
                System.out.println("Servidor: " + respuesta);
            } while (!mensaje.equalsIgnoreCase("FIN"));
        }
    }
}
