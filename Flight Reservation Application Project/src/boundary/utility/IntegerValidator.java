package boundary.utility;

public class IntegerValidator {
    // Check whether the input can be read as an int
    public static boolean validateInteger(String text) {
        if (text == null) {
            return false;
        }

        try {
            Integer.parseInt(text.trim());
            return true;
        } catch (NumberFormatException exception) {
            return false;
        }
    }
}