package it.unife.biblioteca;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LoanServiceLlmTest {

    @Mock
    private MemberRepository members;

    @Mock
    private BookRepository books;

    @Mock
    private LoanRepository loans;

    @Mock
    private FeeCalculator feeCalculator;

    @InjectMocks
    private LoanService loanService;

    @BeforeEach
    public void setUp() {
        when(members.findById(anyLong())).thenReturn(Optional.empty());
        when(books.findById(anyLong())).thenReturn(Optional.empty());
        when(books.isReservedByOthers(anyLong(), anyLong())).thenReturn(false);
        when(loans.countActiveByMember(anyLong())).thenReturn(0);
        when(feeCalculator.lateFee(anyInt(), any())).thenReturn(0.0);
    }

    @Test
    public void testBorrow_NormalCase() {
        long memberId = 1L;
        long bookId = 1L;
        LocalDate today = LocalDate.now();

        when(members.findById(memberId)).thenReturn(Optional.of(new Member(memberId, "John Doe", "john@example.com", MemberCategory.STUDENT)));
        when(books.findById(bookId)).thenReturn(Optional.of(new Book(bookId, "1234567890", "Book Title", "Author", true)));
        when(books.save(any(Book.class))).thenReturn(new Book(bookId, "1234567890", "Book Title", "Author", false));
        when(loans.save(any(Loan.class))).thenReturn(new Loan(0, memberId, bookId, today, today.plusDays(LoanService.LOAN_DAYS)));

        Loan loan = loanService.borrow(memberId, bookId, today);

        assertNotNull(loan);
        assertEquals(memberId, loan.getMemberId());
        assertEquals(bookId, loan.getBookId());
        assertEquals(today, loan.getLoanDate());
        assertEquals(today.plusDays(LoanService.LOAN_DAYS), loan.getDueDate());
        assertFalse(loan.isReturned());
        assertEquals(0, loan.getRenewals());
        assertEquals(0.0, loan.getFee());
    }

    @Test
    public void testBorrow_UnknownMember() {
        long memberId = 1L;
        long bookId = 1L;
        LocalDate today = LocalDate.now();

        when(members.findById(memberId)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> loanService.borrow(memberId, bookId, today));
    }

    @Test
    public void testBorrow_UnknownBook() {
        long memberId = 1L;
        long bookId = 1L;
        LocalDate today = LocalDate.now();

        when(members.findById(memberId)).thenReturn(Optional.of(new Member(memberId, "John Doe", "john@example.com", MemberCategory.STUDENT)));
        when(books.findById(bookId)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> loanService.borrow(memberId, bookId, today));
    }

    @Test
    public void testBorrow_BookNotAvailable() {
        long memberId = 1L;
        long bookId = 1L;
        LocalDate today = LocalDate.now();

        when(members.findById(memberId)).thenReturn(Optional.of(new Member(memberId, "John Doe", "john@example.com", MemberCategory.STUDENT)));
        when(books.findById(bookId)).thenReturn(Optional.of(new Book(bookId, "1234567890", "Book Title", "Author", false)));

        assertThrows(IllegalStateException.class, () -> loanService.borrow(memberId, bookId, today));
    }

    @Test
    public void testBorrow_LimitReached() {
        long memberId = 1L;
        long bookId = 1L;
        LocalDate today = LocalDate.now();

        when(members.findById(memberId)).thenReturn(Optional.of(new Member(memberId, "John Doe", "john@example.com", MemberCategory.STUDENT)));
        when(books.findById(bookId)).thenReturn(Optional.of(new Book(bookId, "1234567890", "Book Title", "Author", true)));
        when(loans.countActiveByMember(memberId)).thenReturn(3);

        assertThrows(IllegalStateException.class, () -> loanService.borrow(memberId, bookId, today));
    }
}
