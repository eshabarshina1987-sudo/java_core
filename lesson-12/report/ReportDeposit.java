package report;

public class ReportDeposit implements Report{
    private boolean isReport;

    @Override
    public void generate() {
        isReport = true;
        System.out.println("Формирование отчета по депозитам прошло успешно");
    }

    @Override
    public void print() {
        if (this.isReport) {
            System.out.println("Печать отчета по депозитам прошла успешно");
        } else {
            System.out.println("Печать отчета по депозитам не успешно");
        }
    }

    @Override
    public void check() {
        if (this.isReport) { System.out.println("Проверка отчета по депозитам прошло успешно");}
        else {System.out.println("Проверка отчета по депозитам не успешно");}
    }
}