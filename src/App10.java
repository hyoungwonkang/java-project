import java.util.ArrayList;
import java.util.List;

class Person1 {
    String name;
    int age;

    public Person1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    @Override
    public String toString() {
        return "Person [name=" + name + ", age=" + age + "]";
    }

    
}

public class App10 {
    public static void main(String[] args) {

        List<Person1> people = new ArrayList<>();

        people.add(new Person1("Alice", 30));
        people.add(new Person1("Bob", 25));
        people.add(new Person1("Charlie", 35));
        people.add(new Person1("David", 28));
        people.add(new Person1("Eve", 22));

        people.forEach(System.out::println); // Consumer<Person>

    }
}
