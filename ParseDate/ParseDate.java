import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class ParseDate {

    public static LocalDateTime parseIsoFormat(String stringDate) {
        if (stringDate == null) return null;
        return LocalDateTime.parse(stringDate, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public static LocalDate parseFullTextFormat(String stringDate) {
        if (stringDate == null) return null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE d MMMM yyyy", Locale.FRENCH);
        return LocalDate.parse(stringDate, formatter);
    }

    public static LocalTime parseTimeFormat(String stringDate) {
        if (stringDate == null) return null;
        // Step 1: Determine AM/PM
        String lower = stringDate.toLowerCase();
        String meridiem;
        if (lower.contains("heures du soir")) {
            meridiem = "PM";
        } else if (lower.contains("heures du matin")) {
            meridiem = "AM";
        } else {
            throw new IllegalArgumentException("Cannot determine AM or PM in: " + stringDate);
        }

        // Step 2: Replace phrases with colon
        String cleaned = lower
            .replace(" heures du soir, ", ":")
            .replace(" heures du matin, ", ":")
            .replace(" minutes et ", ":")
            .replace(" secondes", "")
            .trim();

        // Step 3: Append AM/PM
        String finalTime = cleaned + " " + meridiem;

        // Step 4: Parse using DateTimeFormatter
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss a", java.util.Locale.ENGLISH);
        return LocalTime.parse(finalTime, formatter);
    }

}
