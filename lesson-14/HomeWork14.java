import java.util.InputMismatchException;
import java.util.Scanner;

public class HomeWork14 {
    public static void main(String[] args) {
        System.out.println(DayOfWeek.MONDAY.isWeekend());
        System.out.println(DayOfWeek.SATURDAY.isWeekend());

        Scanner scanner = new Scanner(System.in);
        DayOfWeek insertDay = null;

        while (insertDay == null) {
            System.out.print("Введите номер дня недели (от 1 до 7): ");
            try {
                int dayNumber = scanner.nextInt();
                if (dayNumber < 1 || dayNumber > 7) {
                    System.out.println("Ошибка! Число должно быть от 1 до 7.");
                } else {
                     insertDay = DayOfWeek.values()[dayNumber - 1];
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка! Введите целое число, а не текст.");
                scanner.next();
            }
        }

        System.out.println("Выбранный день: " + insertDay);
        if (insertDay.isWeekend()) {
            System.out.println("Это выходной день!");
        } else {
            System.out.println("Это рабочий день.");
        }
    }
}
