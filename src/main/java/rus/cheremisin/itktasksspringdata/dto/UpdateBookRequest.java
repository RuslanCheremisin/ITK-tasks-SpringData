package rus.cheremisin.itktasksspringdata.dto;

public record UpdateBookRequest(Long id, String title, Long authorId, int publishingYear) {
}
