import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamExample2 {
    public static void main(String[] args) {
        //new PrimeNumber().printPrime();


        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(3);
        arr.add(5);
        arr.add(6);
        arr.add(5);
        arr.add(6);
        Long a = arr.stream().count();

        // arr.stream().sorted().collect(Collectors.toList()).forEach(System.out::println);
        //arr.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList()).forEach(System.out::println);
        arr.stream().map(n -> n * 2).filter(n -> n > 10).forEach(System.out::println);


        ArrayList<String> str = new ArrayList<>();
        str.add("aman");
        str.add("aman");
        str.add("kiran");
        str.add("Azad");
        Long b = str.stream().filter(n -> n.equals("aman")).count();
        Long c = str.stream().filter(n -> n.startsWith("A") || n.startsWith("a")).count();
        str.stream().filter(n -> n.startsWith("A")).forEach(System.out::println);
        str.stream().map(n -> n.toUpperCase()).forEach(System.out::println);
        System.out.println(c);


        //long string
        List<String> obj3 = Arrays.asList("aman", "azad", "Amanpreet");
        String longestString = obj3.stream().max(Comparator.comparingInt(n -> n.length())).orElse(null);
        System.out.println(longestString);

        //Calculate the average age of a list of Person objects using Java streams:

        List<PersonAge> obj4 = Arrays.asList(new PersonAge("Aman", 29),
                new PersonAge("kiran", 30),
                new PersonAge("Ankit", 40));

        double averageAge = obj4.stream().mapToInt(PersonAge::getAge).average().orElse(0);
        System.out.println(averageAge);

        //Check if a list of integers contains a prime number using Java streams:

    }
        public class PrimeNumber {

            void printPrime() {
                List<Integer> obj5 = Arrays.asList(4, 6, 7, 8, 9);
                boolean containsPrime = obj5.stream().anyMatch(this::isPrime);
                System.out.println(containsPrime);
            }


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





        }

    }





