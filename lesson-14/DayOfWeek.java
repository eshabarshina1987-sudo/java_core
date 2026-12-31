public enum DayOfWeek {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY;

    public boolean isWeekend() {
        return switch (this) {
            case SATURDAY, SUNDAY -> true;
            default -> false;
        };
    }
}

