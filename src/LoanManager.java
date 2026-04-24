package LoanSystem.src;

import java.time.LocalDate;

/**
 * Concrete loan manager that extends Loan and implements Payable.
 * Demonstrates: Inheritance, Polymorphism, Encapsulation
 */
public class LoanManager extends Loan implements Payable {

    private String officerName;
    private String branchLocation;
    private double amountPaid;       // tracks cumulative payments

    // ── Default Constructor ──────────────────────────────────────────────────
    public LoanManager() {
        super();
        this.officerName     = "Unassigned";
        this.branchLocation  = "Headquarters";
        this.amountPaid      = 0.0;
    }

    // ── Parameterized Constructor ────────────────────────────────────────────
    public LoanManager(String loanId, String loanType, double loanAmount,
                       double interestRate, int loanDuration,
                       String officerName, String branchLocation) {
        super(loanId, loanType, loanAmount, interestRate, loanDuration);
        this.officerName    = officerName;
        this.branchLocation = branchLocation;
        this.amountPaid     = 0.0;
    }

    // ── Getters & Setters ────────────────────────────────────────────────────
    public String getOfficerName()                     { return officerName; }
    public void   setOfficerName(String officerName)   { this.officerName = officerName; }

    public String getBranchLocation()                          { return branchLocation; }
    public void   setBranchLocation(String branchLocation)     { this.branchLocation = branchLocation; }

    public double getAmountPaid()                    { return amountPaid; }
    public void   setAmountPaid(double amountPaid)   { this.amountPaid = amountPaid; }

    // ── Abstract Method Implementations ─────────────────────────────────────

    @Override
    public double calculateInterest() {
        // Simple interest: P * R * T / 100
        double years = getLoanDuration() / 12.0;
        return getLoanAmount() * getInterestRate() * years / 100.0;
    }

    @Override
    public double calculateMonthlyInstallment() {
        // Amortised monthly payment formula: M = P[r(1+r)^n] / [(1+r)^n - 1]
        double r = getInterestRate() / 100.0 / 12.0;
        int    n = getLoanDuration();
        if (r == 0) return getLoanAmount() / n;
        double power = Math.pow(1 + r, n);
        return getLoanAmount() * r * power / (power - 1);
    }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Base rule: customer data must not be null/empty
        return customer != null
            && customer.getCustomerName() != null
            && !customer.getCustomerName().isBlank()
            && getLoanAmount() > 0
            && getLoanAmount() <= 500_000_000; // 500 million RWF cap
    }

    @Override
    public void approveLoan() {
        setLoanStatus("APPROVED");
        System.out.println("✅ Loan " + getLoanId() + " has been APPROVED.");
    }

    @Override
    public void rejectLoan(String reason) {
        setLoanStatus("REJECTED");
        System.out.println("❌ Loan " + getLoanId() + " has been REJECTED. Reason: " + reason);
    }

    @Override
    public double calculateTotalRepayment() {
        return getLoanAmount() + calculateInterest();
    }

    @Override
    public String generateLoanReport() {
        return String.format(
            "%n╔══ LOAN REPORT ═══════════════════════════════════╗%n" +
            "  Loan ID              : %s%n" +
            "  Loan Type            : %s%n" +
            "  Principal Amount     : RWF %,.2f%n" +
            "  Interest Rate        : %.2f%%%n" +
            "  Duration             : %d months%n" +
            "  Total Interest       : RWF %,.2f%n" +
            "  Total Repayment      : RWF %,.2f%n" +
            "  Monthly Installment  : RWF %,.2f%n" +
            "  Status               : %s%n" +
            "  Officer              : %s%n" +
            "  Branch               : %s%n" +
            "  Amount Paid So Far   : RWF %,.2f%n" +
            "  Remaining Balance    : RWF %,.2f%n" +
            "╚══════════════════════════════════════════════════╝",
            getLoanId(), getLoanType(), getLoanAmount(),
            getInterestRate(), getLoanDuration(),
            calculateInterest(), calculateTotalRepayment(),
            calculateMonthlyInstallment(), getLoanStatus(),
            officerName, branchLocation, amountPaid,
            calculateRemainingBalance()
        );
    }

    @Override
    public boolean validateLoanDetails() {
        if (getLoanId() == null || getLoanId().isBlank())     return false;
        if (getLoanAmount() <= 0)                              return false;
        if (getInterestRate() < 0 || getInterestRate() > 100) return false;
        if (getLoanDuration() <= 0)                            return false;
        return true;
    }

    // ── Payable Implementations ──────────────────────────────────────────────

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("⚠  Payment amount must be positive.");
            return;
        }
        double remaining = calculateRemainingBalance();
        if (amount > remaining) {
            System.out.printf("⚠  Payment RWF %,.2f exceeds remaining balance RWF %,.2f.%n",
                              amount, remaining);
            return;
        }
        amountPaid += amount;
        System.out.printf("✅ Payment of RWF %,.2f processed. Remaining: RWF %,.2f%n",
                          amount, calculateRemainingBalance());
        if (calculateRemainingBalance() == 0) {
            setLoanStatus("FULLY REPAID");
            System.out.println("🎉 Loan " + getLoanId() + " is fully repaid!");
        }
    }

    @Override
    public double calculateRemainingBalance() {
        double balance = calculateTotalRepayment() - amountPaid;
        return Math.max(balance, 0);
    }

    @Override
    public String generatePaymentReceipt(double amount) {
        return String.format(
            "%n╔══ PAYMENT RECEIPT ════════════════════════════════╗%n" +
            "  Bank of Kigali – Payment Receipt%n" +
            "  Date              : %s%n" +
            "  Loan ID           : %s%n" +
            "  Payment Amount    : RWF %,.2f%n" +
            "  Total Paid        : RWF %,.2f%n" +
            "  Remaining Balance : RWF %,.2f%n" +
            "  Handled By        : %s (%s)%n" +
            "╚══════════════════════════════════════════════════╝",
            LocalDate.now(), getLoanId(), amount,
            amountPaid, calculateRemainingBalance(),
            officerName, branchLocation
        );
    }

    // ── toString ─────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return super.toString() + String.format(
            "%n  Officer       : %s%n  Branch        : %s",
            officerName, branchLocation
        );
    }
}
