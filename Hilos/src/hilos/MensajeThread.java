package hilos;

public class MensajeThread extends Thread {

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Este es un mensaje desde un hilo (" + i + ")");
                Thread.sleep(2000); // Espera 2 segundos
            }
        } catch (InterruptedException e) {
            System.out.println("El hilo fue interrumpido: " + e.getMessage());
        }
    }
}
