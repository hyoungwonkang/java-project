public class App {
    public static void main(String[] args) throws Exception {
        SingletoneDemo obj1 = SingletoneDemo.getInstance();
        SingletoneDemo obj2 = SingletoneDemo.getInstance();

        if (obj1 == obj2) {
            System.out.println("레퍼런스 동일");
        }
        
        if (obj1.equals(obj2)) {
            System.out.println("내용이 동일");
        }
    }
}
