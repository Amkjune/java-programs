import java.util.LinkedHashMap;
import java.util.Map;

public class NonRepeatedString {
    public static void main(String[] args) {

        String str = "amanpreet";
        Map <Character, Integer> charCount = new LinkedHashMap<>();
        for (Character c: str.toCharArray()
             ) {
            charCount.put(c, charCount.getOrDefault(c,0)+1);

        }
        for (Map.Entry<Character, Integer> obj: charCount.entrySet()
             ) {
            if(obj.getValue()==1){
                System.out.println(obj.getKey());
                break;
            }
            
        }

    }

}
