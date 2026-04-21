package rus.cheremisin.itktasksspringdata.dto;

import jakarta.validation.constraints.Min;

public record UpdateAuthorRequest(@Min(1) Long id, String firstName, String lastName, String alias,
                                  @Min(0) int birthYear) {
}
