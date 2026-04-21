package rus.cheremisin.itktasksspringdata.dto;

public record BookDto(String title,
                      AuthorDto author,
                      int publishingYear) {
}
