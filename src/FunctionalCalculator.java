import java.util.function.BiFunction;

public class FunctionalCalculator {

    public static Integer calculate(int num1, int num2, BiFunction<Integer, Integer, Integer> operation) {
        try {
            return operation.apply(num1, num2);
        } catch (Exception e) {
            System.out.println("Error during calculation: " + e.getMessage());
            return null;
        }
    }
}