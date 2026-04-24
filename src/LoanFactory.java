package LoanSystem.src;

/**
 * Factory class that creates specific loan objects based on type.
 * Demonstrates: Polymorphism, Factory Pattern
 */
public class LoanFactory {

    /**
     * Creates and returns the appropriate LoanManager subclass.
     *
     * @param loanType      one of: PERSONAL, HOME, CAR, BUSINESS, STUDENT, AGRICULTURAL
     * @param loanId        validated loan ID
     * @param loanAmount    principal amount
     * @param interestRate  annual interest rate (%)
     * @param loanDuration  duration in months
     * @param officerName   loan officer name
     * @param branchLocation branch name/location
     * @param specificAttr  the loan-type-specific attribute as a String
     * @return              a LoanManager instance (polymorphic reference)
     */
    public static LoanManager createLoan(String loanType,
                                         String loanId,
                                         double loanAmount,
                                         double interestRate,
                                         int    loanDuration,
                                         String officerName,
                                         String branchLocation,
                                         String specificAttr) {

        switch (loanType.trim().toUpperCase()) {

            case "PERSONAL":
                return new PersonalLoan(loanId, loanAmount, interestRate,
                                        loanDuration, officerName, branchLocation,
                                        specificAttr);

            case "HOME":
                double propertyValue;
                try {
                    propertyValue = Double.parseDouble(specificAttr);
                } catch (NumberFormatException e) {
                    propertyValue = loanAmount * 1.25; // default 125% of loan
                    System.out.println("  ⚠  Could not parse property value; defaulting to RWF " +
                                       String.format("%,.2f", propertyValue));
                }
                return new HomeLoan(loanId, loanAmount, interestRate,
                                    loanDuration, officerName, branchLocation,
                                    propertyValue);

            case "CAR":
                return new CarLoan(loanId, loanAmount, interestRate,
                                   loanDuration, officerName, branchLocation,
                                   specificAttr);

            case "BUSINESS":
                return new BusinessLoan(loanId, loanAmount, interestRate,
                                        loanDuration, officerName, branchLocation,
                                        specificAttr);

            case "STUDENT":
                return new StudentLoan(loanId, loanAmount, interestRate,
                                       loanDuration, officerName, branchLocation,
                                       specificAttr);

            case "AGRICULTURAL":
                double farmSize;
                try {
                    farmSize = Double.parseDouble(specificAttr);
                } catch (NumberFormatException e) {
                    farmSize = 1.0;
                    System.out.println("  ⚠  Could not parse farm size; defaulting to 1.0 hectare.");
                }
                return new AgriculturalLoan(loanId, loanAmount, interestRate,
                                            loanDuration, officerName, branchLocation,
                                            farmSize);

            default:
                // Should never reach here if InputValidator is used first
                throw new IllegalArgumentException(
                    "Unknown loan type: " + loanType +
                    ". Supported: PERSONAL | HOME | CAR | BUSINESS | STUDENT | AGRICULTURAL"
                );
        }
    }
}
