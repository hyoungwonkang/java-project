import java.util.function.BiFunction;
import java.util.function.Supplier;

class Member {
    private String name;
    private int age;

    public Member() {}
    public Member(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Member [name=" + name + ", age=" + age + "]";
    }

}

public class App9 {
    public static void main(String[] args) {
        Supplier<Member> supplier = Member::new;
        // Supplier<Member> supplier = () -> new Member(); // 람다 표현식
        System.out.println(supplier.get());

        BiFunction<String, Integer, Member> func1 = Member::new;
        // BiFunction<String, Integer, Member> func2 = (name, age) -> new Member(name, age); // 람다 표현식
        System.out.println(func1.apply("홍길동", 10));
    }
}
