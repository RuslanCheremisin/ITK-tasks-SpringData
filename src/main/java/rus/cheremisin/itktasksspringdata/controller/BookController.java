package rus.cheremisin.itktasksspringdata.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import rus.cheremisin.itktasksspringdata.dto.AddBookRequest;
import rus.cheremisin.itktasksspringdata.dto.BookDto;
import rus.cheremisin.itktasksspringdata.entity.Book;
import rus.cheremisin.itktasksspringdata.service.BookService;

import java.util.List;

@RestController
@Validated
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> getAllBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "true") boolean ascending) {
        Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        List<BookDto> books = bookService.getAllBooks(pageable);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDto> getBookById(@PathVariable("id") @Min(1) Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @GetMapping("/byTitle/{title}")
    public ResponseEntity<BookDto> getBookByTitle(@Valid @PathVariable("title") String title) {
        return ResponseEntity.ok(bookService.getBookByTitle(title));
    }

    @PostMapping()
    public ResponseEntity<BookDto> addBook(@Valid @RequestBody AddBookRequest request) {
        return ResponseEntity.ok(bookService.addBook(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDto> editBook(@PathVariable("id") @Min(1) Long id,
                                         @Valid @RequestBody BookDto bookDTO) {
        return ResponseEntity.ok(bookService.editBook(id, bookDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable("id") @Min(1) Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }


}