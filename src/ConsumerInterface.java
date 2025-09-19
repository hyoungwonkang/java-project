@FunctionalInterface
public interface ConsumerInterface<T> { // Type parameter

    // 추상 메서드
    T myCall();

    // 디폴트 메서드
    default void printDefault() {
        System.out.println("ConsumerInterface - default method");
    }

    // static 메서드
    static void printStatic() {
        System.out.println("ConsumerInterface - static method");
    }
}