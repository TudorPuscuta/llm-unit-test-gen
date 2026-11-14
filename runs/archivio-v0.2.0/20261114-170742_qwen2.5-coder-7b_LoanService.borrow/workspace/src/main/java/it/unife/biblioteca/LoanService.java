package it.unife.biblioteca;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LoanService {

    static final int LOAN_DAYS = 14;
    static final int MAX_RENEWALS = 2;

    private final MemberRepository members;
    private final BookRepository books;
    private final LoanRepository loans;
    private final FeeCalculator feeCalculator;

    public LoanService(MemberRepository members, BookRepository books,
                       LoanRepository loans, FeeCalculator feeCalculator) {
        this.members = members;
        this.books = books;
        this.loans = loans;
        this.feeCalculator = feeCalculator;
    }

    /**
     * Lends a book for LOAN_DAYS days. A member may have at most 3 active loans
     * (5 if PREMIUM). Unknown member or book: IllegalArgumentException; book
     * not available or limit reached: IllegalStateException. The book is saved
     * as not available.
     */
    public Loan borrow(long memberId, long bookId, LocalDate today) {
        Member member = members.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Socio non trovato: " + memberId));
        Book book = books.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Libro non trovato: " + bookId));
        if (!book.available()) {
            throw new IllegalStateException("Libro non disponibile: " + bookId);
        }
        int max = member.category() == MemberCategory.PREMIUM ? 5 : 3;
        if (loans.countActiveByMember(memberId) >= max) {
            throw new IllegalStateException("Limite di prestiti raggiunto: " + max);
        }
        books.save(book.withAvailable(false));
        return loans.save(new Loan(0, memberId, bookId, today, today.plusDays(LOAN_DAYS)));
    }

    /**
     * Closes a loan and returns the late fee (0 when not late). Unknown loan:
     * IllegalArgumentException; loan already closed: IllegalStateException.
     * The book becomes available again.
     */
    public double returnBook(long loanId, LocalDate today) {
        Loan loan = loans.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Prestito non trovato: " + loanId));
        if (loan.isReturned()) {
            throw new IllegalStateException("Prestito gia' chiuso: " + loanId);
        }
        Member member = members.findById(loan.getMemberId())
                .orElseThrow(() -> new IllegalStateException("Socio del prestito non trovato"));
        int daysLate = (int) Math.max(0, ChronoUnit.DAYS.between(loan.getDueDate(), today));
        double fee = feeCalculator.lateFee(daysLate, member.category());
        loan.setReturnDate(today);
        loan.setFee(fee);
        loans.save(loan);
        books.findById(loan.getBookId()).ifPresent(b -> books.save(b.withAvailable(true)));
        return fee;
    }

    /**
     * Extends the due date by LOAN_DAYS days. Not possible (IllegalStateException)
     * when the loan is closed, already renewed MAX_RENEWALS times, overdue
     * (today after the due date; due today is still fine) or the book is
     * reserved by another member. Unknown loan: IllegalArgumentException.
     */
    public Loan renew(long loanId, LocalDate today) {
        Loan loan = loans.findById(loanId)
                .orElseThrow(() -> new IllegalArgumentException("Prestito non trovato: " + loanId));
        if (loan.isReturned()) {
            throw new IllegalStateException("Prestito gia' chiuso: " + loanId);
        }
        if (loan.getRenewals() >= MAX_RENEWALS) {
            throw new IllegalStateException("Limite di rinnovi raggiunto");
        }
        if (today.isAfter(loan.getDueDate())) {
            throw new IllegalStateException("Prestito scaduto: non rinnovabile");
        }
        if (books.isReservedByOthers(loan.getBookId(), loan.getMemberId())) {
            throw new IllegalStateException("Libro prenotato da altri");
        }
        loan.setDueDate(loan.getDueDate().plusDays(LOAN_DAYS));
        loan.setRenewals(loan.getRenewals() + 1);
        return loans.save(loan);
    }
}
