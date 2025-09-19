public class App1 {
    public static void main(String[] args) {
        User user1 = new User.Builder()
            .id("java")
            .name("Luke")
            .email("luke@example.com")
            .phone("010-1234-5678")
            .age(10)
            .build();

        System.out.println(user1);
    }
}
