package it.unife.biblioteca;

public class DiscountPolicy {

    /**
     * Annual membership fee: STUDENT pays half, STANDARD the base fee,
     * PREMIUM one and a half times the base fee, STAFF nothing.
     * The result is rounded to two decimals.
     */
    public double membershipFee(double baseFee, MemberCategory category) {
        if (baseFee < 0) {
            throw new IllegalArgumentException("baseFee negativa: " + baseFee);
        }
        if (category == null) {
            throw new IllegalArgumentException("categoria nulla");
        }
        double fee = switch (category) {
            case STUDENT -> baseFee * 0.5;
            case STANDARD -> baseFee;
            case PREMIUM -> baseFee * 1.5;
            case STAFF -> 0.0;
        };
        return Math.round(fee * 100) / 100.0;
    }
}
