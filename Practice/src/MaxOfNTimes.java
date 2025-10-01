import java.util.HashMap;
import java.util.Map;

public class MaxOfNTimes {

    public static void main(String[] args) {


        int[] array = {5,5,5,5,5};

        MaxOfNTimes abc = new MaxOfNTimes();

        int result =  abc.solution(array);

        System.out.println(result);

    }

    public  int solution(int[] A){

        // 3 -3
        //8-1
        //2 -2

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i =0; i< A.length;i++) {

            if(map.containsKey(A[i])){
                map.put(A[i], map.getOrDefault(A[i], null)+1) ;

            }
            else {
                map.put(A[i], 1);

            }


        }


        Integer  max =0;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {

            if(entry.getKey() == entry.getValue()) {

                if(entry.getKey() > max) {
                    max = entry.getKey();
                }


            }


        }


        return max;



    }
}
