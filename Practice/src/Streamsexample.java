import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streamsexample {

    public static void main(String[] args) {

        Employee[] arrayOfEmps = {
                new Employee(1, "Jeff Bezos", 100000.0),
                new Employee(2, "Bill Gates", 200000.0),
                new Employee(3, "Mark Zuckerberg", 300000.0)
        };

        ArrayList<String> names = new ArrayList<>();

        names.add("ammy");
        names.add("rahul");
        names.add("rohit");
        names.add("priya");

        List list = names.stream().filter(name -> name.startsWith("p")).collect(Collectors.toList());

        System.out.println(list.size());
        System.out.println(list.get(0));

        Integer[] intarray = {3,4,2,6,7,8,19,22};
        //lazy loading

                List<Integer> listfiltered =  Arrays.stream(intarray).filter(n ->  n%2 ==0 ).filter(n -> n<10).collect(Collectors.toList());


        for (Integer i: listfiltered
             ) {
            System.out.println(i);

        }


        try {

            // Creating an exception
            NumberFormatException ex = new NumberFormatException("Primary Exception");

            // Setting the cause of the exception
            ex.initCause(new NullPointerException("Root cause of the exception"));

            // Throwing the exception with a cause
            throw ex;
        }

        catch (NumberFormatException ex) {

            // Displaying the primary exception
            System.out.println("Caught Exception: " + ex);

            // Displaying the root cause of the exception
            System.out.println("Cause of Exception: " + ex.getCause());
        }

        catch (Exception ex) {
            System.out.println("hello");
        }








    }

}
