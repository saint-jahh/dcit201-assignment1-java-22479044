// Name: Dzah Kelvin Eli Kofi
// Student ID: 22479044
// DCIT 201 Assignment 1, Question 3

public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() { return salesTotal; }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() { return "Commission"; }
}
