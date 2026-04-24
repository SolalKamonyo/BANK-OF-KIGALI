package LoanSystem.src;

/**
 * Interface defining payment operations.
 * Demonstrates: Interface / Abstraction
 */
public interface Payable {
    void   processPayment(double amount);
    double calculateRemainingBalance();
    String generatePaymentReceipt(double amount);
}
