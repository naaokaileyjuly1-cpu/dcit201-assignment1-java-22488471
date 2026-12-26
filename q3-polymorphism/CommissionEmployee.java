// Okantey Naa Okailey 22488471 Question 3: Polymorphism
public class CommissionEmployee extends Employee {
    private final double commissionRate;
    private final double salesAmount;

    public CommissionEmployee(String name, String staffId, double commissionRate, double salesAmount) {
        super(name, staffId, 0.0);
        if (commissionRate < 0 || salesAmount < 0) {
            throw new IllegalArgumentException("Commission rate and sales amount cannot be negative.");
        }
        this.commissionRate = commissionRate;
        this.salesAmount = salesAmount;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public double getSalesAmount() {
        return salesAmount;
    }

    @Override
    public double calculatePay() {
        return commissionRate * salesAmount;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
    
}
