public class Palindrome {
    public static void main(String[] args) {

        String name = "amma";
        StringBuilder name2 = new StringBuilder(name);
        String reverseName = name2.reverse().toString();

        Boolean reverseflag = false;

        for(int i=0; i<name.length(); i++){
            if(name.charAt(i)== reverseName.charAt(i)){
                reverseflag = true;
                continue;
            }
            else{
               // System.out.println("not palindrom");
                reverseflag = false;
                break;
            }



        }
        if(reverseflag == true){
            System.out.println("palindrom");
        }
        else{
            System.out.println("not palindrom");
        }



    }
}
