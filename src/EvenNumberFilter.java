import java.util.List;
import java.util.stream.Collectors;

public class EvenNumberFilter {

    public static List<Integer> filterEvenNumbers(List<Integer> numbers) {
        try {
            return numbers.stream()
                    .filter(n -> n % 2 == 0)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.out.println("Error filtering numbers: " + e.getMessage());
            return null;
        }
    }
}
