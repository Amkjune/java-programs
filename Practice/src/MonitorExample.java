
import java.io.*;

class SharedDataPrinter
{
    // Monitor implementation is carried on by Using synchronous method
    synchronized public void display(String str)
    {

        for (int i = 0; i < str.length(); i++)
        {
            System.out.print(str.charAt(i));

            // Try-catch block for exceptions because sleep() method is used
            try
            {
                // Making thread to sleep for nanoseconds as passed in the arguments
                Thread.sleep(1000);
            }
            catch (Exception e) {
            }
        }
    }
}

class Thread1 extends Thread {

    SharedDataPrinter p;

    public Thread1(SharedDataPrinter p)
    {

        this.p = p;
    }

    public void run()
    {

        p.display("Geeks");
    }
}

class Thread2 extends Thread {

    SharedDataPrinter p;

    public Thread2(SharedDataPrinter p) { this.p = p; }

    public void run()
    {

        p.display(" for Geeks");
    }
}

public class MonitorExample
{
    public static void main(String[] args)
    {
        SharedDataPrinter printer = new SharedDataPrinter();

        Thread1 t1 = new Thread1(printer);
        Thread2 t2 = new Thread2(printer);

        t1.start();
        t2.start();
    }
}