public class BankAccountVersion2 {
    int clientId;
    String accountNumber;
    private double balance;
    static int count;

    BankAccountVersion2(int clientId, String accountNumber) {
        this.clientId = clientId;
        this.accountNumber = accountNumber;
        this.balance = balance;
        count++;
    }

    boolean setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
            return true;
        }
        return false;
    }

    boolean deposit(double balance) {
        if (balance > 0) {
            this.balance += balance;
            return true;
        }
        return false;
    }

    boolean withdrow(double balance) {
        if (balance > 0 && balance < this.balance) {
            this.balance -= balance;
            return true;
        }
        return false;
    }

    double getBalance() {
        return this.balance;
    }
}
