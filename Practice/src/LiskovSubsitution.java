import java.util.TreeSet;

class Parent {


    void displayParent() {
        System.out.println("parent");
    }

}

class Child extends Parent {

    void displayChild (){
        System.out.println("child");

    }

}

class Tester  {

    Parent p;



    public Tester(Parent p){

        this.p=p;


        System.out.println("hello");
    }


}

public class LiskovSubsitution {

    public static void main(String[] args) {

      /*  Child c = new Child();

        Parent p = new Parent();

        Tester t = new Tester(c);*/ //we should pass parent object or child object here

        Child child = new Child();

        System.out.println(child);



    }



}
