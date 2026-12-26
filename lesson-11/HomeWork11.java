import product.*;

//1. Способы оплаты — Обработайте список платежей картой, наличными и Элсомом через общий тип Payment
public class HomeWork11 {
    public static void main(String[] args) {
        Payment[] payment = {
                new ElsomPayment("Elsom", 500.06),
                new CashPayment("Cash", 200.1),
                new CardPayment("Card", 100.5)
        };
        double total = 0;
        System.out.println("Список платежей:");
        for (Payment pay : payment) {
            double amount = pay.getAmount();
            System.out.println(pay.getName() +" "+amount);
            total += amount;
        }
        System.out.println("Итого: " + total);

        PaymentStatus p = PaymentStatus.CREATED;
        System.out.println(p.name());
        System.out.println(p.ordinal());
        System.out.println(p.getState());

        String action = switch (p) {
            case CREATED -> "Начать обработку";
            case IN_PROGRESS -> "Завершить выполнение";
            case COMPLETED -> "Архивировать платеж";
        };
        System.out.println(action);
    }
}
