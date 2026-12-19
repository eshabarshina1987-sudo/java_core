package report;

public class ReportCredit implements Report{
    private boolean isReport;

    @Override
    public void generate() {
        isReport = true;
        System.out.println("Формирование отчета по кредитам прошло успешно");
    }

    @Override
    public void print() {
        if (this.isReport) {
            System.out.println("Печать отчета по кредитам прошла успешно");
        } else {
            System.out.println("Печать отчета по кредитам не успешно");
        }
    }

    @Override
    public void check() {
        if (this.isReport) { System.out.println("Проверка отчета по кредитам прошло успешно");}
        else {System.out.println("Проверка отчета по кредитам не успешно");}
    }
}