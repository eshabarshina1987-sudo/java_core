package order;

import java.util.Scanner;

public class Order {
    public static void main(String[] args) {
//        OrderStatus orderStatus = OrderStatus.valueOf("NEW");
//
//        System.out.println(orderStatus.canMoveTo(2));
//
//        Money m1 = new Money(1500, "KGZ");
//        Money m2 = new Money(1500, "USD");
//
//        System.out.println(m1.minorUnits());
//        System.out.println(m1.equals(m2));
//        System.out.println(m1);
//        try {
//            Money m3 = new Money(-1500, "USD");
//        } catch (IllegalArgumentException i) {
//            System.out.println("Произошла ошибка: " + i.getMessage());
//        }
//        System.out.println("Продолжение");

        System.out.print("Введите первое число: ");
        Scanner scanner = new Scanner(System.in);

        int a = 0;
        int b = 0;

        try {
            a = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException n) {
            System.out.println("Введите число, а не буквы");
        }
        try {
            b = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException n) {
            System.out.println("Введите число, а не буквы");
        }
        System.out.println("Введите оператор: +,-,*,/");


    }
}
