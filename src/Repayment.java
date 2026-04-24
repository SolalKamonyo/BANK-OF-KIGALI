package LoanSystem.src;

import java.time.LocalDate;

/**
 * Records a single repayment transaction.
 * Demonstrates: Encapsulation
 */
public class Repayment {

    private String     paymentId;
    private LoanManager loan;
    private double     amountPaid;
    private LocalDate  paymentDate;
    private double     remainingBalance;

    // Default constructor
    public Repayment() {
        this.paymentId        = "PAY-000";
        this.loan             = null;
        this.amountPaid       = 0.0;
        this.paymentDate      = LocalDate.now();
        this.remainingBalance = 0.0;
    }

    // Parameterized constructor
    public Repayment(String paymentId, LoanManager loan, double amountPaid) {
        this.paymentId        = paymentId;
        this.loan             = loan;
        this.amountPaid       = amountPaid;
        this.paymentDate      = LocalDate.now();
        this.remainingBalance = loan.calculateRemainingBalance();
    }

    // Getters & Setters
    public String     getPaymentId()                      { return paymentId; }
    public void       setPaymentId(String paymentId)      { this.paymentId = paymentId; }

    public LoanManager getLoan()                          { return loan; }
    public void        setLoan(LoanManager loan)          { this.loan = loan; }

    public double    getAmountPaid()                      { return amountPaid; }
    public void      setAmountPaid(double amountPaid)     { this.amountPaid = amountPaid; }

    public LocalDate getPaymentDate()                     { return paymentDate; }
    public void      setPaymentDate(LocalDate paymentDate){ this.paymentDate = paymentDate; }

    public double getRemainingBalance()                         { return remainingBalance; }
    public void   setRemainingBalance(double remainingBalance)  { this.remainingBalance = remainingBalance; }

    /** Update remaining balance after a payment is applied to the loan. */
    public void updateRemainingBalance() {
        if (loan != null) {
            this.remainingBalance = loan.calculateRemainingBalance();
        }
    }

    @Override
    public String toString() {
        return String.format(
            "╔══ REPAYMENT RECORD ══════════════════════════╗%n" +
            "  Payment ID        : %s%n" +
            "  Loan ID           : %s%n" +
            "  Amount Paid       : RWF %,.2f%n" +
            "  Payment Date      : %s%n" +
            "  Remaining Balance : RWF %,.2f%n" +
            "╚══════════════════════════════════════════════╝",
            paymentId,
            (loan != null ? loan.getLoanId() : "N/A"),
            amountPaid, paymentDate, remainingBalance
        );
    }
}
