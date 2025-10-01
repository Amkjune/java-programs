import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DistintElement {
    public static void main(String[] args) {
        int[] arrayobj = {4,7,2,1,9,2,1,2};
        //List<String> stream = Arrays.stream(arrayobj).distinct().collect(Collectors.toList());

        //List<Integer> list = Arrays.stream(arrayobj).distinct().boxed().collect(Collectors.toList());
        //List<Integer> list = Arrays.stream(arrayobj).distinct().map(n -> n*n).boxed().collect(Collectors.toList());

        List<Integer> list = Arrays.stream(arrayobj).distinct().map(n -> n*n).filter(a-> a>16).boxed().collect(Collectors.toList());
        Long n = Arrays.stream(arrayobj).count();
        System.out.println(n);

        for (int i: list
             ) {
            System.out.println("distinct Variables are" + i);

        }

    }
}
