package rus.cheremisin.itktasksspringdata.dto;

public record UpdateAuthorRequest(Long id, String firstName, String lastName, String alias, int birthYear) {
}
