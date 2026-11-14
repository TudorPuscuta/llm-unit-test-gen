package it.unife.biblioteca;

public class MemberService {

    private final MemberRepository repository;

    public MemberService(MemberRepository repository) {
        this.repository = repository;
    }

    /**
     * Registers a new STANDARD member. Name and email are trimmed and the email
     * is stored in lower case. Errors: blank name, blank email, malformed email
     * (IllegalArgumentException); email already registered (IllegalStateException).
     */
    public Member register(String name, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nome obbligatorio");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email obbligatoria");
        }
        String cleanEmail = email.trim().toLowerCase();
        if (!isValidEmail(cleanEmail)) {
            throw new IllegalArgumentException("Email non valida: " + email);
        }
        if (repository.existsByEmail(cleanEmail)) {
            throw new IllegalStateException("Email gia' registrata: " + cleanEmail);
        }
        return repository.save(new Member(0, name.trim(), cleanEmail, MemberCategory.STANDARD));
    }

    private boolean isValidEmail(String e) {
        int at = e.indexOf('@');
        if (at <= 0 || at != e.lastIndexOf('@')) {
            return false;
        }
        int dot = e.indexOf('.', at + 2);
        return dot != -1 && !e.endsWith(".");
    }
}
