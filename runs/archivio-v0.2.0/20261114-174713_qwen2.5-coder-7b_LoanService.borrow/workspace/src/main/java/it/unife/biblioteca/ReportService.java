package it.unife.biblioteca;

import java.time.LocalDate;
import java.util.Map;
import java.util.TreeMap;

public class ReportService {

    private final LoanRepository loans;

    public ReportService(LoanRepository loans) {
        this.loans = loans;
    }

    /**
     * Number of overdue active loans for each member, sorted by member id.
     * A loan is overdue when its due date is before today (due today is not
     * overdue). Members without overdue loans do not appear.
     */
    public Map<Long, Integer> overdueSummary(LocalDate today) {
        Map<Long, Integer> result = new TreeMap<>();
        for (Loan loan : loans.findActive()) {
            if (loan.getDueDate().isBefore(today)) {
                result.merge(loan.getMemberId(), 1, Integer::sum);
            }
        }
        return result;
    }
}
