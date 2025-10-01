
public class ThreadsLockBasics {

    private static int sharedCounter = 0;

    public static void main(String[] args) {
        // Create two threads that increment sharedCounter
        Thread t1 = new Thread(new CounterTask());
        Thread t2 = new Thread(new CounterTask());

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print final result
        System.out.println("Final value of sharedCounter: " + sharedCounter);
    }

    static class CounterTask implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 1000; i++) {
                sharedCounter++; // <-- No synchronization here
            }
        }
    }
}

