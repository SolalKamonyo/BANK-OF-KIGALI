package LoanSystem.src;

import java.util.HashSet;
import java.util.Set;

/**
 * Validates all user inputs with clear, descriptive error messages.
 * Demonstrates: Encapsulation, Single Responsibility
 */
public class InputValidator {

    // Track used IDs to detect duplicates within a session
    private static final Set<String> usedLoanIds     = new HashSet<>();
    private static final Set<String> usedCustomerIds = new HashSet<>();

    // ── Loan ID ──────────────────────────────────────────────────────────────
    /**
     * Loan ID format: "LN-" followed by exactly 6 digits, e.g. LN-000001
     */
    public static String validateLoanId(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: Loan ID cannot be empty. Format required: LN-XXXXXX (e.g. LN-000001).";
        if (!input.matches("LN-\\d{6}"))
            return "❌ Error: Invalid Loan ID format. Required format: LN-XXXXXX (e.g. LN-000001).";
        if (usedLoanIds.contains(input.toUpperCase()))
            return "❌ Error: Loan ID '" + input + "' already exists. Please use a unique ID.";
        return null; // null means valid
    }

    public static void registerLoanId(String loanId) {
        usedLoanIds.add(loanId.toUpperCase());
    }

    // ── Customer ID ──────────────────────────────────────────────────────────
    public static String validateCustomerId(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: Customer ID cannot be empty. Format required: CUS-XXXX (e.g. CUS-0001).";
        if (!input.matches("CUS-\\d{4}"))
            return "❌ Error: Invalid Customer ID format. Required: CUS-XXXX (e.g. CUS-0001).";
        if (usedCustomerIds.contains(input.toUpperCase()))
            return "❌ Error: Customer ID '" + input + "' already registered.";
        return null;
    }

    public static void registerCustomerId(String customerId) {
        usedCustomerIds.add(customerId.toUpperCase());
    }

    // ── Customer Name ────────────────────────────────────────────────────────
    public static String validateName(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: Name cannot be empty.";
        if (!input.matches("[A-Za-z\\s'-]{2,60}"))
            return "❌ Error: Name must contain only letters, spaces, hyphens, or apostrophes (2-60 characters).";
        return null;
    }

    // ── National ID ──────────────────────────────────────────────────────────
    /** Rwanda National ID: exactly 16 digits */
    public static String validateNationalId(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: National ID cannot be empty.";
        if (!input.matches("\\d{16}"))
            return "❌ Error: National ID must be exactly 16 digits (Rwanda format).";
        return null;
    }

    // ── Phone Number ─────────────────────────────────────────────────────────
    /** Rwanda phone: starts with 07 or +2507, followed by 8 digits */
    public static String validatePhoneNumber(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: Phone number cannot be empty.";
        if (!input.matches("(07\\d{8}|\\+2507\\d{8})"))
            return "❌ Error: Invalid phone number. Use format 07XXXXXXXX or +2507XXXXXXXX.";
        return null;
    }

    // ── Loan Amount ──────────────────────────────────────────────────────────
    public static String validateLoanAmount(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: Loan amount cannot be empty.";
        double amount;
        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return "❌ Error: Loan amount must be a number (e.g. 5000000). Text is not allowed.";
        }
        if (amount <= 0)
            return "❌ Error: Loan amount must be greater than zero.";
        if (amount > 1_000_000_000)
            return "❌ Error: Loan amount cannot exceed RWF 1,000,000,000 (1 billion).";
        return null;
    }

    // ── Interest Rate ────────────────────────────────────────────────────────
    public static String validateInterestRate(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: Interest rate cannot be empty.";
        double rate;
        try {
            rate = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return "❌ Error: Interest rate must be a number (e.g. 12.5). Text is not allowed.";
        }
        if (rate < 0)
            return "❌ Error: Interest rate cannot be negative.";
        if (rate > 100)
            return "❌ Error: Interest rate cannot exceed 100%.";
        return null;
    }

    // ── Loan Duration ────────────────────────────────────────────────────────
    public static String validateLoanDuration(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: Loan duration cannot be empty.";
        int months;
        try {
            months = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return "❌ Error: Duration must be a whole number of months (e.g. 24). Text is not allowed.";
        }
        if (months <= 0)
            return "❌ Error: Duration must be at least 1 month.";
        if (months > 360)
            return "❌ Error: Duration cannot exceed 360 months (30 years).";
        return null;
    }

    // ── Payment Amount ───────────────────────────────────────────────────────
    public static String validatePaymentAmount(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: Payment amount cannot be empty.";
        double amount;
        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return "❌ Error: Payment amount must be a number. Text is not allowed.";
        }
        if (amount <= 0)
            return "❌ Error: Payment amount must be greater than zero.";
        return null;
    }

    // ── Loan Type ────────────────────────────────────────────────────────────
    public static String validateLoanType(String input) {
        if (input == null || input.isBlank())
            return "❌ Error: Loan type cannot be empty.";
        String upper = input.trim().toUpperCase();
        Set<String> valid = Set.of("PERSONAL","HOME","CAR","BUSINESS","STUDENT","AGRICULTURAL");
        if (!valid.contains(upper))
            return "❌ Error: Invalid loan type '" + input + "'.\n" +
                   "   Valid types: PERSONAL | HOME | CAR | BUSINESS | STUDENT | AGRICULTURAL";
        return null;
    }

    // ── Generic positive-integer helper ─────────────────────────────────────
    public static String validatePositiveInteger(String input, String fieldName) {
        if (input == null || input.isBlank())
            return "❌ Error: " + fieldName + " cannot be empty.";
        try {
            int val = Integer.parseInt(input.trim());
            if (val <= 0)
                return "❌ Error: " + fieldName + " must be a positive whole number.";
        } catch (NumberFormatException e) {
            return "❌ Error: " + fieldName + " must be a whole number. Text is not allowed.";
        }
        return null;
    }
}
