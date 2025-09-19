public class Car {

    private Speaker speaker;
    private Tire tire;
    
    public Car(Speaker speaker, Tire tire) {
        this.speaker = speaker;
        this.tire = tire;
    }

    public void start() {
        speaker.playMusic();
        tire.inflate();
    }    
}
