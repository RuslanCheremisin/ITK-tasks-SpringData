package rus.cheremisin.itktasksspringdata.dto;

import jakarta.validation.constraints.Min;

public record UpdateBookRequest(@Min(1) Long id, String title, Long authorId, @Min(0) int publishingYear) {
}
