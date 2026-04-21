package rus.cheremisin.itktasksspringdata.exception;

public class AuthorIsNotAddedToDBException extends RuntimeException {
    public AuthorIsNotAddedToDBException(String message) {
        super(message);
    }
}
