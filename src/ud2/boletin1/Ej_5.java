package ud2.boletin1;



import java.util.Random;

class Almacen {

    private int cantidad = 0;
    private final int MAXIMO = 600;

    public synchronized boolean obtener(int necesaria) {

        try {

            while (cantidad < necesaria) {

                System.out.println(Thread.currentThread().getName()
                        + " esperando recursos...");

                wait();
            }

            cantidad -= necesaria;

            System.out.println(Thread.currentThread().getName()
                    + " obtiene " + necesaria
                    + ". Quedan: " + cantidad);

            return true;

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return false;
        }
    }

    public synchronized void reponer(int cantidadReponer) {

        int anterior = cantidad;

        cantidad += cantidadReponer;

        if (cantidad > MAXIMO) {
            cantidad = MAXIMO;
        }

        System.out.println("SUMINISTRADOR repone "
                + (cantidad - anterior)
                + ". Almacen: " + cantidad);

        notifyAll();
    }
}

class Proceso implements Runnable {

    private Almacen almacen;
    private Random random = new Random();

    public Proceso(Almacen almacen) {
        this.almacen = almacen;
    }

    @Override
    public void run() {

        while (true) {

            int necesaria = random.nextInt(16) + 10;

            // Obtener recursos
            if (!almacen.obtener(necesaria)) {
                break;
            }

            int tiempo = random.nextInt(401) + 100;

            System.out.println(Thread.currentThread().getName()
                    + " realizando actividad durante "
                    + tiempo + " ms");

            try {

                Thread.sleep(tiempo);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;
            }

            System.out.println(Thread.currentThread().getName()
                    + " ha terminado su actividad.");
        }

        System.out.println(Thread.currentThread().getName()
                + " finalizado.");
    }
}

class Suministrador implements Runnable {

    private Almacen almacen;
    private Random random = new Random();

    public Suministrador(Almacen almacen) {
        this.almacen = almacen;
    }

    @Override
    public void run() {

        while (true) {

            try {

                Thread.sleep(1000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;
            }

            int cantidad = random.nextInt(71) + 50;

            almacen.reponer(cantidad);
        }
    }
}

public class Ej_5 {

    public static void main(String[] args) {

        Almacen almacen = new Almacen();

        // Creamos los 10 procesos
        for (int i = 1; i <= 10; i++) {

            Thread proceso = new Thread(
                    new Proceso(almacen), "Proceso-" + i);

            proceso.start();
        }

        // Creamos el suministrador
        Thread suministrador = new Thread(
                new Suministrador(almacen), "Suministrador");

        suministrador.start();
    }
}

