package rus.cheremisin.itktasksspringdata.mapper;

import org.mapstruct.Mapper;
import rus.cheremisin.itktasksspringdata.dto.AuthorDto;
import rus.cheremisin.itktasksspringdata.dto.UpdateAuthorRequest;
import rus.cheremisin.itktasksspringdata.entity.Author;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuthorMapper {
    AuthorDto toDto(Author author);
    Author toAuthor(AuthorDto dto);
    Author fromUpdateRequestToAuthor(UpdateAuthorRequest request);
    List<AuthorDto> toDtoList(List<Author> list);
}
