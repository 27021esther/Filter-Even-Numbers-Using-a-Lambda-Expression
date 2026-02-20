import java.util.function.BiFunction;

public class Main {

    public static void main(String[] args) {

        try {
            BiFunction<Integer, Integer, Integer> addition = (a, b) -> a + b;
            BiFunction<Integer, Integer, Integer> subtraction = (a, b) -> a - b;
            BiFunction<Integer, Integer, Integer> multiplication = (a, b) -> a * b;
            BiFunction<Integer, Integer, Integer> division = (a, b) -> a / b;

            int num1 = 10;
            int num2 = 5;

            Integer addResult = FunctionalCalculator.calculate(num1, num2, addition);
            Integer subResult = FunctionalCalculator.calculate(num1, num2, subtraction);
            Integer mulResult = FunctionalCalculator.calculate(num1, num2, multiplication);
            Integer divResult = FunctionalCalculator.calculate(num1, num2, division);

            System.out.println("Addition: " + num1 + " + " + num2 + " = " + addResult);
            System.out.println("Subtraction: " + num1 + " - " + num2 + " = " + subResult);
            System.out.println("Multiplication: " + num1 + " * " + num2 + " = " + mulResult);
            System.out.println("Division: " + num1 + " / " + num2 + " = " + divResult);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}