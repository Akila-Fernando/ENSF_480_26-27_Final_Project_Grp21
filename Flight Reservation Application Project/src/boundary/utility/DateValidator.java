package boundary.utility;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class DateValidator {
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    // Check that a travel date is today or later
    public static boolean validateDate(String date) {
        LocalDate parsedDate = parseDate(date);
        return parsedDate != null && !parsedDate.isBefore(LocalDate.now());
    }

    // Check that a form date is a valid calendar date
    public static boolean validateFormDate(String date) {
        return parseDate(date) != null;
    }

    private static LocalDate parseDate(String date) {
        if (date == null || date.trim().length() != 10) {
            return null;
        }

        try {
            return LocalDate.parse(date.trim(), DATE_FORMAT);
        } catch (DateTimeParseException exception) {
            return null;
        }
    }
}