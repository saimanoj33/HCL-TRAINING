import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Wednesday practice: Common Java operations on Lists, Sets, Maps, and Strings.
 */
public class operations {
    public static void main(String[] args) {
        // 1. Remove duplicates while preserving insertion order
        List<String> rawCities = List.of("Hyderabad", "Chennai", "Hyderabad", "Pune", "Chennai");
        Set<String> uniqueCities = new LinkedHashSet<>(rawCities);
        System.out.println("Unique cities: " + uniqueCities);

        // 2. Frequency count using Collectors.groupingBy
        Map<String, Long> cityFrequency = rawCities.stream()
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println("Frequencies  : " + cityFrequency);

        // 3. Reverse and binary search on sorted list
        List<Integer> values = new ArrayList<>(List.of(40, 10, 30, 20, 50));
        Collections.sort(values);
        int idx = Collections.binarySearch(values, 30);
        System.out.println("Sorted values: " + values + " | Index of 30: " + idx);

        Collections.reverse(values);
        System.out.println("Reversed     : " + values);

        // 4. Palindrome check
        String word = "level";
        String reversed = new StringBuilder(word).reverse().toString();
        System.out.println("Is '" + word + "' palindrome? " + word.equalsIgnoreCase(reversed));
    }
}
