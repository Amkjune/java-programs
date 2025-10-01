public class ReverseString {
    public static void main(String[] args) {
        String name = "aman";

        for(int i=name.length()-1; i>=0; i--){
            System.out.println(name.charAt(i));
        }
    }
}
