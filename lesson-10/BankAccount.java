//2. Класс BankAccount — Создайте класс с методами deposit (пополнить счёт клиента), withdraw (списать со счёта) и
// getBalance (отобразить текущий баланс).
public class BankAccount {
    int clientId;
    String accountNumber;
    double balance;

    BankAccount (int clientId, String accountNumber, double balance) {
        this.clientId = clientId;
        this.accountNumber= accountNumber;
        this.balance = balance;
    }

    void deposit (double balance) {
        this.balance += balance;
    }

    void withdrow (double balance) {
        this.balance -= balance;
    }

    void getBalance () {
        System.out.println("ID клиента: "+clientId+"\nНомер счета: "+accountNumber+"\nТекущий баланс: "+balance);
    }
    
}
