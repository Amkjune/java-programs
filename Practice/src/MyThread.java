

class MyFirstThread extends Thread {

    @Override
    public void run (){
        for (int i=0;i<10;i++) {

            System.out.println("value of i is " +i+ "from "+Thread.currentThread().getName());

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }


}

public class MyThread  {



    public static void main(String[] args) throws InterruptedException {



        MyFirstThread thread1 = new MyFirstThread();
        thread1.setName("Thread-1");
        thread1.start();



        MyFirstThread thread2 = new MyFirstThread();
        thread2.setName("Thread-2");
        thread2.start();


        Thread mainThread = Thread.currentThread();
        System.out.println("Main thread: " + mainThread.getName());



    }



}
