import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Topic 11: Functional Programming (Lambdas, Built-in Functional Interfaces, Method References).
 */
class FunctionalProgramming {
    @FunctionalInterface
    interface DiscountRule {
        double apply(double amount);
    }

    public static void main(String[] args) {
        // Custom functional interface with lambda
        DiscountRule festiveDiscount = amount -> amount >= 1000 ? amount * 0.90 : amount;
        System.out.println("Discounted price for 1500: " + festiveDiscount.apply(1500));

        // Predicate, Function, Consumer, Supplier
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Function<String, Integer> wordLength = String::length;
        Consumer<String> logger = msg -> System.out.println("[LOG] " + msg);
        Supplier<Double> randomToken = Math::random;

        List<Integer> nums = List.of(3, 4, 7, 8, 12);
        for (int n : nums) {
            if (isEven.test(n)) {
                logger.accept("Even number: " + n);
            }
        }

        System.out.println("Length of 'Functional': " + wordLength.apply("Functional"));
        System.out.printf("Generated sample value: %.4f%n", randomToken.get());
    }
}
