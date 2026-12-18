import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Java Streams practice exercises: filter, map, distinct, sorted, grouping.
 */
public class javastreams {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(12, 5, 8, 12, 19, 4, 8, 25);

        // Even numbers sorted uniquely
        List<Integer> sortedEvens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .distinct()
                .sorted()
                .toList();
        System.out.println("Unique sorted evens: " + sortedEvens);

        // Squares of numbers > 10
        List<Integer> squaresAbove10 = numbers.stream()
                .filter(n -> n > 10)
                .map(n -> n * n)
                .toList();
        System.out.println("Squares (>10)      : " + squaresAbove10);

        // Group words by length
        List<String> skills = List.of("Java", "SQL", "Spring", "Git", "Docker", "React");
        Map<Integer, List<String>> groupedByLength = skills.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped by length  : " + groupedByLength);
    }
}
