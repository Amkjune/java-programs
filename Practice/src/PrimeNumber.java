import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PrimeNumber {

    public boolean isPrime(int a) {
        if (a <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(a); i++) {
            if (a % i == 0) {
                return false;
            }
        }
        return true;
    }

    private void printPrime() {
        List<Integer> obj5 = Arrays.asList(4, 6, 7, 8, 9);

        boolean containsPrime = obj5.stream().anyMatch(this::isPrime);
        System.out.println("Contains prime? " + containsPrime);
    }

    public static void main(String[] args) {
        new PrimeNumber().printPrime();



        List<String> sentences = new ArrayList<>();
        sentences.add("Hello World");
        sentences.add("Java Streams");


        List<String> words = sentences.stream()
                .flatMap(s -> Arrays.stream(s.split(" ")))
                .collect(Collectors.toList());

        System.out.println(words); // [Hello, World, Java, Streams]
    }
}

