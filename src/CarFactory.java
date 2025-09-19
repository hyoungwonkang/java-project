public class CarFactory {
    public static Car createCar() {
        Tire tire = new HankookTire();

        Speaker speaker = new JBLSpeaker();

        return new Car(speaker, tire);
    }
}
