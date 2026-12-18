import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

/**
 * Topic 13: Optional & java.time Date/Time API.
 */
class OptionalAndDatetime {
    static Optional<String> findEmailByUsername(String username) {
        if ("saimanoj".equalsIgnoreCase(username)) {
            return Optional.of("saimanoj@example.com");
        }
        return Optional.empty();
    }

    public static void main(String[] args) {
        // Optional safe handling
        String found = findEmailByUsername("saimanoj")
                .map(String::toUpperCase)
                .orElse("NOT_FOUND");
        String missing = findEmailByUsername("guest")
                .orElseGet(() -> "default-guest@example.com");

        System.out.println("Found email  : " + found);
        System.out.println("Fallback mail: " + missing);

        // Date and Time API
        LocalDate today = LocalDate.now();
        LocalTime nowTime = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.of(today, nowTime);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");
        System.out.println("Formatted LocalDateTime: " + dateTime.format(fmt));

        LocalDate courseStart = LocalDate.of(2026, 1, 10);
        Period courseAge = Period.between(courseStart, today);
        System.out.println("Period from 2026-01-10 : " + courseAge.getMonths() + "m " + courseAge.getDays() + "d");

        Duration sessionLength = Duration.ofMinutes(90);
        System.out.println("Session duration (hrs) : " + sessionLength.toHoursPart() + "h "
                + sessionLength.toMinutesPart() + "m");

        ZonedDateTime istNow = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println("IST ZonedDateTime      : " + istNow.format(fmt));
    }
}
