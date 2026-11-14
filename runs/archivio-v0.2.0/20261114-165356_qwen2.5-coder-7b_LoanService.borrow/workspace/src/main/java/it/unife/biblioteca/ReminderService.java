package it.unife.biblioteca;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ReminderService {

    static final int REMINDER_DAYS = 2;

    private final LoanRepository loans;
    private final Notifier notifier;

    public ReminderService(LoanRepository loans, Notifier notifier) {
        this.loans = loans;
        this.notifier = notifier;
    }

    /**
     * Notifies the member of every active loan that is due exactly in
     * REMINDER_DAYS days ("Il prestito N scade tra 2 giorni") or already
     * overdue ("Il prestito N e' scaduto da D giorni"). Other loans get no message.
     */
    public void sendReminders(LocalDate today) {
        for (Loan loan : loans.findActive()) {
            if (loan.getDueDate().equals(today.plusDays(REMINDER_DAYS))) {
                notifier.notifyMember(loan.getMemberId(),
                        "Il prestito " + loan.getId() + " scade tra " + REMINDER_DAYS + " giorni");
            } else if (loan.getDueDate().isBefore(today)) {
                long days = ChronoUnit.DAYS.between(loan.getDueDate(), today);
                notifier.notifyMember(loan.getMemberId(),
                        "Il prestito " + loan.getId() + " e' scaduto da " + days + " giorni");
            }
        }
    }
}
