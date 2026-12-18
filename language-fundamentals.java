import java.util.Arrays;

/**
 * Topic 2: Language Fundamentals (Primitives, Casting, Operators, Arrays, var).
 */
class LanguageFundamentals {
    private static final double TAX_RATE = 0.18;

    public static void main(String[] args) {
        // Primitive data types
        byte smallNum = 100;
        short mediumNum = 25000;
        int count = 42;
        long population = 8_000_000_000L;
        float rating = 4.75f;
        double price = 1499.99;
        char grade = 'A';
        boolean active = true;

        System.out.println("Primitives -> byte: " + smallNum + ", short: " + mediumNum
                + ", int: " + count + ", long: " + population);
        System.out.println("Decimals   -> float: " + rating + ", double: " + price
                + ", char: " + grade + ", boolean: " + active);

        // Widening (implicit) vs Narrowing (explicit) casting
        double widened = count;
        int truncated = (int) price;
        System.out.println("Widened int->double: " + widened + ", Narrowed double->int: " + truncated);

        // Local variable type inference (Java 10+)
        var greeting = "Welcome to Core Java";
        var totalWithTax = price * (1 + TAX_RATE);
        System.out.printf("%s | Total with tax: %.2f%n", greeting, totalWithTax);

        // Operators & arrays
        int a = 15, b = 4;
        System.out.println("Arithmetic: +=" + (a + b) + ", /=" + (a / b) + ", %=" + (a % b));
        System.out.println("Ternary   : " + (a > b ? "a is larger" : "b is larger"));

        int[] scores = {88, 92, 76, 95, 84};
        Arrays.sort(scores);
        System.out.println("Sorted scores: " + Arrays.toString(scores));
    }
}
