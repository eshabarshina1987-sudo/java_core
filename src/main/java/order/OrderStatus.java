package order;

public enum OrderStatus {
    NEW,
    PAID,
    SHIPPED,
    CANCELLED;

    public boolean canMoveTo(int origin) {
        switch (this.ordinal()){
            case 0 -> {
                return this.ordinal()+1 == origin || this.ordinal()+3 == origin;
            }
            case 1 -> {
                return this.ordinal()+1 == origin;
            }
            default -> {
                return false;
            }
        }
    }
}
