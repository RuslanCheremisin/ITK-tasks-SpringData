package rus.cheremisin.itktasksspringdata.entity;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@RequiredArgsConstructor
@Data
public class Author {
    private Long id;

    private String firstName;

    private String lastName;

    private String alias;

    private int birthYear;

    private Set<Book> writtenBooks = new HashSet<>();

    public Author(String firstName, String lastName, String alias, int birthYear) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.alias = alias;
        this.birthYear = birthYear;
    }

    public Author(Long id, String firstName, String lastName, String alias, int birthYear, Set<Book> writtenBooks) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.alias = alias;
        this.birthYear = birthYear;
        this.writtenBooks = writtenBooks;
    }

//    public void setWrittenBooks(Set<Book> writtenBooks) {
//        this.writtenBooks.addAll(writtenBooks);
//    }

}
