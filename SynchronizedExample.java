class Counter {
    private int count = 0;

    // This method is not thread-safe.
    // public void increment() { count++; }

    // This is a synchronized method. Only one thread can execute it at a time on a
    // given Counter instance.
    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

public class SynchronizedExample {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // With synchronized, the result will always be 2000.
        // Without it, the result would be unpredictable and likely less than 2000 due
        // to race conditions.
        System.out.println("Final count: " + counter.getCount());
    }
}