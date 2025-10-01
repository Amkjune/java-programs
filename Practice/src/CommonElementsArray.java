import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CommonElementsArray {
    public static void main(String[] args) {
        int [] num1 = {1,2,3};

        int [] num2 ={2,3,5};

        Set<Integer> setvalue = new HashSet<>();

        for(int i: num1){

           setvalue.add(i);
        }

        for(int i: num2) {

            if(!setvalue.add(i)){
                System.out.println("repeating is ::" + i);
            }
        }



    }
}
