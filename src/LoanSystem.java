package LoanSystem.src;

import java.util.Scanner;

/**
 * Bank of Kigali – Loan Management System
 * Main entry point demonstrating all OOP concepts.
 *
 * Concepts demonstrated:
 *   Encapsulation   → private fields + getters/setters in all classes
 *   Abstraction     → abstract class Loan + interface Payable
 *   Inheritance     → LoanManager extends Loan; 6 subclasses extend LoanManager
 *   Polymorphism    → LoanFactory returns LoanManager references; method overriding
 *   Constructor use → default & parameterized constructors throughout
 *   Method override → toString() and business methods overridden in every subclass
 */
public class LoanSystem {

    private static final Scanner sc = new Scanner(System.in);

    // ── Entry Point ──────────────────────────────────────────────────────────
    public static void main(String[] args) {
        printBanner();
        mainMenu();
        System.out.println("\n  Thank you for using Bank of Kigali Loan Management System.");
        sc.close();
    }

    // ── Main Menu ────────────────────────────────────────────────────────────
    private static void mainMenu() {
        while (true) {
            System.out.println("""

╔══════════════════════════════════════════════════╗
           BANK OF KIGALI — MAIN MENU
╠══════════════════════════════════════════════════╣
  1.  Apply for a New Loan
  2.  Make a Loan Payment
  3.  View Loan Report
  4.  Exit
╚══════════════════════════════════════════════════╝""");
            System.out.print("  Enter option (1-4): ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> applyForLoan();
                case "2" -> makeLoanPayment();
                case "3" -> viewLoanReport();
                case "4" -> { return; }
                default  -> System.out.println("  ⚠  Invalid option. Please enter 1, 2, 3, or 4.");
            }
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // USE-CASE 1: Apply for a New Loan
    // ════════════════════════════════════════════════════════════════════════
    private static void applyForLoan() {
        System.out.println("\n  ═══ NEW LOAN APPLICATION ═══");

        // ── Collect Customer Information ─────────────────────────────────────
        System.out.println("  [STEP 1/3] Enter Customer Details");

        String customerId   = prompt("  Customer ID (format CUS-XXXX)       : ",
                                     InputValidator::validateCustomerId);
        String customerName = prompt("  Customer Full Name                  : ",
                                     InputValidator::validateName);
        String nationalId   = prompt("  National ID (16 digits)             : ",
                                     InputValidator::validateNationalId);
        String phoneNumber  = prompt("  Phone Number (07XXXXXXXX)           : ",
                                     InputValidator::validatePhoneNumber);

        Customer customer = new Customer(customerId, customerName, nationalId, phoneNumber);
        InputValidator.registerCustomerId(customerId);
        System.out.println("\n  ✅ Customer registered successfully.");

        // ── Collect Loan Information ─────────────────────────────────────────
        System.out.println("\n  [STEP 2/3] Enter Loan Details");
        System.out.println("  Loan Types: PERSONAL | HOME | CAR | BUSINESS | STUDENT | AGRICULTURAL");

        String loanType = prompt("  Loan Type                           : ",
                                 InputValidator::validateLoanType).toUpperCase().trim();

        String loanId       = prompt("  Loan ID (format LN-XXXXXX)          : ",
                                     InputValidator::validateLoanId);
        String amountStr    = prompt("  Loan Amount (RWF)                   : ",
                                     InputValidator::validateLoanAmount);
        String rateStr      = prompt("  Annual Interest Rate (%)            : ",
                                     InputValidator::validateInterestRate);
        String durationStr  = prompt("  Loan Duration (months)              : ",
                                     InputValidator::validateLoanDuration);

        String officerName   = promptNonEmpty("  Loan Officer Name                   : ");
        String branchLocation= promptNonEmpty("  Branch Location                     : ");

        // Collect the type-specific attribute
        String specificAttr = collectSpecificAttribute(loanType);

        double loanAmount    = Double.parseDouble(amountStr);
        double interestRate  = Double.parseDouble(rateStr);
        int    loanDuration  = Integer.parseInt(durationStr.trim());

        // ── Create Loan via Factory (Polymorphism) ────────────────────────────
        LoanManager loan = LoanFactory.createLoan(
            loanType, loanId, loanAmount, interestRate,
            loanDuration, officerName, branchLocation, specificAttr
        );
        InputValidator.registerLoanId(loanId);

        // ── Validate loan details ─────────────────────────────────────────────
        System.out.println("\n  [STEP 3/3] Eligibility Check & Approval");
        if (!loan.validateLoanDetails()) {
            System.out.println("  ❌ Loan details are invalid. Application aborted.");
            return;
        }
        if (!loan.checkEligibility(customer)) {
            loan.rejectLoan("Customer does not meet eligibility criteria for this loan type.");
        } else {
            loan.approveLoan();
        }

        // ── Display Summary ───────────────────────────────────────────────────
        System.out.println("\n" + customer);
        System.out.println(loan);
        System.out.printf("%n  💰 Monthly Installment : RWF %,.2f%n", loan.calculateMonthlyInstallment());
        System.out.printf("  💰 Total Repayment     : RWF %,.2f%n",   loan.calculateTotalRepayment());
        System.out.printf("  💰 Total Interest      : RWF %,.2f%n",   loan.calculateInterest());
    }

    // ════════════════════════════════════════════════════════════════════════
    // USE-CASE 2: Make a Loan Payment
    // ════════════════════════════════════════════════════════════════════════
    private static void makeLoanPayment() {
        System.out.println("\n  ═══ LOAN PAYMENT ═══");
        System.out.println("  (Demo: creating a sample PERSONAL loan to make a payment on)");

        // For demonstration, create an in-memory loan
        LoanManager demoLoan = LoanFactory.createLoan(
            "PERSONAL", "LN-DEMO01", 3_000_000, 15.0, 24,
            "Uwase Claudine", "Kigali Central", "Medical expenses"
        );
        demoLoan.approveLoan();

        System.out.println("\n" + demoLoan);
        System.out.printf("%n  Total Repayable  : RWF %,.2f%n", demoLoan.calculateTotalRepayment());
        System.out.printf("  Monthly Estimate : RWF %,.2f%n%n", demoLoan.calculateMonthlyInstallment());

        // Payment loop
        while (demoLoan.calculateRemainingBalance() > 0) {
            System.out.printf("  Remaining Balance: RWF %,.2f%n", demoLoan.calculateRemainingBalance());
            String payStr = prompt("  Enter payment amount (0 to stop)    : ",
                                   InputValidator::validatePaymentAmount);
            double payment = Double.parseDouble(payStr);
            if (payment == 0) break;

            demoLoan.processPayment(payment);

            // Record the repayment
            Repayment record = new Repayment("PAY-" + System.currentTimeMillis(), demoLoan, payment);
            record.updateRemainingBalance();
            System.out.println(record);
            System.out.println(demoLoan.generatePaymentReceipt(payment));

            if (demoLoan.getLoanStatus().equals("FULLY REPAID")) break;
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // USE-CASE 3: View Loan Report
    // ════════════════════════════════════════════════════════════════════════
    private static void viewLoanReport() {
        System.out.println("\n  ═══ LOAN REPORT DEMO ═══");
        System.out.println("  (Demonstrating all 6 loan types via polymorphism)");

        // Polymorphic array — LoanManager references pointing to different subtypes
        LoanManager[] loans = {
            LoanFactory.createLoan("PERSONAL",     "LN-000001", 2_000_000,  16.0, 12, "Niyonzima Jean", "Kigali Central",  "Education"),
            LoanFactory.createLoan("HOME",          "LN-000002", 50_000_000, 12.5, 240,"Uwimana Alice",  "Remera Branch",   "62500000"),
            LoanFactory.createLoan("CAR",           "LN-000003", 18_000_000, 14.0, 48, "Habimana Peter", "Nyamirambo Br",   "Toyota Hilux 2024"),
            LoanFactory.createLoan("BUSINESS",      "LN-000004", 80_000_000, 13.0, 60, "Mukasa Robert",  "Musanze Branch",  "Land Title"),
            LoanFactory.createLoan("STUDENT",       "LN-000005", 2_500_000,  10.0, 36, "Ingabire Grace", "Butare Branch",   "University of Rwanda"),
            LoanFactory.createLoan("AGRICULTURAL",  "LN-000006", 5_000_000,  11.0, 24, "Gasana Felix",   "Rwamagana Br",    "4.5"),
        };

        for (LoanManager loan : loans) {
            loan.approveLoan();
            System.out.println(loan.generateLoanReport());
        }
    }

    // ════════════════════════════════════════════════════════════════════════
    // Helpers
    // ════════════════════════════════════════════════════════════════════════

    /**
     * Prompts the user repeatedly until the validator returns null (= valid).
     * Demonstrates robust input validation with meaningful error messages.
     */
    private static String prompt(String message, java.util.function.Function<String, String> validator) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine();
            String error = validator.apply(input);
            if (error == null) return input.trim();
            System.out.println("  " + error);
        }
    }

    /** Prompts for any non-empty string (officer name, branch, etc.). */
    private static String promptNonEmpty(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            if (!input.isBlank()) return input;
            System.out.println("  ❌ Error: This field cannot be empty.");
        }
    }

    /** Collects the loan-type-specific attribute with an appropriate prompt. */
    private static String collectSpecificAttribute(String loanType) {
        return switch (loanType) {
            case "PERSONAL"     -> promptNonEmpty("  Purpose of Loan (e.g. Medical)      : ");
            case "HOME"         -> {
                while (true) {
                    System.out.print("  Property Value (RWF)                : ");
                    String val = sc.nextLine().trim();
                    String err = InputValidator.validateLoanAmount(val);
                    if (err == null) yield val;
                    System.out.println("  " + err);
                }
            }
            case "CAR"          -> promptNonEmpty("  Vehicle Model (e.g. Toyota RAV4)    : ");
            case "BUSINESS"     -> promptNonEmpty("  Collateral Type (e.g. Land Title)   : ");
            case "STUDENT"      -> promptNonEmpty("  University Name                      : ");
            case "AGRICULTURAL" -> {
                while (true) {
                    System.out.print("  Farm Size (hectares)                : ");
                    String val = sc.nextLine().trim();
                    try {
                        double v = Double.parseDouble(val);
                        if (v > 0) yield val;
                        System.out.println("  ❌ Error: Farm size must be positive.");
                    } catch (NumberFormatException e) {
                        System.out.println("  ❌ Error: Farm size must be a number (e.g. 2.5).");
                    }
                }
            }
            default -> "N/A";
        };
    }

    // ── ASCII Banner ─────────────────────────────────────────────────────────
    private static void printBanner() {
        System.out.println("""
╔══════════════════════════════════════════════════════════════════╗
║                                                                  ║
║        🏦  BANK OF KIGALI — LOAN MANAGEMENT SYSTEM  🏦          ║
║                                                                  ║
║   OOP Java Assignment | Wednesday Group                          ║
║   Demonstrates: Encapsulation · Abstraction · Inheritance        ║
║                 Polymorphism · Interfaces · Constructors         ║
║                                                                  ║
╚══════════════════════════════════════════════════════════════════╝""");
    }
}
