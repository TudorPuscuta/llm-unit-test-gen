package it.unife.biblioteca;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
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
        when(members.findById(1L)).thenReturn(Optional.of(new Member(1L, "John Doe", "john.doe@example.com", MemberCategory.STUDENT)));
        when(books.findById(101L)).thenReturn(Optional.of(new Book(101L, "1234567890", "Java Programming", "John Smith", true)));
        when(books.findById(102L)).thenReturn(Optional.of(new Book(102L, "0987654321", "Python Programming", "Jane Doe", false)));
        when(loans.countActiveByMember(1L)).thenReturn(2);
    }

    @Test
    public void testBorrow_NormalCase() {
        LocalDate today = LocalDate.now();
        Loan loan = loanService.borrow(1L, 101L, today);
        assertNotNull(loan);
        assertEquals(1L, loan.getMemberId());
        assertEquals(101L, loan.getBookId());
        assertEquals(today, loan.getLoanDate());
        assertEquals(today.plusDays(LoanService.LOAN_DAYS), loan.getDueDate());
        verify(members, times(1)).findById(1L);
        verify(books, times(1)).findById(101L);
        verify(books, times(1)).save(any(Book.class));
        verify(loans, times(1)).save(any(Loan.class));
    }

    @Test
    public void testBorrow_BookNotAvailable() {
        when(books.findById(102L)).thenReturn(Optional.of(new Book(102L, "0987654321", "Python Programming", "Jane Doe", false)));
        assertThrows(IllegalStateException.class, () -> loanService.borrow(1L, 102L, LocalDate.now()));
        verify(members, times(1)).findById(1L);
        verify(books, times(1)).findById(102L);
        verify(books, times(0)).save(any(Book.class));
        verify(loans, times(0)).save(any(Loan.class));
    }

    @Test
    public void testBorrow_MemberNotFound() {
        when(members.findById(2L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> loanService.borrow(2L, 101L, LocalDate.now()));
        verify(members, times(1)).findById(2L);
        verify(books, times(0)).findById(anyLong());
        verify(books, times(0)).save(any(Book.class));
        verify(loans, times(0)).save(any(Loan.class));
    }

    @Test
    public void testBorrow_LimitReached() {
        when(loans.countActiveByMember(1L)).thenReturn(3);
        assertThrows(IllegalStateException.class, () -> loanService.borrow(1L, 101L, LocalDate.now()));
        verify(members, times(1)).findById(1L);
        verify(books, times(1)).findById(101L);
        verify(books, times(0)).save(any(Book.class));
        verify(loans, times(0)).save(any(Loan.class));
    }
}
