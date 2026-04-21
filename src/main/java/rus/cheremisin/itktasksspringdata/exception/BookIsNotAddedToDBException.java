package rus.cheremisin.itktasksspringdata.exception;

public class BookIsNotAddedToDBException extends RuntimeException {
    public BookIsNotAddedToDBException(String message) {
        super(message);
    }
}
