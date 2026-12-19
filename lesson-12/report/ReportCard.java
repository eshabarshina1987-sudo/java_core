package report;

public class ReportCard implements Report {
    private boolean isReport;

    @Override
    public void generate() {
        isReport = true;
        System.out.println("Формирование отчета по пластиковым картам прошло успешно");
    }

    @Override
    public void print() {
        if (this.isReport) {
            System.out.println("Печать отчета по пластиковым картам прошла успешно");
        } else {
            System.out.println("Печать отчета по пластиковым картам не успешно");
        }
    }

    @Override
    public void check() {
        if (this.isReport) { System.out.println("Проверка отчета по пластиковым картам прошло успешно");}
        else {System.out.println("Проверка отчета по пластиковым картам не успешно");}
    }
}




