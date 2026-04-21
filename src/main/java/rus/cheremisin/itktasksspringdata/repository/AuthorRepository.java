package rus.cheremisin.itktasksspringdata.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import rus.cheremisin.itktasksspringdata.entity.Author;
import rus.cheremisin.itktasksspringdata.entity.Book;
import rus.cheremisin.itktasksspringdata.exception.AuthorIsNotAddedToDBException;
import rus.cheremisin.itktasksspringdata.exception.AuthorNotFoundException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

@Repository
public class AuthorRepository {
    Connection connection;

    @Autowired
    public AuthorRepository(Connection connection) {
        this.connection = connection;
    }

    public Author addAuthor(Author author) {
        String sql = "INSERT INTO authors (first_name, last_name, alias, birth_year) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, author.getFirstName());
            statement.setString(2, author.getLastName());
            statement.setString(3, author.getAlias());
            statement.setInt(4, author.getBirthYear());
            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                StringBuilder sb = new StringBuilder("Failed attempt to add author ");
                sb.append(author.getFirstName());
                sb.append(" ");
                sb.append(author.getLastName());
                throw new SQLException(sb.toString());
            }

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    author.setId(generatedKeys.getLong(1));
                }
            }
            return author;

        } catch (SQLException e) {
            throw new AuthorIsNotAddedToDBException(e.getMessage());
        }

    }

    public List<Author> getAllAuthors(Pageable pageable) {
        int offset = pageable.getPageSize() * pageable.getPageNumber();
        List<Author> authors = new LinkedList<>();
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT * FROM authors ORDER BY id LIMIT ");
        sql.append(pageable.getPageSize());
        sql.append(" OFFSET ");
        sql.append(offset);

        String query = sql.toString();
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Author author = new Author(
                        resultSet.getString("first_name"),
                        resultSet.getString("last_name"),
                        resultSet.getString("alias"),
                        resultSet.getInt("birth_year"));

                authors.add(author);
            }
            return authors;

        } catch (SQLException e) {
            throw new RuntimeException();
        }
    }

    public Author getAuthorById(Long id) {
        String sql = "SELECT a.*, b.id as book_id, b.title, b.publishing_year FROM authors a LEFT JOIN books b ON a.id = b.author_id WHERE a.id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            ResultSet resultSet = statement.executeQuery();

            Author author = null;
            Set<Book> authorsBooks = new HashSet<>();

            while (resultSet.next()) {
                if (author == null) {
                    author = new Author(
                            resultSet.getLong("id"),
                            resultSet.getString("first_name"),
                            resultSet.getString("last_name"),
                            resultSet.getString("alias"),
                            resultSet.getInt("birth_year"),
                            new HashSet<>()
                    );
                }

                String bookTitle = resultSet.getString("title");
                if (bookTitle != null) {
                    authorsBooks.add(new Book(
                            resultSet.getLong("book_id"),
                            bookTitle,
                            author,
                            resultSet.getInt("publishing_year")
                    ));
                }
            }

            if (author != null) {
                author.setWrittenBooks(authorsBooks);
            } else {
                throw new AuthorNotFoundException("No author with ID=" + id);
            }
            return author;

        } catch (SQLException e) {
            throw new RuntimeException();
        }
    }

    public Author updateAuthor(Long id, Author author) {
        StringBuilder sb = new StringBuilder("UPDATE authors SET first_name = '");
        sb.append(author.getFirstName());
        sb.append("', last_name = '");
        sb.append(author.getLastName());
        sb.append("', alias = '");
        sb.append(author.getAlias());
        sb.append("', birth_year = ");
        sb.append(author.getBirthYear());
        sb.append(" WHERE id = ");
        sb.append(id);
        sb.append(";");

        String sql = sb.toString();

        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                StringBuilder sbex = new StringBuilder("Author not found! Failed attempt to update author ");
                sbex.append(author.getFirstName());
                sbex.append(" ");
                sbex.append(author.getLastName());
                sbex.append(" with id=");
                sbex.append(id);
                throw new AuthorNotFoundException(sbex.toString());
            }

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    author.setId(generatedKeys.getLong(1));
                }
            }
            return author;

        } catch (SQLException e) {
            throw new AuthorIsNotAddedToDBException(e.getMessage());
        }

    }

    public void removeAuthor(Long id) {
        String sql = new String("DELETE FROM authors WHERE id = " + id);
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            int affectedRows = statement.executeUpdate();
            if (affectedRows == 0) {
                String message = new String("Failed attempt to delete author with id=" + id);
                throw new SQLException(message);
            }
        } catch (SQLException e) {
            throw new AuthorNotFoundException(e.getMessage());
        }
    }
}
