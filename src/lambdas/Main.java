package lambdas;

public class Main {
    static void main(String[] args) {
        Vehicle car = new Car();
        car.accelerate(1000);

        Vehicle wheelBarrow = new WheelBarrow();
        wheelBarrow.accelerate(10);

        Vehicle bike = new Bike();
        bike.accelerate(10);
    }
}
