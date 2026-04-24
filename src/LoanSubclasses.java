package LoanSystem.src;

// ════════════════════════════════════════════════════════════════════════════
// 1. PersonalLoan
// ════════════════════════════════════════════════════════════════════════════
class PersonalLoan extends LoanManager {

    private String purposeOfLoan;   // e.g., "Medical", "Education", "Travel"

    public PersonalLoan() {
        super();
        setLoanType("PERSONAL");
        this.purposeOfLoan = "General";
    }

    public PersonalLoan(String loanId, double loanAmount, double interestRate,
                        int loanDuration, String officerName, String branchLocation,
                        String purposeOfLoan) {
        super(loanId, "PERSONAL", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.purposeOfLoan = purposeOfLoan;
    }

    public String getPurposeOfLoan()                       { return purposeOfLoan; }
    public void   setPurposeOfLoan(String purposeOfLoan)   { this.purposeOfLoan = purposeOfLoan; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Personal loans capped at RWF 20 million
        return super.checkEligibility(customer) && getLoanAmount() <= 20_000_000;
    }

    @Override
    public double calculateInterest() {
        // Personal loans carry a 2% surcharge on base interest
        return super.calculateInterest() * 1.02;
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport()
             + String.format("%n  Purpose of Loan  : %s", purposeOfLoan);
    }

    @Override
    public String toString() {
        return super.toString()
             + String.format("%n  Purpose          : %s", purposeOfLoan);
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 2. HomeLoan
// ════════════════════════════════════════════════════════════════════════════
class HomeLoan extends LoanManager {

    private double propertyValue;   // RWF value of the property

    public HomeLoan() {
        super();
        setLoanType("HOME");
        this.propertyValue = 0.0;
    }

    public HomeLoan(String loanId, double loanAmount, double interestRate,
                    int loanDuration, String officerName, String branchLocation,
                    double propertyValue) {
        super(loanId, "HOME", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.propertyValue = propertyValue;
    }

    public double getPropertyValue()                    { return propertyValue; }
    public void   setPropertyValue(double propertyValue){ this.propertyValue = propertyValue; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Loan must not exceed 80% of property value (LTV ratio)
        return super.checkEligibility(customer)
            && getLoanAmount() <= propertyValue * 0.80;
    }

    @Override
    public double calculateMonthlyInstallment() {
        // Home loans get a 5% discount on monthly payment for long tenure
        double base = super.calculateMonthlyInstallment();
        return getLoanDuration() >= 120 ? base * 0.95 : base;
    }

    @Override
    public void approveLoan() {
        if (propertyValue <= 0) {
            rejectLoan("Property value not set.");
            return;
        }
        super.approveLoan();
        System.out.println("  🏠 Property collateral registered: RWF " +
                           String.format("%,.2f", propertyValue));
    }

    @Override
    public String toString() {
        return super.toString()
             + String.format("%n  Property Value   : RWF %,.2f", propertyValue);
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 3. CarLoan
// ════════════════════════════════════════════════════════════════════════════
class CarLoan extends LoanManager {

    private String vehicleModel;   // e.g., "Toyota RAV4 2023"

    public CarLoan() {
        super();
        setLoanType("CAR");
        this.vehicleModel = "Unknown Vehicle";
    }

    public CarLoan(String loanId, double loanAmount, double interestRate,
                   int loanDuration, String officerName, String branchLocation,
                   String vehicleModel) {
        super(loanId, "CAR", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.vehicleModel = vehicleModel;
    }

    public String getVehicleModel()                      { return vehicleModel; }
    public void   setVehicleModel(String vehicleModel)   { this.vehicleModel = vehicleModel; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Car loans capped at RWF 50 million
        return super.checkEligibility(customer) && getLoanAmount() <= 50_000_000;
    }

    @Override
    public double calculateTotalRepayment() {
        // Add 1% insurance fee
        return super.calculateTotalRepayment() + getLoanAmount() * 0.01;
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport()
             + String.format("%n  Vehicle Model    : %s", vehicleModel);
    }

    @Override
    public String toString() {
        return super.toString()
             + String.format("%n  Vehicle Model    : %s", vehicleModel);
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 4. BusinessLoan
// ════════════════════════════════════════════════════════════════════════════
class BusinessLoan extends LoanManager {

    private String collateralType;   // e.g., "Land Title", "Inventory", "Shares"

    public BusinessLoan() {
        super();
        setLoanType("BUSINESS");
        this.collateralType = "None";
    }

    public BusinessLoan(String loanId, double loanAmount, double interestRate,
                        int loanDuration, String officerName, String branchLocation,
                        String collateralType) {
        super(loanId, "BUSINESS", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.collateralType = collateralType;
    }

    public String getCollateralType()                        { return collateralType; }
    public void   setCollateralType(String collateralType)   { this.collateralType = collateralType; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Business loans require collateral
        return super.checkEligibility(customer)
            && collateralType != null
            && !collateralType.equalsIgnoreCase("None");
    }

    @Override
    public double calculateInterest() {
        // Preferential rate: 10% reduction on interest for business growth
        return super.calculateInterest() * 0.90;
    }

    @Override
    public void approveLoan() {
        super.approveLoan();
        System.out.println("  💼 Collateral registered: " + collateralType);
    }

    @Override
    public String toString() {
        return super.toString()
             + String.format("%n  Collateral Type  : %s", collateralType);
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 5. StudentLoan
// ════════════════════════════════════════════════════════════════════════════
class StudentLoan extends LoanManager {

    private String universityName;

    public StudentLoan() {
        super();
        setLoanType("STUDENT");
        this.universityName = "Unknown University";
    }

    public StudentLoan(String loanId, double loanAmount, double interestRate,
                       int loanDuration, String officerName, String branchLocation,
                       String universityName) {
        super(loanId, "STUDENT", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.universityName = universityName;
    }

    public String getUniversityName()                        { return universityName; }
    public void   setUniversityName(String universityName)   { this.universityName = universityName; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Student loans capped at RWF 5 million
        return super.checkEligibility(customer) && getLoanAmount() <= 5_000_000;
    }

    @Override
    public double calculateInterest() {
        // Students get a 50% interest subsidy
        return super.calculateInterest() * 0.50;
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport()
             + String.format("%n  University       : %s", universityName);
    }

    @Override
    public String toString() {
        return super.toString()
             + String.format("%n  University       : %s", universityName);
    }
}

// ════════════════════════════════════════════════════════════════════════════
// 6. AgriculturalLoan
// ════════════════════════════════════════════════════════════════════════════
class AgriculturalLoan extends LoanManager {

    private double farmSizeHectares;

    public AgriculturalLoan() {
        super();
        setLoanType("AGRICULTURAL");
        this.farmSizeHectares = 0.0;
    }

    public AgriculturalLoan(String loanId, double loanAmount, double interestRate,
                            int loanDuration, String officerName, String branchLocation,
                            double farmSizeHectares) {
        super(loanId, "AGRICULTURAL", loanAmount, interestRate, loanDuration,
              officerName, branchLocation);
        this.farmSizeHectares = farmSizeHectares;
    }

    public double getFarmSizeHectares()                          { return farmSizeHectares; }
    public void   setFarmSizeHectares(double farmSizeHectares)   { this.farmSizeHectares = farmSizeHectares; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Farm must be at least 0.5 hectares
        return super.checkEligibility(customer) && farmSizeHectares >= 0.5;
    }

    @Override
    public double calculateInterest() {
        // Government-subsidised: 30% reduction on interest
        return super.calculateInterest() * 0.70;
    }

    @Override
    public void approveLoan() {
        super.approveLoan();
        System.out.printf("  🌾 Farm size registered: %.2f hectares%n", farmSizeHectares);
    }

    @Override
    public String toString() {
        return super.toString()
             + String.format("%n  Farm Size        : %.2f hectares", farmSizeHectares);
    }
}
