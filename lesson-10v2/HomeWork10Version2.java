//1. Защита инварианта — Закройте поле balance в BankAccount и гарантируйте,
// что баланс никогда не станет отрицательным.
//2. Счётчик объектов — Подсчитывайте количество созданных объектов
// класса BankAccount через статическое поле.

public class HomeWork10Version2 {
    public static void main(String[] args) {
        BankAccountVersion2 lena = new BankAccountVersion2(1, "109198198198198");
        lena.setBalance(100.06);

        BankAccountVersion2 serg = new BankAccountVersion2(2, "109198198198197");
        serg.setBalance(300.66);

        System.out.println("Результат попытки сделать отрицательным баланс: "+lena.setBalance(-100));
        System.out.println("Результат пополнения: "+lena.deposit(100));
        System.out.println("Текущий баланс: "+lena.getBalance()+" клиента:"+lena.clientId);

        System.out.println("Результат снятия: "+lena.withdrow(300));
        System.out.println("Текущий баланс: "+lena.getBalance()+" клиента:"+lena.clientId);

        System.out.println("Общее количество клиентов: "+ BankAccountVersion2.count);

    }
}
