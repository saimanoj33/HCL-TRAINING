import java.util.HashMap;
import java.util.Map;

/**
 * Topic 17: Immutable Maps (Map.of, Map.ofEntries, Map.copyOf).
 */
class ImmutableMapExamples {
    public static void main(String[] args) {
        // Up to 10 key-value pairs with Map.of
        Map<String, String> statusCodes = Map.of(
            "200", "OK",
            "201", "Created",
            "400", "Bad Request",
            "404", "Not Found"
        );
        System.out.println("HTTP Status Map: " + statusCodes);

        // Arbitrary number of entries with Map.ofEntries
        Map<String, Integer> topicWeeks = Map.ofEntries(
            Map.entry("Core Java", 2),
            Map.entry("SQL & RDBMS", 1),
            Map.entry("Spring Boot", 3),
            Map.entry("React", 2)
        );
        System.out.println("Topic Weeks: " + topicWeeks);

        // Defensive copy via Map.copyOf
        Map<String, Integer> mutable = new HashMap<>(topicWeeks);
        mutable.put("Docker", 1);
        Map<String, Integer> frozen = Map.copyOf(mutable);
        System.out.println("Frozen Copy: " + frozen);
    }
}
