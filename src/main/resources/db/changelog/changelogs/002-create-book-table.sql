-- CREATE TABLE IF NOT EXISTS books
-- (
--     id              BIGINT AUTO_INCREMENT PRIMARY KEY,
--     title           VARCHAR(255) NOT NULL,
--     publishing_year INT          NOT NULL,
--     author_id       BIGINT       NOT NULL,
--     FOREIGN KEY (author_id) REFERENCES authors (id) ON DELETE CASCADE
-- );
CREATE TABLE IF NOT EXISTS books
(
    id              BIGSERIAL PRIMARY KEY,
    title           VARCHAR(255) NOT NULL,
    publishing_year INT          NOT NULL,
    author_id       BIGINT       NOT NULL,
    CONSTRAINT fk_books_author FOREIGN KEY (author_id)
        REFERENCES authors (id) ON DELETE CASCADE
);