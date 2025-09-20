package sumaprogresiva;

public class SumadorRunnable implements Runnable {

    @Override
    public void run() {
        int suma = 0;
        try {
            for (int i = 1; i <= 10; i++) {
                suma += i;
                System.out.println("Sumando: " + i);
                Thread.sleep(500); // Espera 0.5 segundos
            }
            System.out.println("Total: " + suma);
        } catch (InterruptedException e) {
            System.out.println("El hilo fue interrumpido: " + e.getMessage());
        }
    }
}
