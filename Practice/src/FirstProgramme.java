import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FirstProgramme {

    public static void main(String[] args) {

        HashMap<Integer, String>  maplist = new HashMap();

        maplist.put(1,"Ammy");
        maplist.put(2,"kiran");
        maplist.put(3,"azad");

        System.out.println(maplist.get(1));

        System.out.println(maplist.size());

        System.out.println(maplist.isEmpty());
        System.out.println(maplist.containsKey(3));

        for (Map.Entry<Integer,String> entry: maplist.entrySet()) {

            System.out.println(entry.getKey());
            System.out.println(entry.getValue());


        }

        for (String s: Arrays.asList(args)
             ) {

        }








    }


}
