import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Topic 12: Streams API (filter, map, sorted, groupingBy, reduce, summaryStatistics).
 */
class StreamsApi {
    record Product(String name, String category, int price) {}

    public static void main(String[] args) {
        List<Product> catalog = List.of(
            new Product("Laptop", "Electronics", 65000),
            new Product("Mouse", "Electronics", 1200),
            new Product("Desk", "Furniture", 12500),
            new Product("Chair", "Furniture", 7500),
            new Product("Monitor", "Electronics", 18000)
        );

        // Filter and sort names
        List<String> affordableElectronics = catalog.stream()
                .filter(p -> p.category().equals("Electronics") && p.price() < 20000)
                .sorted(Comparator.comparingInt(Product::price))
                .map(Product::name)
                .toList();
        System.out.println("Affordable Electronics: " + affordableElectronics);

        // Grouping by category
        Map<String, List<Product>> byCategory = catalog.stream()
                .collect(Collectors.groupingBy(Product::category));
        byCategory.forEach((cat, items) ->
                System.out.println(cat + " count: " + items.size()));

        // Reduce total catalog value
        int totalValue = catalog.stream()
                .map(Product::price)
                .reduce(0, Integer::sum);
        System.out.println("Total catalog value: " + totalValue);

        // Summary statistics
        IntSummaryStatistics stats = catalog.stream()
                .mapToInt(Product::price)
                .summaryStatistics();
        System.out.printf("Min: %d, Max: %d, Avg: %.2f%n",
                stats.getMin(), stats.getMax(), stats.getAverage());
    }
}
