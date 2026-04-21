package rus.cheremisin.itktasksspringdata.repository;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import rus.cheremisin.itktasksspringdata.entity.Author;
import rus.cheremisin.itktasksspringdata.entity.Book;
import rus.cheremisin.itktasksspringdata.exception.AuthorNotFoundException;
import rus.cheremisin.itktasksspringdata.exception.BookIsNotAddedToDBException;
import rus.cheremisin.itktasksspringdata.exception.BookNotFoundException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedList;
import java.util.List;

@Repository
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class BookRepository {
    Connection connection;

    @Autowired
    public BookRepository(Connection connection) {
        this.connection = connection;
    }

    public Book addBook(Book book) {
        String sql = "INSERT INTO books (title, publishing_year, author_id) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, book.getTitle());
            statement.setInt(2, book.getPublishingYear());
            statement.setLong(3, book.getAuthor().getId());
            int affectedRows = statement.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Failed attempt to add book " + book.getTitle());
            }

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    book.setId(generatedKeys.getLong(1));
                }
            }

            return book;

        } catch (SQLException e) {
            throw new BookIsNotAddedToDBException(e.getMessage());
        }

    }

    public List<Book> getAllBooks(Pageable pageable) {
        int offset = pageable.getPageSize() * pageable.getPageNumber();
        List<Book> books = new LinkedList<>();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT b.*, a.first_name, a.last_name, a.alias, a.birth_year FROM books b LEFT JOIN authors a ON author_id = a.id ORDER BY id LIMIT ? OFFSET ?");

        String query = sql.toString();
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, pageable.getPageSize());
            statement.setInt(2, offset);
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Author author = new Author(
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("alias"),
                        resultSet.getInt("birth_year"));

                books.add(new Book(resultSet.getString("title"), author, resultSet.getInt("publishing_year")));
            }

            return books;

        } catch (SQLException e) {
            throw new RuntimeException();
        }
    }

    public Book getBookById(Long id) {
        String sql = "SELECT b.*, a.first_name, a.last_name, a.alias, a.birth_year FROM books b LEFT JOIN authors a ON b.author_id = a.id WHERE b.id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            ResultSet resultSet = statement.executeQuery();

            Book book = null;
            while (resultSet.next()) {
                if (book == null) {
                    book = new Book(
                            resultSet.getLong("id"),
                            resultSet.getString("title"),
                            null,
                            resultSet.getInt("publishing_year")
                    );
                }

                Long authorId = resultSet.getLong("author_id");
                if (authorId != null) {
                    book.setAuthor(new Author(
                            resultSet.getString("first_name"),
                            resultSet.getString("last_name"),
                            resultSet.getString("alias"),
                            resultSet.getInt("birth_year")));
                }
            }

            if (book != null) {
                return book;
            } else {
                throw new BookNotFoundException("no book with id=" + id);
            }

        } catch (SQLException e) {
            throw new RuntimeException();
        }
    }

    public Book updateBook(Long id, Book book) {
        StringBuilder sb = new StringBuilder("UPDATE books SET title = '");
        sb.append(book.getTitle());
        sb.append("', author_id = ");
        sb.append(book.getAuthor().getId());
        sb.append(", publishing_year = ");
        sb.append(book.getPublishingYear());
        sb.append(" WHERE id = ");
        sb.append(id);
        sb.append(";");

        String sql = sb.toString();

        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                StringBuilder sbex = new StringBuilder("Failed attempt to update book with id=");
                sbex.append(book.getId());
                sbex.append(" title=");
                sbex.append(book.getTitle());
                throw new SQLException(sbex.toString());
            }

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    book.setId(generatedKeys.getLong(1));
                }
            }
            return book;

        } catch (SQLException e) {
            throw new BookIsNotAddedToDBException(e.getMessage());
        }
    }

    public void removeBook(Long id) {
        String sql = new String("DELETE FROM books WHERE id = " + id);
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                String message = new String("Failed attempt to delete book with id=" + id);
                throw new SQLException(message);
            }
        } catch (SQLException e) {
            throw new AuthorNotFoundException(e.getMessage());
        }
    }
}
