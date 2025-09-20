package hilos;

public class Hilos {
    public static void main(String[] args) {
        System.out.println("Iniciando el hilo...\n");

        // Crear e iniciar el hilo
        MensajeThread hilo = new MensajeThread();
        hilo.start(); // Llama internamente al método run()

        System.out.println("El hilo se ha iniciado.");
    }
}
