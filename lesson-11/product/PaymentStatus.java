package product;

public enum PaymentStatus {
    CREATED("Создан"),
    IN_PROGRESS("В процессе"),
    COMPLETED("Завершен");
    private final String state;

    PaymentStatus(String state){
        this.state = state;
    }

    public String getState(){
        return state;
    }
}
