package it.unife.biblioteca;

public class FeeCalculator {

    static final int GRACE_DAYS = 2;
    static final double MAX_FEE = 10.0;

    /**
     * Late fee for a returned book. The first GRACE_DAYS days late are free;
     * every further day costs a daily rate that depends on the category
     * (STUDENT 0.25, STANDARD 0.50, PREMIUM 0.30, STAFF 0.0). The fee never
     * exceeds MAX_FEE and is rounded to two decimals.
     */
    public double lateFee(int daysLate, MemberCategory category) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("daysLate negativo: " + daysLate);
        }
        if (category == null) {
            throw new IllegalArgumentException("categoria nulla");
        }
        if (daysLate <= GRACE_DAYS) {
            return 0.0;
        }
        double rate = switch (category) {
            case STUDENT -> 0.25;
            case STANDARD -> 0.50;
            case PREMIUM -> 0.30;
            case STAFF -> 0.0;
        };
        double fee = Math.min((daysLate - GRACE_DAYS) * rate, MAX_FEE);
        return Math.round(fee * 100) / 100.0;
    }
}
