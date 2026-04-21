package rus.cheremisin.itktasksspringdata.service;

import org.springframework.data.domain.Pageable;
import rus.cheremisin.itktasksspringdata.dto.AddBookRequest;
import rus.cheremisin.itktasksspringdata.dto.BookDto;
import rus.cheremisin.itktasksspringdata.dto.UpdateBookRequest;
import rus.cheremisin.itktasksspringdata.entity.Book;

import java.util.List;

public interface BookService {

    List<BookDto> getAllBooks(Pageable pageable);

    BookDto addBook(AddBookRequest request);

    BookDto getBookById(Long id);

    BookDto updateBook(UpdateBookRequest request);

    void deleteBook(Long id);

}
