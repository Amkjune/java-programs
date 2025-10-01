
class Student {
    int studentrollno;
    String name;
    static String name1="amy"; // static variable

    private void displayobj(){
        int regno=45; //local variable
        System.out.println(regno);

    }

    void display(){
        int regno=45; //local variable
        System.out.println(regno);
        displayobj();

    }

    void address(){
        String address="Canada";
        System.out.println(address);
        // System.out.println(regno);
        System.out.println(name); //global variable
    }



}

public class VariablesExample {



    public static void main(String[] args) { //static variables only used in static method

        //Student obj = new Student();

        System.out.println(Student.name1);




    }

}
