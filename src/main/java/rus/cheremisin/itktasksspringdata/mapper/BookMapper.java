package rus.cheremisin.itktasksspringdata.mapper;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;
import rus.cheremisin.itktasksspringdata.dto.AddBookRequest;
import rus.cheremisin.itktasksspringdata.dto.BookDto;
import rus.cheremisin.itktasksspringdata.dto.UpdateBookRequest;
import rus.cheremisin.itktasksspringdata.entity.Book;

import java.util.List;

@Component
@Mapper(componentModel = "spring")
public interface BookMapper {
    BookDto toDto(Book book);
    Book toBook(BookDto dto);
    List<BookDto> toDtoList(List<Book> books);
    Book FromAddRequestToBook(AddBookRequest request);
    Book FromUpdateRequestToBook(UpdateBookRequest request);
}
