package rus.cheremisin.itktasksspringdata.dto;

public record AddBookRequest(String title,
                             Long authorId,
                             int publishingYear) {
}
