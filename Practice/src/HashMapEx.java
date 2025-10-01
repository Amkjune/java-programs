import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class HashMapEx {
    public static void main(String[] args) {
        HashMap<String,Integer> hashmapobj = new HashMap();

        ArrayList<String> names = new ArrayList<>();

        String[] array = {"Sourabh", "Anoop","Harsh", "Alok", "Tanuj","Ammy","Ammy"};

        for (String name: array
             ) {
            if (hashmapobj.containsKey(name)) {
                Integer value = hashmapobj.get(name);
                hashmapobj.put(name, value.intValue()+1);
            }
            else {
                hashmapobj.put(name, 1);
            }


        }

        for (Map.Entry <String, Integer> name: hashmapobj.entrySet()
             ) {
            System.out.println(name.getKey() + "--->" + name.getValue());

        }



    }
}
