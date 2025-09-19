import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class App4 {
    public static void main(String[] args) {
        // Function<String, Integer> stringToInteger = (str) -> Integer.parseInt(str);
        // System.out.println(stringToInteger.apply("10") + 10);
        
        // Consumer<String> printMessage = (msg) -> System.out.println(msg);
        // printMessage.accept("Hello, Lambda!");
    
        // Supplier<String> supplier = () -> {
        //     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        //     return formatter.format(LocalDateTime.now());
        // };
        // System.out.println(supplier.get());

        // Predicate<Integer> isEven = (num) -> num % 2 == 0;
        // System.out.println(isEven.test(10));
        // System.out.println(isEven.test(5));

        BiFunction<Integer, Integer, Integer> func1 = (num1, num2) -> num1 + num2;

        System.out.println(func1.apply(1,2));
    }
}
