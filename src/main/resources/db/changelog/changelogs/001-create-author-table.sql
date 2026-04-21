-- CREATE TABLE IF NOT EXISTS authors
-- (
--     id         BIGINT AUTO_INCREMENT PRIMARY KEY,
--     first_name VARCHAR(100) NOT NULL,
--     last_name  VARCHAR(100) NOT NULL,
--     alias      VARCHAR(100),
--     birth_year INT NOT NULL CHECK (birth_year BETWEEN 1000 AND 2026)
-- );
CREATE TABLE IF NOT EXISTS authors
(
    id         BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name  VARCHAR(100) NOT NULL,
    alias      VARCHAR(100),
    birth_year INT NOT NULL CHECK (birth_year BETWEEN 1000 AND 2026)
);