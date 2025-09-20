package sumaprogresiva;

public class SumaProgresiva {
    public static void main(String[] args) {
        System.out.println("Iniciando el hilo con Runnable...\n");

        // Crear el Runnable
        SumadorRunnable tarea = new SumadorRunnable();

        // Pasar el Runnable a un objeto Thread
        Thread hilo = new Thread(tarea);

        // Iniciar el hilo
        hilo.start();

        System.out.println("El hilo de suma se ha iniciado correctamente.");
    }
}
