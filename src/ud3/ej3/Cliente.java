
package ud3.ej3;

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
            String opcion;
            do {

                System.out.println("\n--- MENU ---");
                System.out.println("1. Saludo");
                System.out.println("2. Saludo personalizado");
                System.out.println("3. Calculadora");
                System.out.println("4. Enviar mensajes");
                System.out.println("5. Salir");
                System.out.print("Elige una opción: ");

                opcion = teclado.nextLine();

                switch (opcion) {

                    case "1":
                        mensaje = "HOLA";
                        salida.println(mensaje);
                        System.out.println("Servidor: " + entrada.readLine());
                        break;

                    case "2":

                        System.out.print("Introduce tu nombre: ");
                        String nombre = teclado.nextLine();

                        System.out.print("Introduce tu edad: ");
                        int edad = Integer.parseInt(teclado.nextLine());

                        salida.println("SALUDO " + nombre + " " + edad);

                        System.out.println("Respuesta: " + entrada.readLine());
                        break;

                    case "3":

                        System.out.print("Primer número: ");
                        int n1 = Integer.parseInt(teclado.nextLine());

                        System.out.print("Segundo número: ");
                        int n2 = Integer.parseInt(teclado.nextLine());

                        salida.println("SUMA " + n1 + " " + n2);

                        System.out.println("Resultado recibido: " + entrada.readLine());
                        break;

                    case "4":

                        do {

                            System.out.print("Introduce mensaje: ");
                            mensaje = teclado.nextLine();

                            salida.println(mensaje);

                            respuesta = entrada.readLine();

                            System.out.println("Servidor: " + respuesta);

                        } while (!mensaje.equalsIgnoreCase("FIN"));

                        break;

                    case "5":

                        salida.println("FIN");
                        System.out.println("Servidor: " + entrada.readLine());
                        break;

                    default:
                        System.out.println("Opción no válida");
                }

            } while (!opcion.equals("5"));
        }

        System.out.println("Cliente finalizado");
    }
}
