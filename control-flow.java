/**
 * Topic 3: Control Flow (if-else, switch expressions, loops, break/continue).
 */
class ControlFlow {
    public static void main(String[] args) {
        int score = 84;
        String band;
        if (score >= 90) {
            band = "Distinction";
        } else if (score >= 75) {
            band = "First Class";
        } else if (score >= 60) {
            band = "Second Class";
        } else {
            band = "Needs Improvement";
        }
        System.out.println("Score " + score + " -> " + band);

        // Modern switch expression (Java 14+)
        String day = "WED";
        String schedule = switch (day) {
            case "MON", "TUE", "WED", "THU", "FRI" -> "Training Session";
            case "SAT", "SUN" -> "Weekend Practice";
            default -> "Unknown Day";
        };
        System.out.println(day + ": " + schedule);

        // for loop with continue and break
        System.out.print("Odd numbers under 10 (skipping 5): ");
        for (int i = 1; i <= 12; i++) {
            if (i == 5) {
                continue;
            }
            if (i >= 10) {
                break;
            }
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // while & do-while
        int countdown = 3;
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown);
            countdown--;
        }

        int attempt = 1;
        do {
            System.out.println("Executed at least once, attempt #" + attempt);
            attempt++;
        } while (attempt <= 1);
    }
}
