package it.unife.biblioteca;

import java.util.List;
import java.util.Optional;

public interface LoanRepository {
    Optional<Loan> findById(long id);
    Loan save(Loan loan);
    int countActiveByMember(long memberId);
    List<Loan> findActive();
}
