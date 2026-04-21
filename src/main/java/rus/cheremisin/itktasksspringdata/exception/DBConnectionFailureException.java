package rus.cheremisin.itktasksspringdata.exception;

public class DBConnectionFailureException extends RuntimeException {
    public DBConnectionFailureException(String message) {
        super(message);
    }
}
