import java.util.ArrayList;

public class VovelConsonant {
    public static void main(String[] args) {
        ArrayList<Character> vovels = new ArrayList<>();

        vovels.add('a');
        vovels.add('e');
        vovels.add('i');
        vovels.add('o');
        vovels.add('u');


        String name = "amanpreet";

        int countvovels = 0;
        int countconsonant = 0;
        for(int i =0; i<name.length(); i++){
            if(vovels.contains(name.charAt(i))) {
                countvovels++;
            }
        }

        System.out.println(countvovels);


    }


}
