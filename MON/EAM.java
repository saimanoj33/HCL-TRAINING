import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Employee Attendance Management (EAM) practice exercise.
 */
public class EAM {
    enum AttendanceStatus {
        PRESENT, ABSENT, REMOTE
    }

    static class AttendanceTracker {
        private final Map<String, AttendanceStatus> records = new LinkedHashMap<>();

        public void mark(String employeeName, AttendanceStatus status) {
            records.put(employeeName, status);
        }

        public void printReport(LocalDate date) {
            System.out.println("=== Attendance Report (" + date + ") ===");
            records.forEach((name, status) ->
                    System.out.printf("%-15s : %s%n", name, status));
        }
    }

    public static void main(String[] args) {
        AttendanceTracker tracker = new AttendanceTracker();
        tracker.mark("Saimanoj", AttendanceStatus.PRESENT);
        tracker.mark("Ananya", AttendanceStatus.REMOTE);
        tracker.mark("Karthik", AttendanceStatus.PRESENT);
        tracker.mark("Vikram", AttendanceStatus.ABSENT);

        tracker.printReport(LocalDate.now());
    }
}
