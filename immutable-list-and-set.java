import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Topic 16: Immutable List & Set (List.of, Set.of, List.copyOf, Set.copyOf).
 */
class ImmutableListAndSet {
    public static void main(String[] args) {
        List<String> modules = List.of("Core Java", "JDBC", "Servlets", "Spring Boot");
        Set<Integer> batchIds = Set.of(101, 102, 103);

        System.out.println("Immutable List: " + modules);
        System.out.println("Immutable Set : " + batchIds);

        // Unmodifiable snapshot of a mutable list
        List<String> mutable = new ArrayList<>();
        mutable.add("HTML");
        mutable.add("CSS");
        List<String> snapshot = List.copyOf(mutable);
        mutable.add("JavaScript");

        System.out.println("Mutable list : " + mutable);
        System.out.println("CopyOf list  : " + snapshot);

        try {
            modules.add("Docker");
        } catch (UnsupportedOperationException e) {
            System.out.println("Expected error on List.of mutation: UnsupportedOperationException");
        }
    }
}
