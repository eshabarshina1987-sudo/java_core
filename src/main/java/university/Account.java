package university;

public class Account {
    int accDt;
    int accKt;
    int flag;

    Account (int accDt, int accKt, int flag){
        this.accDt = accDt;
        this.accKt = accKt;
        this.flag = flag;
    }
    void printAccounts () {
        System.out.println(accDt+" | " +accKt+" | "+flag);
    }
}
