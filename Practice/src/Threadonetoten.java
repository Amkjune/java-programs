import java.util.Arrays;
import java.util.List;

public class Threadonetoten extends Thread {
    public void run(){
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        for (int i: numbers
             ) {
            System.out.println(i);

        }
    }
    public static void main(String[] args) {
        Threadonetoten Thread = new Threadonetoten();
        Thread.start();

    }
}
