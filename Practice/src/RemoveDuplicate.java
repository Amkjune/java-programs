import java.util.HashSet;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] number = {7,9,3,2,1,1,4,4};
        HashSet<Integer> num2 = new HashSet<>();
        for (int i: number
             ) {
            num2.add(i);

        }
        System.out.println(num2);
    }
}
