import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MergeLists {

    public static void main(String[] args) {


        //Merge two sorted lists into a single sorted list using Java streams:

        List<Integer> obj = Arrays.asList(3, 6, 1, 2);
        List<Integer> obj2 = Arrays.asList(5, 9, 2, 1);
        // Merge and sort both lists into a new list
        Stream.concat(obj.stream(), obj2.stream()).distinct()
                .sorted()
                .collect(Collectors.toList()).forEach(System.out::println);

    }

}
