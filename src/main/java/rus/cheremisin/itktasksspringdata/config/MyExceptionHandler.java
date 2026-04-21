package rus.cheremisin.itktasksspringdata.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import rus.cheremisin.itktasksspringdata.exception.AuthorIsNotAddedToDBException;
import rus.cheremisin.itktasksspringdata.exception.AuthorIsNotUpdatedToDBException;
import rus.cheremisin.itktasksspringdata.exception.AuthorNotFoundException;
import rus.cheremisin.itktasksspringdata.exception.BookIsNotAddedToDBException;
import rus.cheremisin.itktasksspringdata.exception.BookNotFoundException;
import rus.cheremisin.itktasksspringdata.exception.DBConnectionFailureException;


@ControllerAdvice
public class MyExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<String> handleBookNotFoundException() {
        return ResponseEntity
                .notFound()
                .build();
    }

    @ExceptionHandler(AuthorNotFoundException.class)
    public ResponseEntity<String> handleAuthorNotFoundException() {
        return ResponseEntity
                .notFound()
                .build();
    }

    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<String> handleNullPointerException(NullPointerException ex) {
        return ResponseEntity
                .badRequest()
                .body(ex.getMessage());
    }

    @ExceptionHandler(DBConnectionFailureException.class)
    public ResponseEntity<String> handleDBConnectionFailureException(
            DBConnectionFailureException ex) {

        return ResponseEntity
                .badRequest()
                .body(ex.getMessage());
    }

    @ExceptionHandler(AuthorIsNotAddedToDBException.class)
    public ResponseEntity<String> handleAuthorIsNotAddedToDBException(
            AuthorIsNotAddedToDBException ex) {

        return ResponseEntity
                .internalServerError()
                .body(ex.getMessage());
    }

    @ExceptionHandler(AuthorIsNotUpdatedToDBException.class)
    public ResponseEntity<String> handleAuthorIsNotUpdatedToDBException(
            AuthorIsNotUpdatedToDBException ex) {

        return ResponseEntity
                .internalServerError()
                .body(ex.getMessage());
    }

    @ExceptionHandler(BookIsNotAddedToDBException.class)
    public ResponseEntity<String> handleBookIsNotAddedToDBException(
            BookIsNotAddedToDBException ex) {

        return ResponseEntity
                .internalServerError()
                .body(ex.getMessage());
    }


}