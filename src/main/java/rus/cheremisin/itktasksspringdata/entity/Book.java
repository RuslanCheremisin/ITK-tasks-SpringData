package rus.cheremisin.itktasksspringdata.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Getter
@Setter
public class Book {
    private Long id;

    private String title;

    private Author author;

    private int publishingYear;

    public Book(String title, Author author, int publishingYear) {
        this.title = title;
        this.author = author;
        this.publishingYear = publishingYear;
    }

    public Book(Long id, String title, Author author, int publishingYear) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publishingYear = publishingYear;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Book book = (Book) o;
        return publishingYear == book.publishingYear && id.equals(book.id) && title.equals(book.title) && author.getId().equals(book.author.getId());
    }

    @Override
    public int hashCode() {
        int result = id.hashCode();
        result = 31 * result + title.hashCode();
        result = 31 * result + author.getId().hashCode();
        result = 31 * result + publishingYear;
        return result;
    }
}
