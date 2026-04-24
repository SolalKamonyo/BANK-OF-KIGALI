package LoanSystem.src;

/**
 * Represents a Bank of Kigali customer.
 * Demonstrates: Encapsulation
 */
public class Customer {

    private String customerId;
    private String customerName;
    private String nationalId;
    private String phoneNumber;

    // Default constructor
    public Customer() {
        this.customerId   = "CUS-000";
        this.customerName = "Unknown";
        this.nationalId   = "0000000000000000";
        this.phoneNumber  = "0780000000";
    }

    // Parameterized constructor
    public Customer(String customerId, String customerName,
                    String nationalId, String phoneNumber) {
        this.customerId   = customerId;
        this.customerName = customerName;
        this.nationalId   = nationalId;
        this.phoneNumber  = phoneNumber;
    }

    // Getters & Setters
    public String getCustomerId()                      { return customerId; }
    public void   setCustomerId(String customerId)     { this.customerId = customerId; }

    public String getCustomerName()                    { return customerName; }
    public void   setCustomerName(String customerName) { this.customerName = customerName; }

    public String getNationalId()                      { return nationalId; }
    public void   setNationalId(String nationalId)     { this.nationalId = nationalId; }

    public String getPhoneNumber()                     { return phoneNumber; }
    public void   setPhoneNumber(String phoneNumber)   { this.phoneNumber = phoneNumber; }

    @Override
    public String toString() {
        return String.format(
            "╔══ CUSTOMER DETAILS ══════════════════════════╗%n" +
            "  Customer ID   : %s%n" +
            "  Name          : %s%n" +
            "  National ID   : %s%n" +
            "  Phone Number  : %s%n" +
            "╚══════════════════════════════════════════════╝",
            customerId, customerName, nationalId, phoneNumber
        );
    }
}
