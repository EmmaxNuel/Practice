package lambdas;

public class WheelBarrow implements Vehicle{
    @Override
    public void accelerate(double distance){{
        System.out.println(String.format("This wheelbarrow has covered a distance of %.2f kms", distance));
    }
    }
}
