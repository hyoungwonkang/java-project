import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }


    public int getAge() {
        return age;
    }

    
}
public class App5 {
    public static void main(String[] args) {
    
        List<Person> people = new ArrayList<>();

        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 25));
        people.add(new Person("Charlie", 35));
        people.add(new Person("David", 28));
        people.add(new Person("Eve", 22));

        // people.forEach((person) -> {
        //     System.out.println(person.toString());
        // });

        // Comparator<Person> comparator = (p1, p2) -> {
        //     return p1.getAge() - p2.getAge();
        // };

        // Collections.sort(people, comparator);
    

        
        Comparator<Person> nameComparator = (p1, p2) -> {
            return p1.getName().compareTo(p2.getName());
        };

        Collections.sort(people, nameComparator);

        people.forEach((person) -> {
            System.out.println(person.toString());
        });
    }
}
