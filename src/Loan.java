package LoanSystem.src;

/**
 * Abstract base class representing a generic Loan.
 * Demonstrates: Abstraction, Encapsulation
 */
public abstract class Loan {

    // ── Private Attributes (Encapsulation) ──────────────────────────────────
    private String loanId;
    private String loanType;
    private double loanAmount;
    private double interestRate;
    private int    loanDuration;   // months
    private String loanStatus;

    // ── Default Constructor ──────────────────────────────────────────────────
    public Loan() {
        this.loanId       = "UNKNOWN";
        this.loanType     = "GENERAL";
        this.loanAmount   = 0.0;
        this.interestRate = 0.0;
        this.loanDuration = 0;
        this.loanStatus   = "PENDING";
    }

    // ── Parameterized Constructor ────────────────────────────────────────────
    public Loan(String loanId, String loanType, double loanAmount,
                double interestRate, int loanDuration) {
        this.loanId       = loanId;
        this.loanType     = loanType;
        this.loanAmount   = loanAmount;
        this.interestRate = interestRate;
        this.loanDuration = loanDuration;
        this.loanStatus   = "PENDING";
    }

    // ── Getters & Setters ────────────────────────────────────────────────────
    public String getLoanId()                   { return loanId; }
    public void   setLoanId(String loanId)      { this.loanId = loanId; }

    public String getLoanType()                 { return loanType; }
    public void   setLoanType(String loanType)  { this.loanType = loanType; }

    public double getLoanAmount()                       { return loanAmount; }
    public void   setLoanAmount(double loanAmount)      { this.loanAmount = loanAmount; }

    public double getInterestRate()                       { return interestRate; }
    public void   setInterestRate(double interestRate)    { this.interestRate = interestRate; }

    public int  getLoanDuration()                    { return loanDuration; }
    public void setLoanDuration(int loanDuration)    { this.loanDuration = loanDuration; }

    public String getLoanStatus()                    { return loanStatus; }
    public void   setLoanStatus(String loanStatus)   { this.loanStatus = loanStatus; }

    // ── Abstract Methods ─────────────────────────────────────────────────────
    public abstract double calculateInterest();
    public abstract double calculateMonthlyInstallment();
    public abstract boolean checkEligibility(Customer customer);
    public abstract void approveLoan();
    public abstract void rejectLoan(String reason);
    public abstract double calculateTotalRepayment();
    public abstract String generateLoanReport();
    public abstract boolean validateLoanDetails();

    // ── toString ─────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return String.format(
            "╔══ LOAN DETAILS ══════════════════════════════╗%n" +
            "  Loan ID       : %s%n" +
            "  Loan Type     : %s%n" +
            "  Loan Amount   : RWF %,.2f%n" +
            "  Interest Rate : %.2f%%%n" +
            "  Duration      : %d months%n" +
            "  Status        : %s%n" +
            "╚══════════════════════════════════════════════╝",
            loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus
        );
    }
}
