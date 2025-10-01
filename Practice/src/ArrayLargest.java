public class ArrayLargest {
    public static void main(String[] args) {
        int[] numbers = {2,5,1,7,9};
        int a=0,n=0;
        for (int i: numbers
             ) {
            if (i >= a ){
                a=i;


            }
            else{
                continue;
            }


        }
        System.out.println(a);
    }
}
