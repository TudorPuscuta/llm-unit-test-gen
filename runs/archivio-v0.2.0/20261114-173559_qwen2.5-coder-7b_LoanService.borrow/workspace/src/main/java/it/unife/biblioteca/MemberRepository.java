package it.unife.biblioteca;

import java.util.Optional;

public interface MemberRepository {
    Optional<Member> findById(long id);
    boolean existsByEmail(String email);
    Member save(Member member);
}
