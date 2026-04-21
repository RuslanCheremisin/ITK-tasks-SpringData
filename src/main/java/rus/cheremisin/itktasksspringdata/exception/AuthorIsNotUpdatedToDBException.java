package rus.cheremisin.itktasksspringdata.exception;

public class AuthorIsNotUpdatedToDBException extends RuntimeException {
    public AuthorIsNotUpdatedToDBException(String message) {
        super(message);
    }
}
