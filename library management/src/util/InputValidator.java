package util;

import java.util.regex.Pattern;

/**
 * InputValidator class provides validation methods for various input fields.
 * This class demonstrates static utility methods and regular expressions for validation.
 */
public class InputValidator {

    // Regular expression patterns for validation
    private static final Pattern BOOK_ID_PATTERN = Pattern.compile("^[A-Za-z0-9]+$");
    private static final Pattern PHONE_PATTERN = Pattern.compile("^[0-9]{10}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern MEMBER_ID_PATTERN = Pattern.compile("^[A-Za-z0-9]+$");

    /**
     * Validates book ID (alphanumeric only)
     * @param bookId The book ID to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidBookId(String bookId) {
        if (bookId == null || bookId.trim().isEmpty()) {
            return false;
        }
        return BOOK_ID_PATTERN.matcher(bookId).matches();
    }

    /**
     * Validates member ID (alphanumeric only)
     * @param memberId The member ID to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidMemberId(String memberId) {
        if (memberId == null || memberId.trim().isEmpty()) {
            return false;
        }
        return MEMBER_ID_PATTERN.matcher(memberId).matches();
    }

    /**
     * Validates price (must be positive)
     * @param price The price to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidPrice(double price) {
        return price > 0;
    }

    /**
     * Validates quantity (must be non-negative)
     * @param quantity The quantity to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidQuantity(int quantity) {
        return quantity >= 0;
    }

    /**
     * Validates phone number (10 digits)
     * @param phone The phone number to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * Validates email address
     * @param email The email to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Validates that a string is not empty or null
     * @param input The string to validate
     * @return true if valid, false otherwise
     */
    public static boolean isNotEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }

    /**
     * Validates integer input from user
     * @param input The string input to validate
     * @return true if valid integer, false otherwise
     */
    public static boolean isValidInteger(String input) {
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validates double input from user
     * @param input The string input to validate
     * @return true if valid double, false otherwise
     */
    public static boolean isValidDouble(String input) {
        try {
            Double.parseDouble(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validates that available quantity does not exceed total quantity
     * @param available Available quantity
     * @param total Total quantity
     * @return true if valid, false otherwise
     */
    public static boolean isValidAvailableQuantity(int available, int total) {
        return available >= 0 && available <= total;
    }
}
