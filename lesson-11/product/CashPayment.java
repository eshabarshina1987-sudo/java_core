package product;

public class CashPayment extends Payment{
    private double amount;

    public CashPayment(String name, double amount) {
        super(name);
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }
}
