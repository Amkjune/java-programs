import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class comparaterExample {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));
       // people.sort((p1, p2) -> p1.age - p2.age);
      //  people.sort((p1, p2) -> p1.age - p2.age);  // using lambda
        List<Person> list = people.stream().sorted((p1, p2) -> p1.age - p2.age).collect(Collectors.toList());

        for (Person p: list
             ) {
            System.out.println(p.toString());

        }

        //System.out.println(people);
    }
}
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return name + " (" + age + ")";
        // or add getter setter here
    }
}
