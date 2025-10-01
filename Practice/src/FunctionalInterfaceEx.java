public class FunctionalInterfaceEx {
    public static void main(String[] args) {
        // Using a lambda expression to implement the interface
        Greeting great = (name) -> {
            System.out.println(name);
        };

        great.sayHello("amy");

    }



}




