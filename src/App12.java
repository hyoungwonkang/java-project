import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class App12 {

    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "banana", "cherry", "pineapple", "grape");
    
        // fruits.stream()
        //     .filter(fruit -> fruit.startsWith("p")) // filter: 중개 메서드
        //     .forEach(System.out::println); // forEach: 터미널 메서드

        // fruits.stream()
        //     .map(String::toUpperCase) // map: 중개 메서드
        //     .forEach(System.out::println); // forEach: 터미널 메서드

        List<String> filteredFruits = fruits.stream()
            .filter(fruit -> fruit.startsWith("p")) // filter: 중개 메서드
            .collect(Collectors.toList());
            
        System.out.println(filteredFruits);

        filteredFruits.forEach(System.out::println);
        
    }
}
