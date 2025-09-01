package FormatDate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatDate {

    public static String formatToFullText(LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("Input dateTime cannot be null");
        }
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("d MMMM", Locale.FRENCH);

        int hour = dateTime.getHour();
        int minute = dateTime.getMinute();
        int second = dateTime.getSecond();

        return String.format(
            "Le %s de l'an %d à %02dh%02dm et %02ds",
            dateTime.format(dateFormatter),
            dateTime.getYear(),
            hour,
            minute,
            second
        );
    }

    public static String formatSimple(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Input dateTime cannot be null");
        }
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM dd yy", Locale.FRENCH);

        return date.format(dateFormatter);
    }

    public static String formatIso(LocalTime time) {
        if (time == null) {
            throw new IllegalArgumentException("Input dateTime cannot be null");
        }
        return time.format(DateTimeFormatter.ISO_LOCAL_TIME);
    }

}