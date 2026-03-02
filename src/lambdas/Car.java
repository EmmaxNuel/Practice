package lambdas;

public class Car implements Vehicle{

    @Override
    public void accelerate(double distance){
        System.out.println(String.format(" This car has gone a distance of %.2f km", distance));
    }
}
