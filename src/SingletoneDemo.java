public class SingletoneDemo {
    // instance: 클래스의 유일한 인스턴스(객체)를 저장하는 변수
    // static: 클래스 레벨에서 공유되는 변수 (모든 객체가 같은 값을 공유)
    // volatile: 멀티스레드 환경에서 변수의 가시성을 보장하는 키워드
    private static volatile SingletoneDemo instance; 

    // 생성자 메서드
    private SingletoneDemo() {

    }

    public static SingletoneDemo getInstance() {
        if (instance == null) {
            synchronized(SingletoneDemo.class) {
                if (instance == null) {
                    instance = new SingletoneDemo();
                }
            }
        }
        
        return instance;
    }
}
