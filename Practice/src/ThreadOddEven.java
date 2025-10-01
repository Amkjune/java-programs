public class ThreadOddEven {
    public static void main(String[] args) {
        OddEven sharedObj = new OddEven(); // we make one object of the class so it is shared between threads
        Thread t1 = new Thread(sharedObj);
        Thread t2 = new Thread(sharedObj);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }



}


class OddEven implements Runnable{
    private final Object lock = new Object();
    private int i = 1;

    @Override
    public void run() {

        synchronized (lock) {

            while (true){
                lock.notify();

                if (i>10){
                    break;
                }
                if (i % 2 == 0) {
                    System.out.println(Thread.currentThread().getName() + " -> " + i +"number is even");
                   // notify();
                } else {
                    System.out.println(Thread.currentThread().getName() + " -> " + i + "Number is odd");
                   // notify();
                }
                i++;


                try {
                    lock.wait(); //releases the lock and waits until notified

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

            }



        }
    }



}




