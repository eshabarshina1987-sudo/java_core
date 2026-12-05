//1. Класс Car — Создайте класс Car с полями (марка, модель, год выпуска и ещё 3 поля не свое усмотрение),
// конструктором и методами drive(km) - проехать какое-то расстояние и info() - отображает сколько проехали.
//2. Класс BankAccount — Создайте класс с методами deposit (пополнить счёт клиента), withdraw (списать со счёта) и
// getBalance (отобразить текущий баланс).

public class HomeWork10 {
    public static void main(String[] args) {
        Car toyotaCamry = new Car( "Toyota","Camry",2021,"Sedan","Petrol",68500.0);
        Car bmw3S = new Car("BMW","3 Series",2020,"Sedan", "Petrol",78400.0);

        toyotaCamry.driveCar(104.2);
        toyotaCamry.infoCar();

        BankAccount lena = new BankAccount(777,"109992999299384", 1000000.1);
        lena.deposit(100);
        lena.getBalance();
        lena.withdrow(10000.1);
        lena.getBalance();
    }
}
