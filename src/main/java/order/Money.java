package order;

record Money(long minorUnits, String currency) {

   public Money  {
        if (minorUnits < 0) {
            throw new IllegalArgumentException("minorUnits");
        } ;
        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("currency");
        } ;
    }
    }

