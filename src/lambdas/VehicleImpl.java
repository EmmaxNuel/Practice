package lambdas;

public class VehicleImpl {
    static void main(String[] args) {
        Vehicle vehicle = (double distance)->{
            System.out.println("Vehicle is accelerated for " + distance + " KM");
        };



        Vehicle rocket = (double distance) ->{
            System.out.println("I am a ROCKET and I am accelerating at " + distance + " Kms");
        };

        Vehicle jet = (double distance) ->{
            System.out.println("I am a JET and I am accelerating at " + distance + " Kms");
        };

        Vehicle train = (double distance) ->{
            System.out.println("I am a TRAIN and I am accelerating at " + distance + " Kms");
        };

        Vehicle tricycle = (double distance) ->{
            System.out.println("I am a TRICYCLE and I am accelerating at " + distance + " Kms");
        };

        Vehicle bus = (double distance) ->{
            System.out.println("I am a BUS and I am accelerating at " + distance + " Kms");
        };

        printDistanceCoveredBy(vehicle, rocket,train,tricycle, jet,bus);

    }


    private static void printDistanceCoveredBy(Vehicle vehicle, Vehicle rocket, Vehicle jet, Vehicle train, Vehicle tricycle, Vehicle bus){
        vehicle.accelerate(110);
        rocket.accelerate(10);
        jet.accelerate(20);
        train.accelerate(1000);
        tricycle.accelerate(200);
        bus.accelerate(10000);


    }
}
