import java.util.List;

/**
 * Topic 18: Modern String Methods (Java 11–21).
 */
class ModernStringMethods {
    public static void main(String[] args) {
        String raw = "   Java Full Stack   ";
        System.out.println("isBlank(\"   \"): " + "   ".isBlank());
        System.out.println("strip()       : '" + raw.strip() + "'");
        System.out.println("stripLeading(): '" + raw.stripLeading() + "'");
        System.out.println("repeat(3)     : " + "Hi! ".repeat(3));

        String multiLine = "Line One\nLine Two\nLine Three";
        List<String> lines = multiLine.lines().toList();
        System.out.println("lines() count : " + lines.size() + " -> " + lines);

        // indent() and formatted()
        String indented = "Hello\nWorld".indent(4);
        System.out.print("indent(4):\n" + indented);

        String formatted = "Trainee: %s | Score: %d".formatted("Saimanoj", 95);
        System.out.println("formatted()   : " + formatted);

        // transform()
        String slug = "  Java Streams Guide  ".transform(s -> s.strip().toLowerCase().replace(" ", "-"));
        System.out.println("transform()   : " + slug);
    }
}
