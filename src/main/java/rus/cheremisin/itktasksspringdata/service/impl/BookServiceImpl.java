package rus.cheremisin.itktasksspringdata.service.impl;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import rus.cheremisin.itktasksspringdata.dto.AddBookRequest;
import rus.cheremisin.itktasksspringdata.dto.BookDto;
import rus.cheremisin.itktasksspringdata.dto.UpdateBookRequest;
import rus.cheremisin.itktasksspringdata.entity.Author;
import rus.cheremisin.itktasksspringdata.entity.Book;
import rus.cheremisin.itktasksspringdata.mapper.BookMapper;
import rus.cheremisin.itktasksspringdata.repository.AuthorRepository;
import rus.cheremisin.itktasksspringdata.repository.BookRepository;
import rus.cheremisin.itktasksspringdata.service.BookService;


import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BookServiceImpl implements BookService {
    BookRepository bookRepository;
    BookMapper bookMapper;
    AuthorRepository authorRepository;

    @Autowired
    public BookServiceImpl(BookRepository bookRepository, BookMapper bookMapper, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.bookMapper = bookMapper;
        this.authorRepository = authorRepository;
    }

    @Override
    public List<BookDto> getAllBooks(Pageable pageable) {
        return bookMapper.toDtoList(bookRepository.getAllBooks(pageable));
    }

    @Override
    public BookDto addBook(AddBookRequest request) {
        Author author = authorRepository.getAuthorById(request.authorId());
        Book book = new Book(request.title(), author, request.publishingYear());
        bookRepository.addBook(book);
        return bookMapper.toDto(book);
    }

    @Override
    public BookDto getBookById(Long id) {
        return bookMapper.toDto(bookRepository.getBookById(id));
    }

    @Override
    public BookDto updateBook(UpdateBookRequest request) {
        Author author = authorRepository.getAuthorById(request.authorId());
        Book bookToUpdate = new Book(request.title(), author, request.publishingYear());
        Book updatedBook = bookRepository.updateBook(request.id(), bookToUpdate);
        return bookMapper.toDto(updatedBook);
    }

    @Override
    public void deleteBook(Long id) {
        bookRepository.removeBook(id);
    }
}