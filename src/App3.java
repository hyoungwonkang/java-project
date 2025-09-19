public class App3 {
    public static void main(String[] args) {
        ConsumerInterface<String> obj = () -> "Hello, Lambda";
        System.out.println(obj.myCall());
    }
}
