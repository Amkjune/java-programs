import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class SortArray {
    public static void main(String[] args) {
        int[] number = {3,5,2,9,0};
        int[] num2 = Arrays.stream(number).sorted().toArray();
        //TreeSet<Integer> num3 = Arrays.stream(number).boxed().collect(Collectors.toCollection(TreeSet::new));

        for (int i: num2
             ) {
            System.out.println(i);
        }
        //System.out.println(num2);

    }

}
