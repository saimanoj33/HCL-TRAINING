import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Topic 10: Assessment 1 - Core Java Mini Course & Grade Tracker.
 */
class CoreJavaAssessment {
    static class InvalidScoreException extends Exception {
        public InvalidScoreException(String message) {
            super(message);
        }
    }

    static class Trainee {
        private final int id;
        private final String name;
        private final Map<String, Integer> moduleScores = new HashMap<>();

        public Trainee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        public void recordScore(String module, int score) throws InvalidScoreException {
            if (score < 0 || score > 100) {
                throw new InvalidScoreException("Score must be between 0 and 100, got: " + score);
            }
            moduleScores.put(module, score);
        }

        public double averageScore() {
            if (moduleScores.isEmpty()) {
                return 0.0;
            }
            int sum = 0;
            for (int score : moduleScores.values()) {
                sum += score;
            }
            return (double) sum / moduleScores.size();
        }

        public String getGrade() {
            double avg = averageScore();
            if (avg >= 85) return "A";
            if (avg >= 70) return "B";
            if (avg >= 50) return "C";
            return "F";
        }

        @Override
        public String toString() {
            return String.format("Trainee#%d %-10s | Avg: %.2f | Grade: %s",
                    id, name, averageScore(), getGrade());
        }
    }

    public static void main(String[] args) {
        List<Trainee> trainees = new ArrayList<>();
        Trainee t1 = new Trainee(1, "Srinivas");
        Trainee t2 = new Trainee(2, "Ananya");
        Trainee t3 = new Trainee(3, "Rahul");

        try {
            t1.recordScore("Core Java", 88);
            t1.recordScore("SQL", 92);

            t2.recordScore("Core Java", 79);
            t2.recordScore("SQL", 83);

            t3.recordScore("Core Java", 64);
            t3.recordScore("SQL", 70);

            trainees.addAll(List.of(t1, t2, t3));
            trainees.sort(Comparator.comparingDouble(Trainee::averageScore).reversed());

            System.out.println("=== Trainee Performance Report ===");
            for (Trainee t : trainees) {
                System.out.println(t);
            }

            // Demonstrate validation
            t3.recordScore("Git", 110);
        } catch (InvalidScoreException e) {
            System.out.println("Validation caught: " + e.getMessage());
        }
    }
}
