import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class App11 {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        Stream<Integer> stream = list.stream();
        stream.forEach(System.out::println); // 메서드 참조
        // stream.forEach(n -> System.out.println(n)); // 람다 표현식
    }
}
