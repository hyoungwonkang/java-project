// 메소드 참조

import java.util.function.Function;
import java.util.function.Predicate;

public class App6 {
    public static Boolean isEven(int num) {
        return num % 2 == 0;
    }
    
    public static void main(String[] args) {
        // 메소드 참조
        Predicate<Integer> func = App6::isEven;
        // System.out.println(func.test(10));
        // System.out.println(func.test(5));

        // 람다 표현식
        Function<String, String> func1 = (str) -> str.toUpperCase();
        // System.out.println(func1.apply("hello"));
        // 특정 타입의 인스턴스 메소드 참조
        Function<String, String> func2 = String::toUpperCase;
        // System.out.println(func2.apply("hello"));
    }
}
