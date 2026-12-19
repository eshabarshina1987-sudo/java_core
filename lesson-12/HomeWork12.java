import report.ReportCard;
import report.ReportCredit;
import report.ReportDeposit;

public class HomeWork12 {
    public static void main(String[] args) {
        ReportCard card = new ReportCard();
        card.check();//не успешно
        card.print();//не успешно
        card.generate();//успешно
        card.check();//успешно
        card.print();//успешно
        System.out.println();
        ReportDeposit deposit = new ReportDeposit();
        deposit.check();//не успешно
        deposit.print();//не успешно
        deposit.generate();//успешно
        deposit.check();//успешно
        deposit.print();//успешно
        System.out.println();
        ReportCredit credit = new ReportCredit();
        credit.check();//не успешно
        credit.print();//не успешно
        credit.generate();//успешно
        credit.check();//успешно
        credit.print();//успешно

    }
}
