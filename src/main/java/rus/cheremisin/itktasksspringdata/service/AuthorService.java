package rus.cheremisin.itktasksspringdata.service;

import org.springframework.data.domain.Pageable;
import rus.cheremisin.itktasksspringdata.dto.AuthorDto;
import rus.cheremisin.itktasksspringdata.dto.UpdateAuthorRequest;

import java.util.List;

public interface AuthorService {

    AuthorDto addAuthor(AuthorDto dto);

    AuthorDto getAuthorById(Long id);

    List<AuthorDto> getAllAuthors(Pageable pageable);

    AuthorDto updateAuthor(UpdateAuthorRequest request);

    void removeAuthor(Long id);
}
