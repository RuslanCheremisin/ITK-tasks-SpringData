package rus.cheremisin.itktasksspringdata.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import rus.cheremisin.itktasksspringdata.exception.*;


@ControllerAdvice
public class MyExceptionHandler {

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<String> handleBookNotFoundException() {
        return ResponseEntity
                .notFound()
                .build();
    }

    @ExceptionHandler(AuthorNotFoundException.class)
    public ResponseEntity<String> handleAuthorNotFoundException(AuthorNotFoundException ex) {
        return ResponseEntity
                .badRequest()
                .body(ex.getMessage());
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