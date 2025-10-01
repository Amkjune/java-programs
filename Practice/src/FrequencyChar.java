import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class FrequencyChar {
    public static void main(String[] args) {

        String name = "kirandeep";

        char[] chararray = name.toCharArray();


        HashMap<Character,Integer> map = new HashMap<>();

        for ( char c: chararray
             ) {

            if(map.containsKey(c)) {

                int value = map.get(c);
                map.put(c,value+1);

            } else {
                map.put(c,1);
            }

        }

        for (Map.Entry<Character,Integer> entry :map.entrySet()) {

            System.out.println(entry.getKey() +"    " +entry.getValue());

        }



    }
}
