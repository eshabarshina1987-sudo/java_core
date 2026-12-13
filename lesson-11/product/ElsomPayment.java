package product;

public class ElsomPayment extends Payment{
    private double amount;

    public ElsomPayment(String name, double amount) {
        super(name);
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}
