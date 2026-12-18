import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Topic 7: Collections Framework (List, Set, Queue, Deque, Map, Sorting).
 */
class CollectionsFramework {
    public static void main(String[] args) {
        // List (ordered, allows duplicates)
        List<String> languages = new ArrayList<>(List.of("Java", "Python", "SQL", "Java"));
        languages.sort(Comparator.naturalOrder());
        System.out.println("Sorted List : " + languages);

        // Set (unique elements)
        Set<String> uniqueLanguages = new HashSet<>(languages);
        System.out.println("Unique Set  : " + uniqueLanguages);

        // PriorityQueue (min-heap ordering)
        PriorityQueue<Integer> tasks = new PriorityQueue<>(List.of(30, 10, 20));
        System.out.print("PriorityQueue poll order: ");
        while (!tasks.isEmpty()) {
            System.out.print(tasks.poll() + " ");
        }
        System.out.println();

        // Deque (stack / double-ended queue)
        Deque<String> history = new ArrayDeque<>();
        history.push("Home");
        history.push("Courses");
        history.push("Assessments");
        System.out.println("Most recent page: " + history.pop());

        // Map (key-value lookup)
        Map<String, Integer> courseHours = new HashMap<>();
        courseHours.put("Core Java", 40);
        courseHours.put("Spring Boot", 35);
        courseHours.put("SQL", 20);
        courseHours.forEach((k, v) -> System.out.println("  " + k + " -> " + v + " hrs"));
    }
}
