package product;

public class CardPayment extends Payment {
    private double amount;

    public CardPayment(String name, double amount) {
        super(name);
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }
}
