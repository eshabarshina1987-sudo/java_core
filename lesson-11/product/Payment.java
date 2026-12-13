package product;

public class Payment {
    String name;
    private double amount;

    Payment (String name) {
        this.name = name;
        this.amount = amount;
    }
    public double getAmount() {
        return amount;
    }

    public String getName() {
        return name;
    }
}
