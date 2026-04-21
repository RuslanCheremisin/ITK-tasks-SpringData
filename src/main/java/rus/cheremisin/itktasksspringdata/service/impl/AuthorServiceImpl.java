package rus.cheremisin.itktasksspringdata.service.impl;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import rus.cheremisin.itktasksspringdata.dto.AuthorDto;
import rus.cheremisin.itktasksspringdata.dto.UpdateAuthorRequest;
import rus.cheremisin.itktasksspringdata.entity.Author;
import rus.cheremisin.itktasksspringdata.mapper.AuthorMapper;
import rus.cheremisin.itktasksspringdata.repository.AuthorRepository;
import rus.cheremisin.itktasksspringdata.service.AuthorService;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthorServiceImpl implements AuthorService {
    AuthorRepository authorRepository;
    AuthorMapper authorMapper;

    public AuthorServiceImpl(AuthorRepository authorRepository, AuthorMapper authorMapper) {
        this.authorRepository = authorRepository;
        this.authorMapper = authorMapper;
    }


    @Override
    public AuthorDto addAuthor(AuthorDto dto) {
        Author savedAuthor = authorRepository.addAuthor(authorMapper.toAuthor(dto));
        return authorMapper.toDto(savedAuthor);
    }

    @Override
    public AuthorDto getAuthorById(Long id) {
        return authorMapper.toDto(authorRepository.getAuthorById(id));
    }

    @Override
    public List<AuthorDto> getAllAuthors(Pageable pageable) {
        return authorMapper.toDtoList(authorRepository.getAllAuthors(pageable));
    }

    @Override
    public AuthorDto updateAuthor(UpdateAuthorRequest request) {
        Author updatedAuthor = authorRepository.updateAuthor(request.id(), authorMapper.fromUpdateRequestToAuthor(request));
        return authorMapper.toDto(updatedAuthor);
    }

    @Override
    public void removeAuthor(Long id) {
        authorRepository.removeAuthor(id);
    }
}
