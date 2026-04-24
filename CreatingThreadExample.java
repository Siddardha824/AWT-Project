
public class CreatingThreadExample {
    public static void main(String[] args) {
        Thread worker = new Thread(() -> {
            System.out.println("Worker thread started. Doing some work for 3 seconds...");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
            }
            System.out.println("Worker thread finished.");
        });

        worker.start();
        System.out.println("Main thread is waiting for the worker to finish.");

        // The main thread will pause here and wait for the 'worker' thread to terminate.
        
        try {worker.join(); } catch (InterruptedException e) {}

        System.out.println("Main thread continues now that the worker is done.");
    }
}