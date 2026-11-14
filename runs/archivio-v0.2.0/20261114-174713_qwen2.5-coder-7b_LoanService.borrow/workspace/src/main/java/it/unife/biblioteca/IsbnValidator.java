package it.unife.biblioteca;

public class IsbnValidator {

    /**
     * Checks an ISBN-10 or ISBN-13. Hyphens and spaces are ignored. A null or
     * malformed value is simply not valid (no exception). ISBN-13: digits
     * weighted 1,3,1,3,... must sum to a multiple of 10. ISBN-10: digits
     * weighted 10..1 (the last one may be 'X' = 10) must sum to a multiple of 11.
     */
    public boolean isValid(String isbn) {
        if (isbn == null) {
            return false;
        }
        String s = isbn.replace("-", "").replace(" ", "");
        if (s.length() == 13) {
            return isValidIsbn13(s);
        }
        if (s.length() == 10) {
            return isValidIsbn10(s);
        }
        return false;
    }

    private boolean isValidIsbn13(String s) {
        int sum = 0;
        for (int i = 0; i < 13; i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
            int d = c - '0';
            sum += (i % 2 == 0) ? d : 3 * d;
        }
        return sum % 10 == 0;
    }

    private boolean isValidIsbn10(String s) {
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            char c = s.charAt(i);
            int d;
            if (i == 9 && (c == 'X' || c == 'x')) {
                d = 10;
            } else if (c >= '0' && c <= '9') {
                d = c - '0';
            } else {
                return false;
            }
            sum += d * (10 - i);
        }
        return sum % 11 == 0;
    }
}
