package it.unife.biblioteca;

import java.time.LocalDate;

public class Loan {

    private long id;
    private final long memberId;
    private final long bookId;
    private final LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private int renewals;
    private double fee;

    public Loan(long id, long memberId, long bookId, LocalDate loanDate, LocalDate dueDate) {
        this.id = id;
        this.memberId = memberId;
        this.bookId = bookId;
        this.loanDate = loanDate;
        this.dueDate = dueDate;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getMemberId() { return memberId; }
    public long getBookId() { return bookId; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public int getRenewals() { return renewals; }
    public void setRenewals(int renewals) { this.renewals = renewals; }
    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }

    public boolean isReturned() {
        return returnDate != null;
    }
}
