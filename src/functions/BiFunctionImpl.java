package functions;

import java.util.function.BiFunction;

public class BiFunctionImpl {
    static void main(String[] args) {
        BiFunction<String , String , String> biFunction = (name, email) -> name + email{
            System.out.println(biFunction.apply("Emmanuel", "ola@gmail.com"));
        };

        }

}
